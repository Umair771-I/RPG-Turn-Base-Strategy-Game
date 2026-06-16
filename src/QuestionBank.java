import java.util.*;

class QuestionBank {
    Map<String, List<Question>> bank = new HashMap<>();

    Random random = new Random();

    QuestionBank() {
        addQuestion(new Question("Math", "What is 15 × 8?",
                new String[]{"A) 100", "B) 120", "C) 115", "D) 130"}, 1, 25));

        addQuestion(new Question("Math", "Square root of 144?",
                new String[]{"A) 10", "B) 14", "C) 12", "D) 11"}, 2, 20));

        addQuestion(new Question("Math", "3x + 9 = 24. Find x.",
                new String[]{"A) 3", "B) 7", "C) 5", "D) 4"}, 2, 30));

        addQuestion(new Question("Coding", "What does OOP stand for?",
                new String[]{"A) Object Oriented Programming",
                        "B) Open Output Processing",
                        "C) Ordered Object Protocol",
                        "D) Operational Output Paradigm"}, 0, 20));

        addQuestion(new Question("Coding", "Which data structure uses LIFO?",
                new String[]{"A) Queue", "B) ArrayList", "C) Stack", "D) HashMap"}, 2, 25));

        addQuestion(new Question("Coding", "What does a Queue follow?",
                new String[]{"A) LIFO", "B) FIFO", "C) FILO", "D) LILO"}, 1, 25));

        addQuestion(new Question("GK", "Which planet is closest to the Sun?",
                new String[]{"A) Venus", "B) Earth", "C) Mercury", "D) Mars"}, 2, 20));

        addQuestion(new Question("GK", "How many bones in the adult human body?",
                new String[]{"A) 196", "B) 206", "C) 216", "D) 186"}, 1, 25));

        addQuestion(new Question("GK", "Capital of Pakistan?",
                new String[]{"A) Lahore", "B) Karachi", "C) Islamabad", "D) Peshawar"}, 2, 15));
    }

    void addQuestion(Question q) {
        if (!bank.containsKey(q.category)) {
            bank.put(q.category, new ArrayList<>());
        }
        bank.get(q.category).add(q);
    }

    Question getRandom() {
        List<Question> all = new ArrayList<>();
        for (List<Question> list : bank.values()) {
            all.addAll(list);
        }
        return all.get(random.nextInt(all.size()));
    }
}
