package jdbcproject;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AddAccount add = new AddAccount();
        ViewAccount view = new ViewAccount();

        while (true) {

            System.out.println("\n---- Password Manager ----");
            System.out.println("1 Add Account");
            System.out.println("2 View Accounts");
            System.out.println("3 Exit");

            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            if (ch == 1) {

                sc.nextLine();
                add.add();

            }

            else if (ch == 2) {

                view.view();

            }

            else if (ch == 3) {

                System.out.println("Program ended");
                break;

            }

            else {

                System.out.println("Invalid option");

            }

        }

    }
}