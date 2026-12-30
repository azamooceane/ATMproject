import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private String accountNumber;
    private String ownerName;
    private String pin;
    private double balance;
    private boolean blocked;
    private List<Transaction> transactions;

    public Account(String accountNumber, String ownerName, String pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.pin = pin;
        this.balance = initialBalance;
        this.blocked = false;
        this.transactions = new ArrayList<>();
    }

    //abstract method implemented by  child classes
    public abstract boolean canWithdraw(double amount);
    public abstract String getAccountType();

    public boolean checkPin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public void blockCard() {
        this.blocked = true;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }

    public Transaction deposit(double amount) {
        if (amount <= 0) return null;
        double oldBal = this.balance;
        this.balance += amount;
        Transaction t = new Transaction("DEPOSIT", amount, oldBal, this.balance);
        transactions.add(t);
        return t;
    }

    public Transaction withdraw(double amount) {
        if (amount <= 0 || !canWithdraw(amount)) {
            return null;
        }
        double oldBal = this.balance;
        this.balance -= amount;
        Transaction t = new Transaction("WITHDRAWAL", amount, oldBal, this.balance);
        transactions.add(t);
        return t;
    }

    public boolean transferTo(Account target, double amount) {
        if (target == null || amount <= 0 || !canWithdraw(amount)) {
            return false;
        }
        double oldBal = this.balance;
        this.balance -= amount;
        transactions.add(new Transaction("TRANSFER OUT", amount, oldBal, this.balance));

        double targetOldBal = target.balance;
        target.balance += amount;
        target.transactions.add(new Transaction("TRANSFER IN", amount, targetOldBal, target.balance));
        return true;
    }

    public List<Transaction> getLast5Transactions() {
        int size = transactions.size();
        int start = Math.max(0, size - 5);
        return transactions.subList(start, size);
    }
}
