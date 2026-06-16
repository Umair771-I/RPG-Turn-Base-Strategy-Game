class SkillNode {

    String name;
    String description;
    int winsNeeded;
    boolean unlocked;
    SkillNode left;
    SkillNode right;

    SkillNode(String name, String description, int winsNeeded) {
        this.name = name;
        this.description = description;
        this.winsNeeded = winsNeeded;
        this.unlocked = (winsNeeded == 0);
        this.left = null;
        this.right = null;
    }

    @Override
    public String toString() {
        String status = unlocked ? " UNLOCKED" : " LOCKED (need " + winsNeeded + " wins)";
        return name + " [" + status + "] — " + description;
    }
}
