package repository;

import config.DatabaseConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionRepository {

    public double getBalance(String accountNumber) throws Exception {

        Connection conn = DatabaseConfig.getConnection();

        String sql = "SELECT balance FROM accounts WHERE account_number=?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, accountNumber);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getDouble("balance");
        }

        throw new Exception("Account not found");
    }

    public void updateBalance(String accountNumber, double newBalance) throws Exception {

        Connection conn = DatabaseConfig.getConnection();

        String sql = "UPDATE accounts SET balance=? WHERE account_number=?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDouble(1, newBalance);
        ps.setString(2, accountNumber);

        ps.executeUpdate();
    }

    public void recordTransaction(String accountNumber, String type, double amount) throws Exception {

        Connection conn = DatabaseConfig.getConnection();

        String sql = "INSERT INTO transactions(account_number, transaction_type, amount) VALUES(?,?,?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, accountNumber);
        ps.setString(2, type);
        ps.setDouble(3, amount);

        ps.executeUpdate();
    }
}