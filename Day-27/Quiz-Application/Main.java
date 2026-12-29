import java.util.ArrayList; import java.util.Scanner;
class Question {
private String question;
private String[] options;
private int correctAnswer;

public Question(String question, String[] options,
                int correctAnswer) {
    this.question = question;
    this.options = options;
    this.correctAnswer = correctAnswer;
}

public void displayQuestion(int number) {
    System.out.println("\nQ" + number + ". " + question);

    for (int i = 0; i < options.length; i++) {
        System.out.println((i + 1) + ". " + options[i]);
    }
}

public boolean checkAnswer(int answer) {
    return answer == correctAnswer;
}
}
class Quiz {
private ArrayList<Question> questions = new ArrayList<>();
private int score = 0;

public void addQuestions() {

    questions.add(new Question(
        "Which language is platform independent?",
        new String[]{"C", "Java", "C++", "Python"},
        2
    ));

    questions.add(new Question(
        "Which keyword is used to create an object?",
        new String[]{"class", "static", "new", "void"},
        3
    ));

    questions.add(new Question(
        "Which method is the entry point of Java?",
        new String[]{"start()", "main()", "run()", "init()"},
        2
    ));

    questions.add(new Question(
        "Which collection allows duplicate elements?",
        new String[]{"HashSet", "ArrayList", "TreeSet", "None"},
        2
    ));

    questions.add(new Question(
        "Which keyword is used for inheritance?",
        new String[]{"implements", "extends", "super", "this"},
        2
    ));
}

public void startQuiz(Scanner sc) {

    score = 0;

    for (int i = 0; i < questions.size(); i++) {

        questions.get(i).displayQuestion(i + 1);

        System.out.print("Enter your answer (1-4): ");
        int answer = sc.nextInt();

        if (questions.get(i).checkAnswer(answer)) {
            System.out.println("Correct Answer!");
            score++;
        } else {
            System.out.println("Wrong Answer!");
        }
    }

    showResult();
}

public void showResult() {

    double percentage =
        (score * 100.0) / questions.size();

    System.out.println("\n===== QUIZ RESULT =====");
    System.out.println("Total Questions: " + questions.size());
    System.out.println("Correct Answers: " + score);
    System.out.println("Wrong Answers: " +
        (questions.size() - score));
    System.out.println("Percentage: " + percentage + "%");

    if (percentage >= 80) {
        System.out.println("Excellent Performance!");
    } else if (percentage >= 50) {
        System.out.println("Good Job!");
    } else {
        System.out.println("Keep Practicing!");
    }
}
}
public class Main {
public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    Quiz quiz = new Quiz();
    quiz.addQuestions();

    int choice;

    do {
        System.out.println("\n===== JAVA QUIZ APPLICATION =====");
        System.out.println("1. Start Quiz");
        System.out.println("0. Exit");

        System.out.print("Enter choice: ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                quiz.startQuiz(sc);
                break;

            case 0:
                System.out.println("Thanks for playing!");
                break;

            default:
                System.out.println("Invalid choice!");
        }

    } while (choice != 0);

    sc.close();
}
}
