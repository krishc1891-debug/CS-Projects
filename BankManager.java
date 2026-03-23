import java.util.ArrayList;
import java.util.Collections;

public class BankManager {

    private ArrayList<BankAccount> accounts;

    // Creates a bank manager with an empty list of accounts.
    public BankManager() {
        accounts = new ArrayList<BankAccount>();
    }

    //Adds an account to the list.
    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    // Finds an account by account number.
    public BankAccount findAccount(int number) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == number) {
                return account;
            }
        }
        return null;
    }

    // Calculates the average balance of all accounts.
    public double getAverageBalance() {
        if (accounts.size() == 0) {
            return 0;
        }

        double total = 0;
        for (BankAccount account : accounts) {
            total += account.getBalance();
        }
        return total / accounts.size();
    }

    // Sorts the accounts by credit score.
    public void sortAccounts() {
        Collections.sort(accounts);
    }

    // Prints all accounts
    public void printAccounts() {
        for (BankAccount account : accounts) {
            System.out.println(account);
        }
    }
}