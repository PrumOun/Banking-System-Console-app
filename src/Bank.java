import java.util.ArrayList;

public class Bank {
    private static final ArrayList<BankAccount> accounts = new ArrayList<>();
    private static int accountCounter = 1;

    public static BankAccount createAccount(String accountName){
        String accountNumber = String.format("001%05d", accountCounter);
        BankAccount account = new BankAccount(accountNumber, accountName, 0.0);
        accounts.add(account);
        accountCounter++;
        return account;
    }

    public static BankAccount findAccountByNumber(String accountNumber){
        for (BankAccount account: accounts){
            if (account.getAccountNumber().equals(accountNumber)){
                return account;
            }
        }
        throw new IllegalArgumentException("Account not found!");
    }
}
