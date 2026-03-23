public class BankAccount implements Comparable<BankAccount> {

    private String holder;
    private int accountNumber;
    private double balance;
    private int missedPayments;

    // Creates an account with holder, number, and starting balance this is the main constructor for normal accounts.
  
    public BankAccount(String holder, int accountNumber, double balance) {
        this.holder = holder;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.missedPayments = 0;
    }

    // Creates an account with no starting balance this overloaded constructor helps satisfy the constructor requirement.
    public BankAccount(String holder, int accountNumber) {
        this(holder, accountNumber, 0);
    }

    //Returns the account holder's name.
    public String getHolder() {
        return holder;
    }

    // Returns the account number.

    public int getAccountNumber() {
        return accountNumber;
    }

    //Returns the current balance.
    public double getBalance() {
        return balance;
    }

    // Returns the number of missed payments
    public int getMissedPayments() {
        return missedPayments;
    }

    //Changes the holder name.
    public void setHolder(String holder) {
        this.holder = holder;
    }

    //Changes the account number.

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    //Changes the balance.
    public void setBalance(double balance) {
        this.balance = balance;
    }

    //Changes the missed payment count.

    public void setMissedPayments(int missedPayments) {
        this.missedPayments = missedPayments;
    }

    //Adds money to the balance if the amount is positive.
 
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Removes money from the balance if the amount is positive.
    public void withdraw(double amount) {
        if (amount > 0) {
            balance -= amount;
        }
    }

    // Records a missed payment by increasing the count by one.
    public void missPayment() {
        missedPayments++;
    }

    // Gives a simple estimated credit score based on missed payments and balance.
    public int getCreditScore() {
        int score = 700 - (missedPayments * 40);

        if (balance > 2000) {
            score += 20;
        }

        if (score < 300) {
            score = 300;
        }

        return score;
    }

    // Returns a string showing the main account details.
    @Override
    public String toString() {
        return holder + " | #" + accountNumber + " | Balance: $" + balance
                + " | Credit Score: " + getCreditScore();
    }

    // Two accounts are equal if they have the same account number.
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof BankAccount) {
            BankAccount other = (BankAccount) obj;
            return this.accountNumber == other.accountNumber;
        }
        return false;
    }

    // Compares accounts by credit score so they can be sorted.
    @Override
    public int compareTo(BankAccount other) {
        return this.getCreditScore() - other.getCreditScore();
    }
}