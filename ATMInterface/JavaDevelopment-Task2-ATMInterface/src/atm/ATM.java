package atm;

import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private Bank bank;
    private ArrayList<Transaction> history = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public ATM(Bank bank) {
        this.bank = bank;
    }

    // Start ATM
    public void start() {

        int attempts = 0;
        Account currentAccount = null;

        // Login with 3 attempts
        while (attempts < 3) {

            System.out.print("Enter User ID: ");
            String userId = sc.nextLine();

            System.out.print("Enter PIN: ");
            String pin = sc.nextLine();

            Account account = bank.getAccount(userId);

            if (account != null && account.getPin().equals(pin)) {
                currentAccount = account;
                System.out.println("\nLogin Successful!");
                break;
            } else {
                attempts++;
                System.out.println("Invalid User ID or PIN");
                System.out.println("Attempts left: " + (3 - attempts));
            }
        }

        if (currentAccount == null) {
            System.out.println("Access Denied!");
            return;
        }

        menu(currentAccount);
    }

    // Main Menu
    private void menu(Account account) {

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    showHistory();
                    break;

                case 2:
                    withdraw(account);
                    break;

                case 3:
                    deposit(account);
                    break;

                case 4:
                    transfer(account);
                    break;

                case 5:
                    System.out.println("Thank you for using ATM!");
                    return;

                default:
                    System.err.println("Invalid choice!");
            }
        }
    }

    // Deposit
    private void deposit(Account account) {

        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        if (amount > 0) {
            account.deposit(amount);

            history.add(new Transaction(
                    "Deposit",
                    amount,
                    "Money Deposited"));

            System.out.println("Deposit Successful!");
            System.out.println("Current Balance: " + account.getBalance());

        } else {
            System.err.println("Invalid amount!");
        }
    }

    // Withdraw
    private void withdraw(Account account) {

        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.err.println("Invalid amount!");
            return;
        }

        if (account.withdraw(amount)) {

            history.add(new Transaction(
                    "Withdraw",
                    amount,
                    "Cash Withdrawal"));

            System.out.println("Withdrawal Successful!");
            System.out.println("Current Balance: " + account.getBalance());

        } else {
            System.err.println("Insufficient Funds!");
        }
    }

    // Transfer
    private void transfer(Account sender) {

        sc.nextLine(); // clear buffer

        System.out.print("Enter recipient User ID: ");
        String receiverId = sc.nextLine();

        Account receiver = bank.getAccount(receiverId);

        if (receiver == null) {
            System.out.println("Recipient account not found!");
            return;
        }

        System.out.print("Enter amount to transfer: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.err.println("Invalid amount!");
            return;
        }

        if (sender.withdraw(amount)) {

            receiver.deposit(amount);

            history.add(new Transaction(
                    "Transfer",
                    amount,
                    "Transferred to User ID: " + receiverId));

            System.out.println("Transfer Successful!");
            System.out.println("Current Balance: " + sender.getBalance());

        } else {
            System.err.println("Insufficient Funds!");
        }
    }

    // Transaction History
    private void showHistory() {

        if (history.isEmpty()) {
            System.err.println("No transactions found.");
            return;
        }

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}