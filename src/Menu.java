import utils.InputHelper;

public class Menu {
    public void showMenu(){
        System.out.println("\n=================Banking System=================");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. View Transaction History");
        System.out.println("0. Exit");
    }
    public void handleChoice(){
        int choice;
        do{
            showMenu();
            choice = InputHelper.readChoice("Choose an Option: ", 0, 5);
            switch (choice){
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    viewTransactionsHistory();
                    break;
                case 0:
                    System.out.println("Exiting!.... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }while(choice != 0);
    }
    private void createAccount() {
        String name = InputHelper.readNonEmptyString("Enter account holder name: ");
        BankAccount account = Bank.createAccount(name);
        System.out.println("Account created successfully!");
        System.out.println("Account Number: " + account.getAccountNumber());
    }

    private void depositMoney() {
        try {
            String accountNumber = InputHelper.readNonEmptyString("Enter account number: ");
            BankAccount account = Bank.findAccountByNumber(accountNumber);

            double amount = InputHelper.readPositiveDouble("Enter deposit amount: ");
            account.deposit(amount);

            System.out.println("Deposit successful!");
            System.out.println("New Balance: $" + account.getBalance());
        }catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void withdrawMoney() {
        try{
            String accountNumber = InputHelper.readNonEmptyString("Enter account number: ");
            BankAccount account = Bank.findAccountByNumber(accountNumber);

            while (true){
                double amount = InputHelper.readPositiveDouble("Enter withdraw amount: ");
                try{
                    account.withdraw(amount);

                    System.out.println("Withdraw successful!");
                    System.out.println("New Balance: $" + account.getBalance());
                    break;
                }catch (IllegalArgumentException e){
                    if (e.getMessage().equals("INSUFFICIENT_BALANCE")) {

                        System.out.println("Insufficient balance.");
                        System.out.println("Your current balance: $" + account.getBalance());
                        System.out.println("Please enter a smaller amount.");

                    } else if (e.getMessage().equals("INVALID_AMOUNT")) {

                        System.out.println("Amount must be greater than 0.");

                    } else {
                        System.out.println("Error: " + e.getMessage());
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void checkBalance() {
        try {
            String accountNumber = InputHelper.readString("Enter account number: ");
            BankAccount account = Bank.findAccountByNumber(accountNumber);
            System.out.println(account.getAccountInfo());
        }catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewTransactionsHistory() {
        try{
            String accountNumber = InputHelper.readNonEmptyString("Enter account number: ");
            BankAccount account = Bank.findAccountByNumber(accountNumber);

            System.out.println("\n====== Transaction History ======");
            if (account.getTransactions().isEmpty()){
                System.out.println("No transactions found.");
                return;
            }
            for (Transaction t : account.getTransactions()) {
                System.out.println(t);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
