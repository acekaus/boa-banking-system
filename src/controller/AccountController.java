package controller;

import model.Account;
import service.AccountService;

public class AccountController {

    private AccountService service = new AccountService();

    public void createAccount(Account account) throws Exception {
        service.createAccount(account);
    }

    public void deposit(String accountNumber, double amount) throws Exception {
        service.deposit(accountNumber, amount);
    }

    public void withdraw(String accountNumber, double amount) throws Exception {
        service.withdraw(accountNumber, amount);
    }

    public double getBalance(String accountNumber) throws Exception {
        return service.checkBalance(accountNumber);
    }
}
