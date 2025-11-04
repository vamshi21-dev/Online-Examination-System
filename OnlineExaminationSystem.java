import java.util.Scanner;

public class OnlineExaminationSystem {
    private String username;
    private String password;
    private boolean isLoggedIn;
    private final int questionCount = 5;
    private String[] questions;
    private String[][] options;
    private int[] correctAnswers;
    private int[] userAnswers;

    public OnlineExaminationSystem(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLoggedIn = false;
        initializeQuestions();
        System.out.println("Registration successful!");
    }

    private void initializeQuestions() {
        questions = new String[questionCount];
        options = new String[questionCount][2];
        correctAnswers = new int[questionCount];
        userAnswers = new int[questionCount];

        questions[0] = "What is 2 + 2?";
        options[0][0] = "A. 3";
        options[0][1] = "B. 4";
        correctAnswers[0] = 2;

        questions[1] = "What is the capital of France?";
        options[1][0] = "A. London";
        options[1][1] = "B. Paris";
        correctAnswers[1] = 2;

        questions[2] = "Who is the current President of the United States?";
        options[2][0] = "A. Donald Trump";
        options[2][1] = "B. Joe Biden";
        correctAnswers[2] = 2;

        questions[3] = "What is the chemical symbol for water?";
        options[3][0] = "A. H2O";
        options[3][1] = "B. CO2";
        correctAnswers[3] = 1;

        questions[4] = "Which planet is known as the Red Planet?";
        options[4][0] = "A. Venus";
        options[4][1] = "B. Mars";
        correctAnswers[4] = 2;
    }

    public void login() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n=== Login to Continue ===");
        System.out.print("Username: ");
        String inputUsername = scanner.nextLine();
        System.out.print("Password: ");
        String inputPassword = scanner.nextLine();
        scanner.close();

        if (inputUsername.equals(username) && inputPassword.equals(password)) {
            isLoggedIn = true;
            System.out.println("Login successful. Best of luck!");
        } else {
            System.out.println("Login failed. Please try again.");
        }
    }

    public void startExam() {
        if (!isLoggedIn) {
            System.out.println("Please login first.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("\n=== Examination Started ===");
        for (int i = 0; i < questionCount; i++) {
            System.out.println("\nQuestion " + (i + 1) + ": " + questions[i]);
            System.out.println(options[i][0]);
            System.out.println(options[i][1]);
            scanner.close();

            String answer;
            while (true) {
                System.out.print("Your answer (A/B): ");
                answer = scanner.nextLine().trim().toUpperCase();
                if (answer.equals("A") || answer.equals("B")) break;
                System.out.println("Invalid input. Please enter A or B.");
            }

            userAnswers[i] = answer.equals("A") ? 1 : 2;
        }

        submitExam();
    }

    private void submitExam() {
        int score = 0;
        for (int i = 0; i < questionCount; i++) {
            if (userAnswers[i] == correctAnswers[i]) score++;
        }
        System.out.println("\n=== Exam Completed ===");
        System.out.println("Your final score: " + score + " out of " + questionCount);
        System.out.println("Thank you for participating!");
        logout();
    }

    private void logout() {
        isLoggedIn = false;
        System.out.println("You have been logged out successfully.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Online Examination System ===");
        System.out.print("Register your username: ");
        String uName = sc.nextLine();
        System.out.print("Create your password: ");
        String pWord = sc.nextLine();
        sc.close();

        OnlineExaminationSystem exam = new OnlineExaminationSystem(uName, pWord);
        exam.login();
        exam.startExam();
    }
}
