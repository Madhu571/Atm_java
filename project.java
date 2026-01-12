import java.util.Scanner;
import java.util.ArrayList;
import java.util.Date;

/*
 * ============================
 * ATM MACHINE PROJECT IN JAVA
 * ============================
 * Features:
 * - User Login with PIN
 * - Check Balance
 * - Deposit Money
 * - Withdraw Money
 * - Mini Statement
 * - Change PIN
 * - Exit
 * ============================
 */

/* ================= USER CLASS ================= */
class User {
    private int accountNumber;
    private String name;
    private int pin;
    private double balance;
    private ArrayList<String> transactions;

    public User(int accountNumber, String name, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.pin = pin;
        this.balance = balance;
        this.transactions = new ArrayList<>();
        addTransaction("Account created with balance ₹" + balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public boolean validatePin(int enteredPin) {
        return pin == enteredPin;
    }

    public void changePin(int newPin) {
        pin = newPin;
        addTransaction("PIN changed successfully");
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        addTransaction("Deposited ₹" + amount);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        addTransaction("Withdrawn ₹" + amount);
        return true;
    }

    private void addTransaction(String message) {
        transactions.add(new Date() + " : " + message);
    }

    public void printMiniStatement() {
        System.out.println("\n----- MINI STATEMENT -----");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (String t : transactions) {
                System.out.println(t);
            }
        }
        System.out.println("--------------------------");
    }
}

/* ================= BANK CLASS ================= */
class Bank {
    private ArrayList<User> users;

    public Bank() {
        users = new ArrayList<>();
        loadDummyUsers();
    }

    private void loadDummyUsers() {
        users.add(new User(1001, "Rahul", 1234, 10000));
        users.add(new User(1002, "Amit", 1111, 20000));
        users.add(new User(1003, "Neha", 2222, 15000));
    }

    public User findUser(int accountNumber) {
        for (User u : users) {
            if (u.getAccountNumber() == accountNumber) {
                return u;
            }
        }
        return null;
    }
}

/* ================= ATM SERVICES ================= */
class ATMService {
    private User user;
    private Scanner sc;

    public ATMService(User user, Scanner sc) {
        this.user = user;
        this.sc = sc;
    }

    public void start() {
        int choice;
        do {
            showMenu();
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    miniStatement();
                    break;
                case 5:
                    changePin();
                    break;
                case 6:
                    System.out.println("Thank you for using ATM.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 6);
    }

    private void showMenu() {
        System.out.println("\n===== ATM MENU =====");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Mini Statement");
        System.out.println("5. Change PIN");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    private void checkBalance() {
        System.out.println("Current Balance: ₹" + user.getBalance());
    }

    private void deposit() {
        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        user.deposit(amount);
        System.out.println("Deposit successful.");
    }

    private void withdraw() {
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        if (user.withdraw(amount)) {
            System.out.println("Please collect your cash.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    private void miniStatement() {
        user.printMiniStatement();
    }

    private void changePin() {
        System.out.print("Enter old PIN: ");
        int oldPin = sc.nextInt();

        if (!user.validatePin(oldPin)) {
            System.out.println("Incorrect PIN.");
            return;
        }

        System.out.print("Enter new PIN: ");
        int newPin = sc.nextInt();

        System.out.print("Confirm new PIN: ");
        int confirmPin = sc.nextInt();

        if (newPin != confirmPin) {
            System.out.println("PIN does not match.");
            return;
        }

        user.changePin(newPin);
        System.out.println("PIN changed successfully.");
    }
}

/* ================= MAIN CLASS ================= */
public class ATMProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        System.out.println("================================");
        System.out.println("      WELCOME TO ATM SYSTEM     ");
        System.out.println("================================");

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        User user = bank.findUser(accNo);

        if (user == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (!user.validatePin(pin)) {
            System.out.println("Invalid PIN. Access denied.");
            return;
        }

        System.out.println("\nWelcome, " + user.getName());
        ATMService atmService = new ATMService(user, sc);
        atmService.start();

        sc.close();
    }
}