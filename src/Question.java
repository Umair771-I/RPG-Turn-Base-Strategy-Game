class Question {

    String category;
    String text;
    String[] options;
    int correctIndex;
    int damage;

    Question(String category, String text, String[] options, int correctIndex, int damage) {
        this.category = category;
        this.text = text;
        this.options = options;
        this.correctIndex = correctIndex;
        this.damage = damage;
    }

    boolean isCorrect(int playerChoice) {
        return playerChoice == correctIndex;
    }

    String correctLetter() {
        return String.valueOf((char) ('A' + correctIndex));
    }
}
