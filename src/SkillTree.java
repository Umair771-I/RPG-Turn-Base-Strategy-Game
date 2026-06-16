class SkillTree {

    SkillNode root;

    SkillTree() {

        root = new SkillNode("Basic Student", "You are ready to battle!", 0);
        SkillNode speed = new SkillNode("Speed", "Reduces time pressure", 1);
        SkillNode accuracy = new SkillNode("Accuracy", "Wrong answers hurt less", 1);
        SkillNode fast = new SkillNode("Fast Answer", "+5 bonus damage", 2);
        SkillNode dbl = new SkillNode("Double Damage", "2x damage next turn (x1)", 3);
        SkillNode hint = new SkillNode("Hint Unlock", "Remove a wrong option (x1)", 3);

        root.left = speed;
        root.right = accuracy;
        speed.left = fast;
        speed.right = dbl;
        accuracy.right = hint;
    }

    void updateUnlocks(int wins) {
        unlockAll(root, wins);
    }

    void unlockAll(SkillNode node, int wins) {
        if (node == null) return;
        if (wins >= node.winsNeeded) {
            node.unlocked = true;
        }
        unlockAll(node.left, wins);
        unlockAll(node.right, wins);
    }

    boolean has(String skillName) {
        return search(root, skillName);
    }

    boolean search(SkillNode node, String name) {
        if (node == null) return false;
        if (node.name.equals(name) && node.unlocked) return true;
        return search(node.left, name) || search(node.right, name);
    }

    void print() {
        System.out.println("\n  ========== SKILL TREE ==========");
        printNode(root, "", true);
    }

    void printNode(SkillNode node, String prefix, boolean isLast) {
        if (node == null) return;
        System.out.println("  " + prefix + (isLast ? "└── " : "├── ") + node);
        String childPrefix = prefix + (isLast ? "    " : "│   ");
        if (node.left != null) printNode(node.left, childPrefix, node.right == null);
        if (node.right != null) printNode(node.right, childPrefix, true);
    }
}
