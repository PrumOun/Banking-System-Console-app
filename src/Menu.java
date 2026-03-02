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
        System.out.println("Deposit Money selected.");
    }

    private void withdrawMoney() {
        System.out.println("Withdraw Money selected.");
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
        System.out.println("View Transaction History selected.");
    }
}
