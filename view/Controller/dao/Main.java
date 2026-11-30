package main;

import controller.AccountController;
import dao.AccountDAO;
import javafx.application.Application;
import javafx.stage.Stage;
import model.Customer;
import model.SavingsAccount;
import view.AccountView;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. Initialize Database DAO
        AccountDAO accountDAO = new AccountDAO();

        // 2. Create Core Model data (Customer & Account)
        Customer customer = new Customer("Thomo", "Sebifelo", "Gaborone");
        SavingsAccount account = new SavingsAccount("ACC-999", 1000.00, "Main Branch", customer);
        customer.addAccount(account);

        // 3. Create GUI View
        AccountView view = new AccountView();

        // 4. Link View and Model via the Controller
        AccountController controller = new AccountController(account, view);

        // 5. Launch the window
        view.start(primaryStage);
        
        System.out.println("System fully integrated and launched successfully!");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
