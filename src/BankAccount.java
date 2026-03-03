import java.time.LocalDateTime;
import java.util.ArrayList;

public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private ArrayList<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountInfo() {
        return "Account Number: " + accountNumber +
                "\nAccount Holder: " + accountHolderName +
                "\nBalance: " + balance;
    }

    public void deposit(double amount){
        if (amount <= 0){
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }

        this.balance += amount;

        transactions.add(new Transaction(TransactionType.DEPOSIT, amount));
    }

    public void withdraw(double amount){
        if (amount <= 0){
            throw new IllegalArgumentException("INVALID_AMOUNT");
        }else if(amount > this.balance){
            throw new IllegalArgumentException("INSUFFICIENT_BALANCE");
        }

        this.balance -= amount;
        transactions.add(new Transaction(TransactionType.WITHDRAW, amount));
    }
}
