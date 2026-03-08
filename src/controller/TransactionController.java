package controller;

import service.TransactionService;

public class TransactionController {

    private TransactionService service = new TransactionService();

    public void deposit(String accountNumber, double amount) {

        try {

            service.deposit(accountNumber, amount);

            System.out.println("Deposit successful");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    public void withdraw(String accountNumber, double amount) {

        try {

            service.withdraw(accountNumber, amount);

            System.out.println("Withdrawal successful");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    public void checkBalance(String accountNumber) {

        try {

            double balance = service.checkBalance(accountNumber);

            System.out.println("Current Balance: " + balance);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}