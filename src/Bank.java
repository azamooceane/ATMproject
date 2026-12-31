//classes use to store and manage account
import java.util.HashMap;
import java.util.Map;

public class Bank {

    //create a hashmap to store accounts using their account number as the key
    private Map<String, Account> accounts = new HashMap<>();

    public void addAccount(Account account) {

        //store the account using os account number as key
        accounts.put(account.getAccountNumber(), account);
    }

    //method to search for an account using its account number
    public Account findAccount(String accountNumber) {

        //check if the account number is null
        if (accountNumber == null)

            //remove extra space and return the matching account
            return null;
        return accounts.get(accountNumber.trim());
    }
}
