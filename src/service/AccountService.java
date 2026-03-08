package service;

import model.Account;
import repository.AccountRepository;

public class AccountService {

    private AccountRepository repository = new AccountRepository();
    public void createAccount(Account account) throws Exception {

        if (account.getAccountNumber() == null || account.getAccountNumber().isEmpty()) {
            throw new Exception("Account number cannot be empty");
        }

        if (account.getAccountHolderName() == null || account.getAccountHolderName().isEmpty()) {
            throw new Exception("Account holder name cannot be empty");
        }

        if (account.getBalance() < 0) {
            throw new Exception("Initial balance cannot be negative");
        }

        repository.createAccount(account);
    }
    public void deposit(String accountNumber, double amount) throws Exception {

        double balance = repository.getBalance(accountNumber);
        balance += amount;

        // update balance query
    }

    public void withdraw(String accountNumber, double amount) throws Exception {

        double balance = repository.getBalance(accountNumber);

        if(balance < amount){
            throw new Exception("Insufficient Balance");
        }

        balance -= amount;

        // update balance query
    }

    public double checkBalance(String accountNumber) throws Exception {
        return repository.getBalance(accountNumber);
    }
}
