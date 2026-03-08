package service;

import repository.TransactionRepository;

public class TransactionService {

    private TransactionRepository repository = new TransactionRepository();

    public void deposit(String accountNumber, double amount) throws Exception {

        double balance = repository.getBalance(accountNumber);

        double newBalance = balance + amount;

        repository.updateBalance(accountNumber, newBalance);

        repository.recordTransaction(accountNumber, "DEPOSIT", amount);
    }

    public void withdraw(String accountNumber, double amount) throws Exception {

        double balance = repository.getBalance(accountNumber);

        if (balance < amount) {
            throw new Exception("Insufficient Balance");
        }

        double newBalance = balance - amount;

        repository.updateBalance(accountNumber, newBalance);

        repository.recordTransaction(accountNumber, "WITHDRAWAL", amount);
    }

    public double checkBalance(String accountNumber) throws Exception {

        return repository.getBalance(accountNumber);
    }
}