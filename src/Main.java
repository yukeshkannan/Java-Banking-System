import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Bank bank = new Bank();

    public static void main(String[] args) {
        System.out.println("Welcome to Simple Banking Application");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    createAccount();
                    break;
                case "2":
                    deposit();
                    break;
                case "3":
                    withdraw();
                    break;
                case "4":
                    checkBalance();
                    break;
                case "5":
                    transactionHistory();
                    break;
                case "0":
                    running = false;
                    System.out.println("Thank you for using Simple Banking Application.");
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("Please choose an option:");
        System.out.println("1 - Create Account");
        System.out.println("2 - Deposit");
        System.out.println("3 - Withdraw");
        System.out.println("4 - Check Balance");
        System.out.println("5 - Transaction History");
        System.out.println("0 - Exit");
        System.out.print("Choice: ");
    }

    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine().trim();
        bank.createAccount(accNum, name);
    }

    private static void deposit() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        System.out.print("Enter Amount to Deposit: ");
        double amount = readDouble();
        bank.deposit(accNum, amount);
    }

    private static void withdraw() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        System.out.print("Enter Amount to Withdraw: ");
        double amount = readDouble();
        bank.withdraw(accNum, amount);
    }

    private static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        Account acc = bank.getAccount(accNum);
        if (acc != null) {
            System.out.println("Account Holder: " + acc.getOwnerName());
            System.out.println("Current Balance: " + acc.getBalance());
        } else {
            System.out.println("Account not found.");
        }
    }

    private static void transactionHistory() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        bank.printTransactionHistory(accNum);
    }

    private static double readDouble() {
        double value = 0;
        while (true) {
            try {
                value = Double.parseDouble(scanner.nextLine());
                if(value < 0) {
                    System.out.print("Please enter a positive amount: ");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, please try again: ");
            }
        }
        return value;
    }
}
