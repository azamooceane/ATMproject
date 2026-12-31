//current class inherite properties and method from the account class

public class CurrentAccount extends Account{

    //define the max overdraft limit (50000 fcfa)
    private static final double OVERDRAFT_LIMIT = -50000.0;

    //constructor to initialize a current account
    public CurrentAccount(String accountNumber, String ownerName, String pin, double initialBalance){

        //call the parent class constructor to initialize account details
        super(accountNumber, ownerName, pin, initialBalance);
    }

    //override the canwithdraw method to check withdrawal conditions
    @Override
    public boolean canWithdraw(double amount) {

        //allow withdrawal only if the balance does not go below -50000fcfa
        return (getBalance() - amount) >= OVERDRAFT_LIMIT;
    }

    //overrid ethe account type method to return the account type
    @Override
    public String getAccountType(){
        return "Current account";
    }
}
