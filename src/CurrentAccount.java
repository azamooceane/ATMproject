

public class CurrentAccount extends Account{
    private static final double OVERDRAFT_LIMIT = -50000.0;

    public CurrentAccount(String accountNumber, String ownerName, String pin, double initialBalance){
        super(accountNumber, ownerName, pin, initialBalance);
    }

    @Override
    public boolean canWithdraw(double amount) {
        return (getBalance() - amount) >= OVERDRAFT_LIMIT;
    }

    @Override
    public String getAccountType(){
        return "Current account";
    }
}
