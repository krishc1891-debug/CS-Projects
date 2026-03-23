/*
 * Problem Description:
 * This program manages bank accounts and savings accounts. It allows a user to
 * store accounts, deposit and withdraw money, record missed payments, and view
 * a simple estimated credit score. A SavingsAccount is a kind of BankAccount,
 * so inheritance is used. The BankManager class stores all accounts in an
 * ArrayList and does operations like printing, searching, sorting, and
 * calculating the average balance.
 *
 * Class Descriptions:
 * BankAccount stores basic account data and credit score behavior.
 * SavingsAccount extends BankAccount by adding an interest rate.
 * BankManager stores multiple accounts using an ArrayList.
 */

public class Tester {

    public static void main(String[] args) {
        BankManager bank = new BankManager();

        BankAccount a1 = new BankAccount("Krish's Bank Account 1", 67, 118230.03);
        BankAccount a2 = new BankAccount("Krish's Bank Account 2", 41);
        SavingsAccount a3 = new SavingsAccount("Krish", 69, 6967420.09, 0.05);

        a1.deposit(200);
        a2.deposit(500);
        a2.missPayment();
        a3.addInterest();

        bank.addAccount(a1);
        bank.addAccount(a2);
        bank.addAccount(a3);

        System.out.println("All Accounts:");
        bank.printAccounts();

        System.out.println();
        System.out.println("Average Balance: " + bank.getAverageBalance());

        System.out.println();
        System.out.println("Found Account:");
        System.out.println(bank.findAccount(103));

        System.out.println();
        bank.sortAccounts();
        System.out.println("Sorted Accounts:");
        bank.printAccounts();
    }
}