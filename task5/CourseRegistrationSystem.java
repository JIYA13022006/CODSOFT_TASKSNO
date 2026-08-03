import java.util.Scanner;

public class CourseRegistrationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Course java = new Course("CS101", "Java", "Java Programming", 2);
        Course dbms = new Course("CS102", "DBMS", "Database Management", 2);

        Student student = new Student(101, "Jiya");

        while (true) {

            System.out.println("\n1. View Courses");
            System.out.println("2. Register Java");
            System.out.println("3. Register DBMS");
            System.out.println("4. Drop Java");
            System.out.println("5. Show Registered Courses");
            System.out.println("6. Exit");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid Input. Please enter a number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    java.display();
                    dbms.display();
                    break;

                case 2:
                    student.register(java);
                    break;

                case 3:
                    student.register(dbms);
                    break;

                case 4:
                    student.drop(java);
                    break;

                case 5:
                    student.showCourses();
                    break;

                case 6:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
