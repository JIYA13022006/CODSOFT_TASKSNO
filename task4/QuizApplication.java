import java.util.Scanner;

public class QuizApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Question[] quiz = {

                new Question(
                        "Which language is platform independent?",
                        new String[]{"1.C", "2.Java", "3.C++", "4.Python"},
                        2),

                new Question(
                        "JVM stands for?",
                        new String[]{"1.Java Variable Machine",
                                "2.Java Virtual Machine",
                                "3.Java Vendor Machine",
                                "4.None"},
                        2),

                new Question(
                        "Which keyword is used for inheritance?",
                        new String[]{"1.extends", "2.implements", "3.super", "4.this"},
                        1)

        };

        int score = 0;

        for (Question q : quiz) {

            System.out.println("\n" + q.question);

            for (String option : q.options)
                System.out.println(option);

            System.out.print("Answer: ");

            int ans;
            try {
                ans = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid Input. Enter a number (1-4).");
                sc.nextLine();
                continue;
            }

            if (ans < 1 || ans > 4) {
                System.out.println("Invalid Option. Enter a number between 1 and 4.");
                continue;
            }

            if (ans == q.answer) {
                System.out.println("Correct");
                score++;
            } else {
                System.out.println("Wrong");
            }
        }

        System.out.println("\nFinal Score = " + score + "/" + quiz.length);

        sc.close();
    }
}