package com.mobilestore.test;

import com.mobilestore.config.DatabaseConfig;
import com.mobilestore.dao.UserDAO;
import com.mobilestore.dao.ProductDAO;
import com.mobilestore.model.User;
import com.mobilestore.model.Product;

import java.sql.Connection;
import java.util.List;

/**
 * Test class để kiểm tra kết nối database và các chức năng cơ bản
 */
public class DatabaseTest {
    
    public static void main(String[] args) {
        System.out.println("=== MOBILESTORE DATABASE TEST ===\n");
        
        // Test 1: Kiểm tra kết nối database
        testDatabaseConnection();
        
        // Test 2: Kiểm tra UserDAO
        testUserDAO();
        
        // Test 3: Kiểm tra ProductDAO
        testProductDAO();
        
        System.out.println("\n=== TEST HOÀN THÀNH ===");
    }
    
    /**
     * Test kết nối database
     */
    private static void testDatabaseConnection() {
        System.out.println("1. Kiểm tra kết nối database...");
        
        try {
            Connection conn = DatabaseConfig.getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ Kết nối database thành công!");
                System.out.println("   - Database: " + conn.getMetaData().getDatabaseProductName());
                System.out.println("   - Version: " + conn.getMetaData().getDatabaseProductVersion());
                conn.close();
            } else {
                System.out.println("❌ Kết nối database thất bại!");
            }
        } catch (Exception e) {
            System.out.println("❌ Lỗi kết nối database: " + e.getMessage());
            System.out.println("   Hãy kiểm tra:");
            System.out.println("   - XAMPP MySQL đã khởi động chưa?");
            System.out.println("   - Database mobilestore_db đã được import chưa?");
            System.out.println("   - Thông tin kết nối trong DatabaseConfig.java có đúng không?");
        }
        System.out.println();
    }
    
    /**
     * Test UserDAO
     */
    private static void testUserDAO() {
        System.out.println("2. Kiểm tra UserDAO...");
        
        try {
            UserDAO userDAO = new UserDAO();
            
            // Test lấy tất cả users
            List<User> users = userDAO.getAllUsers();
            System.out.println("✅ Lấy danh sách users thành công!");
            System.out.println("   - Số lượng users: " + users.size());
            
            // Test tìm user theo username
            User adminUser = userDAO.getUserByUsername("admin");
            if (adminUser != null) {
                System.out.println("✅ Tìm user 'admin' thành công!");
                System.out.println("   - Username: " + adminUser.getUsername());
                System.out.println("   - Role: " + adminUser.getRole());
            } else {
                System.out.println("❌ Không tìm thấy user 'admin'");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Lỗi UserDAO: " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Test ProductDAO
     */
    private static void testProductDAO() {
        System.out.println("3. Kiểm tra ProductDAO...");
        
        try {
            ProductDAO productDAO = new ProductDAO();
            
            // Test lấy tất cả products
            List<Product> products = productDAO.getAllProducts();
            System.out.println("✅ Lấy danh sách products thành công!");
            System.out.println("   - Số lượng products: " + products.size());
            
            // Test lấy product theo ID
            Product product = productDAO.getProductById(1);
            if (product != null) {
                System.out.println("✅ Tìm product ID=1 thành công!");
                System.out.println("   - Tên: " + product.getName());
                System.out.println("   - Giá: " + product.getPrice());
            } else {
                System.out.println("❌ Không tìm thấy product ID=1");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Lỗi ProductDAO: " + e.getMessage());
        }
        System.out.println();
    }
} 