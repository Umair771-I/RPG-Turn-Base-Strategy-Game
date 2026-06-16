import java.util.ArrayList;

class TurnQueue {

    ArrayList<Player> queue = new ArrayList<>();

    void enqueue(Player p) {
        queue.add(p);
    }

    Player dequeue() {
        return queue.remove(0);
    }

    Player rotate() {
        Player current = dequeue();
        enqueue(current);
        return current;
    }

    void printOrder() {
        System.out.print("  Turn order: ");
        for (int i = 0; i < queue.size(); i++) {
            System.out.print(queue.get(i).name);
            if (i < queue.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }
}
