import java.util.Scanner;

public class miniproject {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "1. What is the size of int in Java?",
            "2. Which method is the entry point of a Java program?",
            "3. Which keyword is used to create an object in Java?",
            "4. Which of the following is not a Java feature?",
            "5. Which package is automatically imported in every Java program?"
        };

        String[][] options = {
            {"A. 8 bit", "B. 16 bit", "C. 32 bit", "D. 64 bit"},
            {"A. start()", "B. main()", "C. run()", "D. init()"},
            {"A. create", "B. new", "C. object", "D. class"},
            {"A. Object-Oriented", "B. Portable", "C. Pointer-based", "D. Secure"},
            {"A. java.util", "B. java.io", "C. java.lang", "D. java.net"}
        };

        char[] answers = {'C', 'B', 'B', 'C', 'C'};
        int score = 0;

        System.out.println("==================================");
        System.out.println("      JAVA QUIZ APPLICATION");
        System.out.println("==================================");

        for (int i = 0; i < questions.length; i++) {
            System.out.println();
            System.out.println(questions[i]);
            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = Character.toUpperCase(sc.next().charAt(0));

            if (userAnswer == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer is: " + answers[i]);
            }
        }

        System.out.println();
        System.out.println("==================================");
        System.out.println("             RESULT");
        System.out.println("==================================");
        System.out.println("Your Score: " + score + " out of " + questions.length);

        int percentage = (score * 100) / questions.length;
        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 80) {
            System.out.println("Excellent performance!");
        } else if (percentage >= 50) {
            System.out.println("Good job!");
        } else {
            System.out.println("Better luck next time!");
        }

        sc.close();
    }
}
