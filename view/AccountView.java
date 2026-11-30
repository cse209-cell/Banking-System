package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AccountView {

    // Screen components (Boundary elements only - no business logic here)
    private Label titleLabel;
    private Label accountInfoLabel;
    private Label balanceLabel;
    private TextField amountField;
    private Button depositButton;
    private Button withdrawButton;
    private Label messageLabel;

    public AccountView() {
        // Initialize all UI elements
        titleLabel = new Label("Account Management");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        accountInfoLabel = new Label("Account: None Selected");
        balanceLabel = new Label("Current Balance: BWP 0.00");
        balanceLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        amountField = new TextField();
        amountField.setPromptText("Enter amount (BWP)");

        depositButton = new Button("Deposit");
        withdrawButton = new Button("Withdraw");

        messageLabel = new Label("");
        messageLabel.setStyle("-fx-text-fill: blue;");
    }

    // Builds and displays the window
    public void start(Stage primaryStage) {
        // Arrange buttons side-by-side
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(depositButton, withdrawButton);

        // Arrange everything vertically
        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(
            titleLabel,
            accountInfoLabel,
            balanceLabel,
            amountField,
            buttonBox,
            messageLabel
        );

        Scene scene = new Scene(root, 350, 280);
        primaryStage.setTitle("Banking System - Account View");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // --- Methods for the Controller to interact with this screen ---

    public Button getDepositButton() {
        return depositButton;
    }

    public Button getWithdrawButton() {
        return withdrawButton;
    }

    public String getAmountInput() {
        return amountField.getText();
    }

    public void clearAmountInput() {
        amountField.clear();
    }

    public void setAccountInfo(String accountNumber, String accountType) {
        accountInfoLabel.setText("Account: " + accountNumber + " (" + accountType + ")");
    }

    public void updateBalanceDisplay(double balance) {
        balanceLabel.setText(String.format("Current Balance: BWP %.2f", balance));
    }

    public void showMessage(String message) {
        messageLabel.setText(message);
    }
}