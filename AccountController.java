public class AccountController {
    private Account model;
    private AccountView view;

    public AccountController(Account model, AccountView view) {
        this.model = model;
        this.view = view;
        this.view.getDepositButton().setOnAction(e -> handleDeposit());
    }

    private void handleDeposit() {
        double amount = view.getEnteredAmount();
        if (amount > 0) {
            model.deposit(amount);
            view.updateBalanceDisplay(model.getBalance());
        }
    }
}
