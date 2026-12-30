import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String type;
    private double amount;
    private double oldBalance;
    private double newBalance;
    private String date;

    public Transaction(String type, double amount, double oldBalance, double newBalance) {
        this.type = type;
        this.amount = amount;
        this.oldBalance = oldBalance;
        this.newBalance = newBalance;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM:yyyy HH:mm");
        this.date = LocalDateTime.now().format(dtf);
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public double getOldBalance() { return oldBalance; }
    public double getNewBalance() { return newBalance; }
    public String getDate() { return date; }

    @Override
    public String toString() {
        return String.format("[%s] %-12s | Amount: %, 10.0f FCFA | Balance: %, 10.0f FCFA",
                date, type, amount, newBalance);
    }
}
