package repository;

import config.DatabaseConfig;
import model.Account;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountRepository {

    public void createAccount(Account account) throws Exception {

        Connection conn = DatabaseConfig.getConnection();

        String sql = "INSERT INTO accounts(account_holder_name,account_number,balance) VALUES(?,?,?)";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, account.getAccountHolderName());
        ps.setString(2, account.getAccountNumber());
        ps.setDouble(3, account.getBalance());

        ps.executeUpdate();
    }

    public double getBalance(String accountNumber) throws Exception {

        Connection conn = DatabaseConfig.getConnection();

        String sql = "SELECT balance FROM accounts WHERE account_number=?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, accountNumber);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            return rs.getDouble("balance");
        }

        return 0;
    }
}