public class InvestmentAccount extends Account {
    private static final double INTEREST_RATE = 0.05; // 5% monthly
    private static final double MIN_OPENING_DEPOSIT = 500.00;

    public InvestmentAccount(String accountNumber, double initialDeposit, String branch) {
        super(accountNumber, 0.0, branch);
        if (initialDeposit < MIN_OPENING_DEPOSIT) {
            throw new IllegalArgumentException("Investment account requires at least BWP 500.00.");
        }
        this.balance = initialDeposit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid withdrawal amount or insufficient funds.");
        }
        this.balance -= amount;
    }

    public void addMonthlyInterest() {
        this.balance += this.balance * INTEREST_RATE;
    }
}
