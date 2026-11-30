package model;

public class InvestmentAccount extends Account {
    private static final double INTEREST_RATE = 0.05; // 5% monthly[cite: 3]
    private static final double MIN_INITIAL_DEPOSIT = 500.00; // BWP 500.00[cite: 3]

    public InvestmentAccount(String accountNumber, double balance, String branch, Customer holder) {
        super(accountNumber, balance, branch, holder);
        if (balance < MIN_INITIAL_DEPOSIT) {
            System.out.println("Warning: Investment account opened with less than BWP 500.00.");
        }
    }

    @Override
    public void calculateMonthlyInterest() {
        double interest = balance * INTEREST_RATE;
        deposit(interest);
    }
}