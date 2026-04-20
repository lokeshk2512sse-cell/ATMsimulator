import java.util.*;

// Custom Exception
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}

// Transaction Class
class Transaction {
    private String type;
    private double amount;
    private Date date;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.date = new Date();
    }

    public void printTransaction() {
        System.out.println(type + " | Amount: " + amount + " | Date: " + date);
    }
}

// Account Class
class Account {
    private String accNo;
    private String pin;
    private double balance;
    private ArrayList<Transaction> history;

    public Account(String accNo, String pin, double balance) {
        this.accNo = accNo;
        this.pin = pin;
        this.balance = balance;
        this.history = new ArrayList<>();
    }

    public boolean validatePin(String inputPin) {
        return pin.equals(inputPin);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Invalid deposit amount!");
        }
        balance += amount;
        history.add(new Transaction("Deposit", amount));
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new InsufficientBalanceException("Invalid withdraw amount!");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance!");
        }
        balance -= amount;
        history.add(new Transaction("Withdraw", amount));
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Transaction t : history) {
            t.printTransaction();
        }
    }
}

// ATM Class
class ATM {
    private HashMap<String, Account> accounts = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public ATM() {
        // Preloaded accounts
        accounts.put("1001", new Account("1001", "1234", 1000));
        accounts.put("1002", new Account("1002", "4321", 2000));
    }

    public void start() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found!");
            return;
        }

        Account acc = accounts.get(accNo);

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (!acc.validatePin(pin)) {
            System.out.println("Wrong PIN!");
            return;
        }

        int choice;

        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Balance: " + acc.getBalance());
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        double d = sc.nextDouble();
                        acc.deposit(d);
                        System.out.println("Deposit successful!");
                        break;

                    case 3:
                        System.out.print("Enter amount: ");
                        double w = sc.nextDouble();
                        acc.withdraw(w);
                        System.out.println("Withdraw successful!");
                        break;

                    case 4:
                        acc.showHistory();
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid option!");
                }
            } catch (InsufficientBalanceException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 5);
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.start();
    }
}