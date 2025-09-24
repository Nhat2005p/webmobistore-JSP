package com.mobilestore.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Cấu hình kết nối cơ sở dữ liệu MySQL
 */
public class DatabaseConfig {
    
    // Thông tin kết nối database
    private static final String DB_URL = "jdbc:mysql://localhost:3306/mobilestore_db";
    private static final String DB_USER = "root"; // Thay đổi theo tài khoản MySQL của bạn
    private static final String DB_PASSWORD = ""; // Thay đổi theo mật khẩu MySQL của bạn
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    // Connection pool settings
    private static final int MAX_POOL_SIZE = 10;
    private static final int INITIAL_POOL_SIZE = 5;
    private static final int TIMEOUT = 30000; // 30 seconds
    
    static {
        try {
            // Đăng ký MySQL JDBC Driver
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Không thể tìm thấy MySQL JDBC Driver", e);
        }
    }
    
    /**
     * Lấy kết nối database
     * @return Connection object
     * @throws SQLException nếu có lỗi kết nối
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
    
    /**
     * Kiểm tra kết nối database
     * @return true nếu kết nối thành công
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Lỗi kết nối database: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Đóng kết nối database
     * @param connection Connection cần đóng
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Lỗi đóng kết nối: " + e.getMessage());
            }
        }
    }
    
    /**
     * Lấy thông tin cấu hình database
     * @return String chứa thông tin cấu hình
     */
    public static String getDatabaseInfo() {
        return String.format(
            "Database Configuration:\n" +
            "- URL: %s\n" +
            "- User: %s\n" +
            "- Driver: %s\n" +
            "- Max Pool Size: %d\n" +
            "- Initial Pool Size: %d\n" +
            "- Timeout: %d ms",
            DB_URL, DB_USER, DB_DRIVER, MAX_POOL_SIZE, INITIAL_POOL_SIZE, TIMEOUT
        );
    }
} 