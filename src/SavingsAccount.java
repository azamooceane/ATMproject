//savingsAccount class inherite properties and method from the account class
public class SavingsAccount extends Account{

    //the min balance that must remain in the savings account
    private static final double MIN_BALANCE = 1000.0;

    //constructor to initialize a saving account
    public SavingsAccount(String accountNumber, String ownerName, String pin, double initialBalance) {

        //call the parent class constructor to initialize account details
        super(accountNumber, ownerName, pin, initialBalance);
    }

    //overriding the canwithdraw method to check withdrawal conditions
    @Override
    public boolean canWithdraw(double amount) {

        //allow withdrawal only if the remaining balance is at least 1000 FCFA
        return (getBalance() - amount) >= MIN_BALANCE;
    }

    //override the get account type method to get the account type
    @Override
    public String getAccountType() {
        return "Savings account";
    }
}
