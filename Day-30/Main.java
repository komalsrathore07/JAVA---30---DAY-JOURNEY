import java.util.*;
import java.io.*;

class BankAccount {

    private int accountNumber;
    private String name;
    private double balance;
    private ArrayList<String> transactions = new ArrayList<>();

    public BankAccount(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        balance += amount;
        transactions.add("Deposited: " + amount);
        System.out.println("Deposit successful!");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            transactions.add("Withdrawn: " + amount);
            System.out.println("Withdrawal successful!");
        }
    }

    public void transferOut(double amount, int receiver) {
        balance -= amount;
        transactions.add("Transferred " + amount +
                " to Account " + receiver);
    }

    public void transferIn(double amount, int sender) {
        balance += amount;
        transactions.add("Received " + amount +
                " from Account " + sender);
    }

    public void showDetails() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }

    public void showTransactions() {
        System.out.println("\nTransaction History:");

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}

class Bank {

    private ArrayList<BankAccount> accounts = new ArrayList<>();
    private final String FILE_NAME = "accounts.txt";
    private int nextAccountNumber = 1001;

    public Bank() {
        loadAccounts();
    }

    public void createAccount(String name, double balance) {

        if (name.trim().isEmpty() || balance < 0) {
            System.out.println("Invalid account details!");
            return;
        }

        BankAccount account =
                new BankAccount(nextAccountNumber++, name, balance);

        accounts.add(account);
        saveAccounts();

        System.out.println("Account created successfully!");
        System.out.println("Your Account Number: " +
                account.getAccountNumber());
    }

    public BankAccount findAccount(int number) {

        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == number) {
                return account;
            }
        }

        return null;
    }

    public void showAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }

        for (BankAccount account : accounts) {
            account.showDetails();
            System.out.println("----------------------");
        }
    }

    public void depositMoney(int number, double amount) {

        BankAccount account = findAccount(number);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        account.deposit(amount);
        saveAccounts();
    }

    public void withdrawMoney(int number, double amount) {

        BankAccount account = findAccount(number);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        account.withdraw(amount);
        saveAccounts();
    }

    public void transferMoney(int senderNumber,
                              int receiverNumber,
                              double amount) {

        BankAccount sender = findAccount(senderNumber);
        BankAccount receiver = findAccount(receiverNumber);

        if (sender == null || receiver == null) {
            System.out.println("Invalid account number!");
            return;
        }

        if (sender == receiver) {
            System.out.println("Cannot transfer to same account!");
            return;
        }

        if (amount <= 0 || amount > sender.getBalance()) {
            System.out.println("Invalid amount or insufficient balance!");
            return;
        }

        sender.transferOut(amount, receiverNumber);
        receiver.transferIn(amount, senderNumber);

        saveAccounts();

        System.out.println("Transfer successful!");
    }

    public void checkBalance(int number) {

        BankAccount account = findAccount(number);

        if (account == null) {
            System.out.println("Account not found!");
        } else {
            account.showDetails();
        }
    }

    public void transactionHistory(int number) {

        BankAccount account = findAccount(number);

        if (account == null) {
            System.out.println("Account not found!");
        } else {
            account.showTransactions();
        }
    }

    private void saveAccounts() {

        try (PrintWriter writer =
                new PrintWriter(new FileWriter(FILE_NAME))) {

            for (BankAccount account : accounts) {

                writer.println(
                    account.getAccountNumber() + "," +
                    account.getName().replace(",", " ") + "," +
                    account.getBalance()
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving accounts!");
        }
    }

    private void loadAccounts() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split(",", 3);

                if (data.length == 3) {

                    int number = Integer.parseInt(data[0]);
                    String name = data[1];
                    double balance = Double.parseDouble(data[2]);

                    accounts.add(
                        new BankAccount(number, name, balance)
                    );

                    nextAccountNumber =
                        Math.max(nextAccountNumber, number + 1);
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading account data!");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        int choice = -1;

        while (choice != 0) {

            try {

                System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
                System.out.println("1. Create Account");
                System.out.println("2. Show All Accounts");
                System.out.println("3. Search / Check Balance");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Transfer Money");
                System.out.println("7. Transaction History");
                System.out.println("0. Exit");

                System.out.print("Enter choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Initial Deposit: ");
                        double initial = Double.parseDouble(sc.nextLine());

                        bank.createAccount(name, initial);
                        break;

                    case 2:
                        bank.showAllAccounts();
                        break;

                    case 3:

                        System.out.print("Enter Account Number: ");
                        int search = Integer.parseInt(sc.nextLine());

                        bank.checkBalance(search);
                        break;

                    case 4:

                        System.out.print("Enter Account Number: ");
                        int depositId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Amount: ");
                        double deposit = Double.parseDouble(sc.nextLine());

                        bank.depositMoney(depositId, deposit);
                        break;

                    case 5:

                        System.out.print("Enter Account Number: ");
                        int withdrawId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Amount: ");
                        double withdraw = Double.parseDouble(sc.nextLine());

                        bank.withdrawMoney(withdrawId, withdraw);
                        break;

                    case 6:

                        System.out.print("Sender Account Number: ");
                        int sender = Integer.parseInt(sc.nextLine());

                        System.out.print("Receiver Account Number: ");
                        int receiver = Integer.parseInt(sc.nextLine());

                        System.out.print("Transfer Amount: ");
                        double amount = Double.parseDouble(sc.nextLine());

                        bank.transferMoney(sender, receiver, amount);
                        break;

                    case 7:

                        System.out.print("Enter Account Number: ");
                        int historyId = Integer.parseInt(sc.nextLine());

                        bank.transactionHistory(historyId);
                        break;

                    case 0:
                        System.out.println("Thank you for banking with us!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numeric input!");
            }
        }

        sc.close();
    }
}
