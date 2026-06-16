import java.util.Scanner;
import java.util.Random;

public class Main {

    static QuestionBank bank = new QuestionBank();
    static Scoreboard scoreboard = new Scoreboard();
    static Scanner input = new Scanner(System.in);
    static Random rand = new Random();

    static Player human = null;

    static BattleHistory history = new BattleHistory();

    public static void main(String[] args) {
        System.out.println(" ===================================");
        System.out.println("|      SCHOOL BATTLE RPG  X         |");
        System.out.println(" ===================================");

        System.out.print("\nEnter your name: ");
        String name = input.nextLine().trim();
        if (name.isEmpty()) name = "Student";
        human = new Player(name, true);
        scoreboard.register(human.name);
        System.out.println("Welcome, " + human.name + "!\n");

        boolean running = true;
        while (running) {
            System.out.println("\n==== MENU ====================");
            System.out.println("1) Start Battle");
            System.out.println("2) View Leaderboard");
            System.out.println("3) View Skill Tree");
            System.out.println("4) View Battle History");
            System.out.println("5) Quit");
            System.out.print("Choice: ");

            String choice = input.nextLine().trim();
            switch (choice) {
                case "1": startBattle();                  break;
                case "2": scoreboard.print();             break;
                case "3": human.skills.print();           break;
                case "4": history.printAll();             break;
                case "5": running = false;                break;
                default:  System.out.println("Enter 1-5.");
            }
        }
        System.out.println("Thanks for playing!");
        input.close();
    }

    static void startBattle() {

        System.out.println("\nChoose opponent:");
        System.out.println("1) Professor Panic   (easy)");
        System.out.println("2) Quiz Master   (medium)");
        System.out.println("3) AI Overlord   (hard)");
        System.out.print("Pick: ");

        String pick   = input.nextLine().trim();
        String[] names = {"Professor Panic", "Quiz Master", "AI Overlord"};
        int idx = 0;
        try { idx = Integer.parseInt(pick) - 1; } catch (Exception e) {}
        if (idx < 0 || idx > 2) idx = 0;

        Player npc = new Player(names[idx], false);

        human.reset();
        npc.reset();
        scoreboard.register(npc.name);
        history = new BattleHistory();
        runBattle(human, npc);
    }

    static void runBattle(Player p1, Player p2) {

        TurnQueue queue = new TurnQueue();
        queue.enqueue(p1);
        queue.enqueue(p2);

        System.out.println("\n=======================================");
        System.out.printf ("|  X  %-10s  VS  %-10s  X  |%n", p1.name, p2.name);
        System.out.println("=======================================");

        int maxTurns = 8;

        for (int turn = 1; turn <= maxTurns; turn++) {
            System.out.println("\n──────────────────────────────────────");

            p1.printStatus();
            p2.printStatus();

            Player active   = queue.rotate();
            Player opponent = active == p1 ? p2 : p1;

            System.out.println("\n  TURN " + turn + " — " + active.name + "'s turn");
            queue.printOrder();
            Question q = bank.getRandom();

            boolean correct;
            if (active.isHuman) {
                correct = askHuman(active, q);
            } else {
                correct = askNPC(active, q);
            }

            if (correct) {
                int dmg = q.damage;
                if (active.skills.has("Double Damage")) {
                    dmg *= 2;
                    System.out.println("   Double Damage activated!");
                }
                opponent.receiveAttack(dmg);
                active.addScore(dmg);
                System.out.println("   Correct! " + active.name + " deals " + dmg + " damage!");

                history.record(active.name, q.text, true, dmg);

            } else {
                active.selfDamage();

                history.record(active.name, q.text, false, 10);

                System.out.println("  The correct answer was: "
                        + q.correctLetter() + ") " + q.options[q.correctIndex].substring(3));
            }

            if (!opponent.alive()) {
                System.out.println("\n  " + opponent.name + " has been knocked out!");
                break;
            }
        }

        System.out.println("\n==========  MATCH OVER  ==========");
        p1.printStatus();
        p2.printStatus();

        Player winner, loser;
        if (!p1.alive()) {
            winner = p2; loser = p1;
        } else if (!p2.alive()) {
            winner = p1; loser = p2;
        } else {
            System.out.println("  Time limit! Deciding by score...");
            winner = (p1.score >= p2.score) ? p1 : p2;
            loser  = (winner == p1) ? p2 : p1;
        }

        System.out.println("   WINNER: " + winner.name + "!");

        if (winner.isHuman) {
            winner.addWin();
        }

        scoreboard.recordResult(winner.name, loser.name);

        history.printLast(3);
    }
    static boolean askHuman(Player player, Question q) {
        System.out.println("\n  Category: " + q.category);
        System.out.println("  Question: " + q.text);

        if (player.skills.has("Hint Unlock") && !player.hintUsed) {
            System.out.print("   Use hint? (removes a wrong answer) y/n: ");
            if (input.nextLine().trim().equalsIgnoreCase("y")) {
                player.hintUsed = true;
                int wrongIdx = (q.correctIndex + 1) % 4;
                System.out.println("  Hint: " + (char)('A' + wrongIdx) + " is WRONG!");
            }
        }

        for (String opt : q.options) {
            System.out.println("     " + opt);
        }

        int answerIdx = -1;
        while (answerIdx == -1) {
            System.out.print("  Your answer (A/B/C/D): ");
            String ans = input.nextLine().trim().toUpperCase();
            if (ans.length() == 1 && ans.charAt(0) >= 'A' && ans.charAt(0) <= 'D') {
                answerIdx = ans.charAt(0) - 'A';
            } else {
                System.out.println("  Please type A, B, C, or D.");
            }
        }

        return q.isCorrect(answerIdx);
    }

    static boolean askNPC(Player npc, Question q) {
        System.out.println("\n  Category: " + q.category);
        System.out.println("  " + npc.name + " is thinking...");

        try { Thread.sleep(800); } catch (InterruptedException e) {}

        boolean correct = rand.nextInt(100) < 60;
        System.out.println("  " + npc.name + " answered: " + (correct ? "Correct!" : "Wrong!"));
        return correct;
    }
}