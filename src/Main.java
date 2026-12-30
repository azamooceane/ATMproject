import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();
        Screen screen = new Screen();

        // setup demo accounts (both hold 20000fcfa)
        Account savings = new SavingsAccount("1001", "Oceane", "1234", 20000.0);
        Account current = new CurrentAccount("2002", "Amina", "5678", 20000.0);
        bank.addAccount(savings);
        bank.addAccount(current);

        while(true) {
            screen.drawATM();
            System.out.println("Demo Account -> Savings: 1001(PIN:1234) | Current: 2002(PIN: 5678)");
            System.out.print("Enter account number(or 'quit' to close ATM): ");
            String accNum = scanner.nextLine().trim();

            if (accNum.equalsIgnoreCase("quit")) {
                System.out.println("ATM shutting down. Goodbye!");
                break;
            }

            Account account = bank.findAccount(accNum);
            if (account == null) {
                System.out.println("Account not found.\n");
                continue;
            }

            if (account.isBlocked()) {
                System.out.println("CARD BLOCKED! Please contact your bank.\n");
                continue;
            }

            //pin authentication (3 attempts)
            int tiesLeft = 3;
            boolean authenticated = false;

            int triesLeft = 3;
            while (triesLeft > 0) {
                screen.showPinTries(triesLeft);
                System.out.print("Enter PIN:");
                String pin = scanner.nextLine().trim();

                if (account.checkPin(pin)) {
                    authenticated = true;
                    break;
                } else {
                    triesLeft --;
                    System.out.println("Incorrect PIN.");
                }
            }

            if (!authenticated) {
                account.blockCard();
                System.out.println("3 wrong PINs entered. Your card is now BLOCKED!\n");
                continue;
            }
            //logged-in Menu loop
            boolean sessionActive = true;
            while (sessionActive) {
                screen.showMenu(account);
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        screen.printBalanceReceipt(account);
                        break;

                    case "2":
                        System.out.print("Amount to deposit: ");
                        double depAmount = Double.parseDouble(scanner.nextLine());
                        Transaction depTx = account.deposit(depAmount);
                        if (depTx != null) {
                            screen.printReceipt(depTx);
                        } else {
                            System.out.println("Invalid amount.");
                        }
                        break;

                    case "3":
                        System.out.print("Amount to withdraw.");
                        double withAmount = Double.parseDouble(scanner.nextLine());
                        Transaction withTx = account.withdraw(withAmount);
                        if(withTx != null) {
                            screen.printReceipt(withTx);
                        } else {
                            System.out.println("Transaction refused: Insufficient funds or limit reached!");
                        }
                        break;

                    case "4":
                        System.out.print("Target account number: ");
                        String targetNum = scanner.nextLine().trim();
                        Account targetAcc = bank.findAccount(targetNum);
                        if(targetAcc == null || targetAcc == account) {
                            System.out.println("Invalid target account.");
                            break;
                        }
                        System.out.print("Amount to tranfer.");
                        double transAmount = Double.parseDouble(scanner.nextLine());
                        if (account.transferTo(targetAcc, transAmount)) {
                            System.out.println("Transfer succeeful!");
                            List<Transaction>recent = account.getLast5Transactions();
                            screen.printReceipt(recent.get(recent.size() -1));
                        } else {
                            System.out.println("Transfer refused: Insufficient funds or limit reached!");
                        }
                        break;

                    case "5":
                        screen.printTransactions(account.getLast5Transactions());
                        break;

                    case "0":
                        System.out.println("Thank you! Please take your card.\n");
                        sessionActive = false;
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        }
        scanner.close();

    }
}