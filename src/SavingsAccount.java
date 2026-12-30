
public class SavingsAccount extends Account{
    private static final double MIN_BALANCE = 1000.0;

    public SavingsAccount(String accountNumber, String ownerName, String pin, double initialBalance) {
        super(accountNumber, ownerName, pin, initialBalance);
    }

    @Override
    public boolean canWithdraw(double amount) {
        return (getBalance() - amount) >= MIN_BALANCE;
    }

    @Override
    public String getAccountType() {
        return "Savings account";
    }
}
