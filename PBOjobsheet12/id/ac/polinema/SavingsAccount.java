package id.ac.polinema;

public class SavingsAccount extends Account implements InterestBearing {
    private static final double MIN_BALANCE = 50000;
    private double interestRate;

    public SavingsAccount(String accountNumber, Customer owner, double initialBalance, double interestRate) {
        super(accountNumber, owner, initialBalance);
        this.interestRate = interestRate;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return amount > 0 && (balance - amount) >= MIN_BALANCE;
    }

    @Override
    public void applyInterest() {
        deposit(balance * interestRate);
    }

    @Override
    public double monthlyFee() {
        return 0;
    }
}