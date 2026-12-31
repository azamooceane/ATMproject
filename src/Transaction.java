//import classes use to handle date and time
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//declare variables to store transaction details
public class Transaction {
    private String type;
    private double amount;
    private double oldBalance;
    private double newBalance;
    private String date;

    //constructor to initialize a new transaction
    public Transaction(String type, double amount, double oldBalance, double newBalance) {
        this.type = type;
        this.amount = amount;
        this.oldBalance = oldBalance;
        this.newBalance = newBalance;

        //define date and time format
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM:yyyy HH:mm");
        //get the current date and time
        this.date = LocalDateTime.now().format(dtf);
    }

    //getter method to return the transaction type,amount,old account balance, new balance and date
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public double getOldBalance() { return oldBalance; }
    public double getNewBalance() { return newBalance; }
    public String getDate() { return date; }

    //overriding the tostring method to display transaction details
    @Override
    public String toString() {

        //format and return the transaction information
        return String.format("[%s] %-12s | Amount: %, 10.0f FCFA | Balance: %, 10.0f FCFA",
                date, type, amount, newBalance);
    }
}
