import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AccountView {
    private TextField amountField = new TextField();
    private Button depositButton = new Button("Deposit");
    private Label balanceLabel = new Label("Balance: $0.00");

    public void start(Stage primaryStage) {
        VBox root = new VBox(10, new Label("Account Management"), balanceLabel, new Label("Amount:"), amountField, depositButton);
        primaryStage.setScene(new Scene(root, 300, 200));
        primaryStage.setTitle("Banking System - Account");
        primaryStage.show();
    }

    public double getEnteredAmount() {
        try {
            return Double.parseDouble(amountField.getText());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    public Button getDepositButton() { return depositButton; }
    public void updateBalanceDisplay(double balance) {
        balanceLabel.setText("Balance: $" + String.format("%.2f", balance));
    }
}