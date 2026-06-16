import java.util.Stack;

class BattleHistory {

    Stack<String> history = new Stack<>();

    void record(String playerName, String questionText, boolean correct, int damage) {
        String result = correct ? " CORRECT (dealt " + damage + " dmg)"
                : " WRONG   (took  " + damage + " self-dmg)";

        history.push(playerName + " | " + questionText + " | " + result);
    }

    void printLast(int n) {
        System.out.println("\n  --- Last " + n + " turns  ---");
        int count = 0;

        for (int i = history.size() - 1; i >= 0 && count < n; i--) {
            System.out.println("  " + history.get(i));
            count++;
        }
    }

    void printAll() {
        if (history.isEmpty()) {
            System.out.println("  No history yet.");
            return;
        }
        System.out.println("\n  --- Full Battle History  ---");
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println("  " + history.get(i));
        }
    }
}
