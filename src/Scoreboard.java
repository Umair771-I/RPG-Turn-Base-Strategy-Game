import java.util.ArrayList;

class Scoreboard {

    static class Entry {
        String name;
        int wins = 0;
        int losses = 0;

        Entry(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return String.format("  %-15s | Wins: %d | Losses: %d", name, wins, losses);
        }
    }

    ArrayList<Entry> list = new ArrayList<>();

    void register(String name) {
        for (Entry e : list) {
            if (e.name.equals(name)) return;
        }
        list.add(new Entry(name));
    }

    void recordResult(String winnerName, String loserName) {
        for (Entry e : list) {
            if (e.name.equals(winnerName)) e.wins++;
            if (e.name.equals(loserName)) e.losses++;
        }
    }

    void print() {
        System.out.println("\n  ========== LEADERBOARD ==========");
        if (list.isEmpty()) {
            System.out.println("  No players yet.");
            return;
        }
        for (Entry e : list) {
            System.out.println(e);
        }
    }
}
