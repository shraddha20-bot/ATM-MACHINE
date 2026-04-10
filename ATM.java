package JAVATECHNICAL;

import java.util.Scanner;

class ATM {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int balance = 10000; // initial balance
        int withdraw, deposit, choice;

        System.out.println("===== ATM Machine =====");

        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your Balance: " + balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    deposit = sc.nextInt();
                    balance = balance + deposit;
                    System.out.println("Amount Deposited Successfully!");
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    withdraw = sc.nextInt();

                    if (withdraw > balance) {
                        System.out.println("Insufficient Balance!");
                    } else {
                        balance = balance - withdraw;
                        System.out.println("Please collect your money");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice! Try again.");
            }
        }
    }
}
