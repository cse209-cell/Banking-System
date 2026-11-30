package model;

public class SavingsAccount extends Account {
    private static final double INTEREST_RATE = 0.0005; // 0.05% monthly[cite: 3]

    public SavingsAccount(String accountNumber, double balance, String branch, Customer holder) {
        super(accountNumber, balance, branch, holder);
    }

    // Scenario rule: Savings accounts do not allow withdrawals[cite: 3]
    @Override
    public boolean withdraw(double amount) {
        System.out.println("Transaction Denied: Withdrawals are not allowed from a Savings Account.");
        return false;
    }

    @Override
    public void calculateMonthlyInterest() {
        double interest = balance * INTEREST_RATE;
        deposit(interest);
    }
}