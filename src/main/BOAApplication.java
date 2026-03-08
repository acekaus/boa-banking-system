package main;

import controller.AccountController;
import model.Account;

public class BOAApplication {

    public static void main(String[] args) throws Exception {

        AccountController controller = new AccountController();

        Account account = new Account("Amit Swami", "ACC1001", 5000);

        controller.createAccount(account);

        controller.deposit("ACC1001", 2000);

        controller.withdraw("ACC1001", 1000);

        double balance = controller.getBalance("ACC1001");

        System.out.println("Current Balance: " + balance);
    }
}
