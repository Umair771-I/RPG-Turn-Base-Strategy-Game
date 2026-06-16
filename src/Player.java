class Player {

    String name;
    boolean isHuman;
    int hp = 100;
    int score = 0;
    int wins = 0;
    SkillTree skills;
    boolean hintUsed = false;

    Player(String name, boolean isHuman) {
        this.name= name;
        this.isHuman = isHuman;
        this.skills = new SkillTree();
    }
    void reset() {
        hp = 100;
        score = 0;
        hintUsed = false;
    }

    void receiveAttack(int damage) {
        hp = Math.max(0, hp - damage);
    }

    void selfDamage() {
        int dmg = skills.has("Accuracy") ? 5 : 10;
        hp = Math.max(0, hp - dmg);
        System.out.println("  " + name + " takes " + dmg + " self-damage.");
    }

    void addScore(int dmg) {
        score += dmg;
    }

    void addWin() {
        wins++;
        skills.updateUnlocks(wins);
        System.out.println("   " + name + "'s skills updated! Total wins: " + wins);
    }

    boolean alive() { return hp > 0; }

    void printStatus() {
        int bars = (int)((hp / 100.0) * 20);
        String bar = "|".repeat(bars) + " ".repeat(20 - bars);
        System.out.printf("  %-14s HP [%s] %3d   Score: %d%n", name, bar, hp, score);
    }
}
