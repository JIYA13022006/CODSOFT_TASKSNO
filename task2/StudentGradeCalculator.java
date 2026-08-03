import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Subjects: ");

        int subjects;
        try {
            subjects = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid Input. Please enter a number.");
            return;
        }

        if (subjects <= 0) {
            System.out.println("Invalid Number of Subjects. Must be greater than zero.");
            return;
        }

        int total = 0;

        for (int i = 1; i <= subjects; i++) {

            System.out.print("Enter Marks of Subject " + i + ": ");

            int marks;
            try {
                marks = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid Input. Please enter a number.");
                sc.nextLine();
                i--;
                continue;
            }

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid Marks. Enter a number between 0 and 100.");
                i--;
                continue;
            }

            total += marks;
        }

        double average = (double) total / subjects;

        String grade;

        if (average >= 90)
            grade = "A+";
        else if (average >= 80)
            grade = "A";
        else if (average >= 70)
            grade = "B";
        else if (average >= 60)
            grade = "C";
        else if (average >= 50)
            grade = "D";
        else
            grade = "F";

        System.out.println("\nTotal Marks = " + total);
        System.out.println("Average Percentage = " + average + "%");
        System.out.println("Grade = " + grade);

        sc.close();
    }
}
