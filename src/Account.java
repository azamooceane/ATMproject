//import arraylist to store transactions
import java.util.ArrayList;
import java.util.List; //manage the collection of transaction

// declare private variables to store account information
public abstract class Account {
    private String accountNumber;
    private String ownerName;
    private String pin;
    private double balance;
    private boolean blocked;
    private List<Transaction> transactions;

    //constructor to initialize a bank account
    public Account(String accountNumber, String ownerName, String pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.pin = pin;
        this.balance = initialBalance;
        this.blocked = false;
        // create an empty list to store account transactions
        this.transactions = new ArrayList<>();
    }

    //abstract method implemented by  child classes
    public abstract boolean canWithdraw(double amount);
    public abstract String getAccountType();

    //method to verify whether the entered PIN id correct
    public boolean checkPin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    //method to block the account
    public void blockCard() {
        this.blocked = true;
    }
    //check whether the card is blocked
    public boolean isBlocked() {
        return blocked;
    }

    //getters methods to access private account information
    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }

    //method to deposit money into the account
    public Transaction deposit(double amount) {
        //reject zero or negative amount
        if (amount <= 0) return null;
        double oldBal = this.balance;  //store the previous balance b4 updating it
        this.balance += amount;   //add the deposit amount to the current balance

        //create and store a deposit transaction
        Transaction t = new Transaction("DEPOSIT", amount, oldBal, this.balance);
        transactions.add(t);
        //return the transaction details
        return t;
    }

    //method to withdraw money from the account
    public Transaction withdraw(double amount) {

        //check whether the amount is valid and withdrawal is allowed
        if (amount <= 0 || !canWithdraw(amount)) {
            return null;
        }
        //store the previous balance before updating it
        double oldBal = this.balance;
        //deduct the withdrawal amount from the balance
        this.balance -= amount;

        //create and store a withdrawal transaction
        Transaction t = new Transaction("WITHDRAWAL", amount, oldBal, this.balance);
        transactions.add(t);
        return t;  //return transaction details
    }

    //method to transfer money from this account to another account
    public boolean transferTo(Account target, double amount) {

        //check whether the target account exists and the tranfer is allowed
        if (target == null || amount <= 0 || !canWithdraw(amount)) {
            return false;
        }
        //store the sender's previous balance
        double oldBal = this.balance;
        this.balance -= amount;  //deduct the withdrawal amount from the balance

        //record the outgoing transfer transaction
        transactions.add(new Transaction("TRANSFER OUT", amount, oldBal, this.balance));

        //store the receiver's previous balance
        double targetOldBal = target.balance;
        target.balance += amount;  //add the transfer amount to the receivers account

        //record the incoming tranfer transaction
        target.transactions.add(new Transaction("TRANSFER IN", amount, targetOldBal, target.balance));
        //return true to indicate that the transaction was successful
        return true;
    }

    //method to retrieve the five most recent transactions
    public List<Transaction> getLast5Transactions() {
        //get the total number of transactions
        int size = transactions.size();
        int start = Math.max(0, size - 5);  //calculate the starting index of the last five transactions

        //return the most recent transactions
        return transactions.subList(start, size);
    }
}
