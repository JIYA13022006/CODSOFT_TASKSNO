import java.util.Scanner;

public class ATM {

    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void start() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n------ ATM MENU ------");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Choose Option: ");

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
                    System.out.print("Enter Amount: ");
                    try {
                        account.deposit(sc.nextDouble());
                    } catch (java.util.InputMismatchException e) {
                        System.out.println("Invalid Amount. Please enter a number.");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    System.out.print("Enter Amount: ");
                    try {
                        account.withdraw(sc.nextDouble());
                    } catch (java.util.InputMismatchException e) {
                        System.out.println("Invalid Amount. Please enter a number.");
                        sc.nextLine();
                    }
                    break;

                case 3:
                    System.out.println("Balance = " + account.getBalance());
                    break;

                case 4:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}