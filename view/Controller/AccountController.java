// File: controller/AccountController.java
package controller;

import model.Account;
import javax.swing.text.View.AccountView;

public class AccountController {
    private Account model;
    private AccountView view;

    public AccountController(Account model, AccountView view) {
        this.model = model;
        this.view = view;

        // Link button click in the GUI to the business logic
        this.view.getDepositButton().setOnAction(e -> handleDeposit());
    }

    private void handleDeposit() {
        try {
            double amount = Double.parseDouble(view.getAmountInput());
            model.deposit(amount); // Call core business logic
            view.updateBalanceDisplay(model.getBalance()); // Refresh GUI view
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric amount.");
        }
    }
}