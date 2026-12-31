//import list to handle a collection of transactions
import java.util.List;

public class Screen {

    //method to display the ATM machine interface
    public void drawATM() {
        System.out.println(" ______________________");
        System.out.println(" | _______BANK________ |");
        System.out.println(" |   _______________   |");
        System.out.println(" |   | INSERT CARD |   |");
        System.out.println(" |   ---------------   |");
        System.out.println(" |    [1] [2] [3]      |");
        System.out.println(" |    [4] [5] [6] ===  |");
        System.out.println(" |    [7] [8] [9] CARD |");
        System.out.println(" |        [0]          |");
        System.out.println(" |_____________________|");
        System.out.println(" |  |_____CASH______|  |");
        System.out.println(" |_____________________|\n");
    }

    //method to display the number of PIN attempts remaining
    public void showPinTries(int triesLeft){
        System.out.print("PIN tries left: ");

        //display 3 symbols to represent the available attempts
        for (int i = 0; i < 3; i++){
            if (i < triesLeft){
                System.out.print("[*]");
            }else{
                System.out.print("[]");
            }
        }
        System.out.println();
    }

    //method to display the menu for the current account
    public void showMenu(Account acc) {
        System.out.println("Hello " + acc.getOwnerName().toUpperCase() + "("
        + acc.getAccountType() + ")");
        System.out.println(" 1. Check balance");
        System.out.println(" 2. Deposit");
        System.out.println(" 3. Withdraw");
        System.out.println(" 4. Transfer");
        System.out.println(" 5. Last 5 transactions");
        System.out.println(" 0. Exit");
        System.out.println("Your choice: ");
    }

    //print a receipt after a financial transaction(withdrawal)
    public void printReceipt(Transaction t){
        System.out.println("+-------------------------------------------+");
        System.out.printf(" | %-38s   |%n", t.getType() + " RECEIPT");
        System.out.println("+-------------------------------------------+");

        //display the transaction date and other financial details
        System.out.printf(" | Date  :              %-23s |%n", t.getDate());
        System.out.printf(" | Old balance :  %20.2f FCFA |%n", t.getOldBalance());
        System.out.printf(" | Amount  :      %20.2f FCFA |%n", t.getAmount());
        System.out.printf(" | New balance  : %20.2f FCFA |%n", t.getNewBalance());
        System.out.println("+--------------------------------------------+");

    }

    //print the current account balance
    public void printBalanceReceipt(Account acc){
        System.out.println("+-----------------------------------------+");
        System.out.println("|      BALANCE INQUIRY                    |");
        System.out.println("+-----------------------------------------+");
        //display the account number
        System.out.printf("| Account   %25s     |%n",acc.getAccountNumber());
        System.out.printf("| Balance   %,20.0f FCFA      |%n", acc.getBalance());
        System.out.println("+-----------------------------------------+");
    }

    //method to display the 5 most recent transactions
    public void printTransactions(List<Transaction>list){
        System.out.println("+-------------------------------------------------------------------------------------+");
        System.out.println("|                        LAST 5 TRANSACTIONS                                          |");
        System.out.println("+-------------------------------------------------------------------------------------+");

        //check whether the transaction list is empty
        if(list.isEmpty()) {
            System.out.println("| No transactions recorded yet.                                                   |");
        }else{

            //loop through the list and display each transaction
            for (Transaction t: list){
                System.out.printf("| %-65s|%n", t.toString());
            }
        }
        System.out.println("+-------------------------------------------------------------------------------------+");
    }
}
