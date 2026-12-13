package com.yashik.shockpulse.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.yashik.shockpulse.model.Customer;
import com.yashik.shockpulse.util.DBConnectionManager;

public class CustomerDAO {
    public int insertCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers (customer_id, name, wallet_balance) VALUES (?, ?, ?)";
        try (Connection conn = DBConnectionManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, customer.getCustomerId());
            pstmt.setString(2, customer.getName());
            pstmt.setBigDecimal(3, customer.getWalletBalance());
            return pstmt.executeUpdate();
        }
    }
}
