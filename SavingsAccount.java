public class SavingsAccount extends BankAccount {

    private double interestRate;

    // Creates a savings account with a starting balance and interest rate
    public SavingsAccount(String holder, int accountNumber, double balance, double interestRate) {
        super(holder, accountNumber, balance);
        this.interestRate = interestRate;
    }

    //Creates a savings account with no starting balance

    public SavingsAccount(String holder, int accountNumber, double interestRate) {
        super(holder, accountNumber);
        this.interestRate = interestRate;
    }

    // Returns the interest rate.
    public double getInterestRate() {
        return interestRate;
    }

    // Changes the interest rate
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    // Adds interest to the current balance.
    public void addInterest() {
        setBalance(getBalance() + getBalance() * interestRate);
    }

    // Returns a string with savings account information.
    @Override
    public String toString() {
        return super.toString() + " | Interest Rate: " + interestRate;
    }
}