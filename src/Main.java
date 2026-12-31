//import list to handle transaction history
import java.util.List;
import java.util.Scanner;//import scanner to read user input

//program execution
public class Main {
    public static void main(String[] args) {

        //create object for user input, bank management and ATM display
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();
        Screen screen = new Screen();

        // setup demo accounts (both hold 20000fcfa)
        Account savings = new SavingsAccount("1001", "Oceane", "1234", 20000.0);
        Account current = new CurrentAccount("2002", "Amina", "5678", 20000.0);
        //add the demo account to the bank
        bank.addAccount(savings);
        bank.addAccount(current);

        //keep the atm running until the user chooses to quit
        while(true) {
            //display the interface
            screen.drawATM();

            //display the demo account details for testing
            System.out.println("Demo Account -> Savings: 1001(PIN:1234) | Current: 2002(PIN: 5678)");

            //ask the user to enter an account number
            System.out.print("Enter account number(or 'quit' to close ATM): ");
            String accNum = scanner.nextLine().trim();

            //check if the user want to shut down the system
            if (accNum.equalsIgnoreCase("quit")) {
                System.out.println("ATM shutting down. Goodbye!");
                break;
            }

            //search for the account using the entered account number
            Account account = bank.findAccount(accNum);
            if (account == null) {              //check whether the account exists
                System.out.println("Account not found.\n");
                continue;
            }
            //check whether the card has been blocked
            if (account.isBlocked()) {
                System.out.println("CARD BLOCKED! Please contact your bank.\n");
                continue;
            }

            //pin authentication (3 attempts)
            int tiesLeft = 3;
            boolean authenticated = false;

            int triesLeft = 3;

            //repeat PIN verification while attempts are available
            while (triesLeft > 0) {
                screen.showPinTries(triesLeft);  //display the number of remaining PIN attempts
                System.out.print("Enter PIN:");
                String pin = scanner.nextLine().trim();

                //verify whether the entered PIN is correct
                if (account.checkPin(pin)) {
                    authenticated = true;
                    break;
                } else {
                    triesLeft --;
                    System.out.println("Incorrect PIN.");
                }
            }
            //block the card if all three PIN attempts are incorrect
            if (!authenticated) {
                account.blockCard();
                System.out.println("3 wrong PINs entered. Your card is now BLOCKED!\n");
                continue;
            }
            //logged-in Menu loop(start after successful authentication)
            boolean sessionActive = true;
            while (sessionActive) {     //keep displaying the menu until user decide to exit
                screen.showMenu(account);  //display the available banking operation
                String choice = scanner.nextLine().trim(); // read the user's menu choice

                //perform an operation based on the selected option
                switch (choice) {
                    case "1":  // check account balance
                        screen.printBalanceReceipt(account);
                        break;

                    case "2":  //deposit money into the account
                        System.out.print("Amount to deposit: ");
                        double depAmount = Double.parseDouble(scanner.nextLine());

                        //process the deposit and generate a transaction receipt
                        Transaction depTx = account.deposit(depAmount);
                        if (depTx != null) {
                            screen.printReceipt(depTx);
                        } else {
                            System.out.println("Invalid amount.");
                        }
                        break;

                    case "3":  // withdraw money from the account
                        System.out.print("Amount to withdraw.");
                        double withAmount = Double.parseDouble(scanner.nextLine());

                        // process the withdrawal and generate a receipt
                        Transaction withTx = account.withdraw(withAmount);
                        if(withTx != null) {
                            screen.printReceipt(withTx);
                        } else {
                            System.out.println("Transaction refused: Insufficient funds or limit reached!");
                        }
                        break;

                    case "4":  //Transfer money to another account
                        System.out.print("Target account number: "); //ask for the destination account number
                        String targetNum = scanner.nextLine().trim();

                        // search for the destination account
                        Account targetAcc = bank.findAccount(targetNum);

                        // prevent transfers to non-existing accounts or the same account
                        if(targetAcc == null || targetAcc == account) {
                            System.out.println("Invalid target account.");
                            break;
                        }
                        //ask for the amount to transfer
                        System.out.print("Amount to tranfer.");
                        double transAmount = Double.parseDouble(scanner.nextLine());

                        //process the transfer and check whether it was successful
                        if (account.transferTo(targetAcc, transAmount)) {
                            System.out.println("Transfer succeeful!");

                            //retrieve the most recent transaction
                            List<Transaction>recent = account.getLast5Transactions();
                            //display the transaction receipt
                            screen.printReceipt(recent.get(recent.size() -1));
                        } else {
                            System.out.println("Transfer refused: Insufficient funds or limit reached!");
                        }
                        break;

                    case "5":  //display the five most recent transaction
                        screen.printTransactions(account.getLast5Transactions());
                        break;

                    case "0":  //exit the current session
                        System.out.println("Thank you! Please take your card.\n");
                        sessionActive = false;
                        break;

                    default:  //handle invalid menu choices
                        System.out.println("Invalid choice. Try again.");
                }
            }
        }

        //close the scanner when the atm program terminates
        scanner.close();

    }
}