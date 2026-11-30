public class ChequeAccount extends Account {
    private String companyName;
    private String companyAddress;

    public ChequeAccount(String accountNumber, double balance, String branch, String companyName, String companyAddress) {
        super(accountNumber, balance, branch);
        this.companyName = companyName;
        this.companyAddress = companyAddress;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid withdrawal amount or insufficient funds.");
        }
        this.balance -= amount;
    }
}
