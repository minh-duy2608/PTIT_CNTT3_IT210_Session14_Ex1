package com.restaurant.ex1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Service
public class PaymentService {

    @Autowired
    private DataSource dataSource;

    public void processPayment(Long orderId, Long walletId, double totalAmount) {
        Connection conn = null;
        try {
            conn = dataSource.getConnection();

            conn.setAutoCommit(false);

            String sqlOrder = "UPDATE orders SET status = 'PAID' WHERE id = ?";
            try (PreparedStatement psOrder = conn.prepareStatement(sqlOrder)) {
                psOrder.setLong(1, orderId);
                psOrder.executeUpdate();
            }
            if (true) {
                throw new RuntimeException("Lỗi kết nối giữa chừng");
            }

            String sqlWallet = "UPDATE wallets SET balance = balance - ? WHERE id = ?";
            try (PreparedStatement psWallet = conn.prepareStatement(sqlWallet)) {
                psWallet.setDouble(1, totalAmount);
                psWallet.setLong(2, walletId);
                psWallet.executeUpdate();
            }

            conn.commit();
            System.out.println("Thanh toán thành công");

        } catch (Exception e) {
            try {
                if (conn != null) {
                    conn.rollback();
                    System.err.println(" ROLLBACK THÀNH CÔNG");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            System.err.println("Lỗi: " + e.getMessage());
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}