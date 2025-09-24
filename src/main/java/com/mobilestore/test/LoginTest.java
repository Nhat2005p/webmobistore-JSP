package com.mobilestore.test;

import com.mobilestore.business.UserBO;
import com.mobilestore.dao.UserDAO;
import com.mobilestore.model.User;
import com.mobilestore.model.bean.UserBean;

/**
 * Test class để kiểm tra login và database connection
 */
public class LoginTest {
    
    public static void main(String[] args) {
        System.out.println("=== LOGIN TEST ===\n");
        
        // Test 1: Kiểm tra database connection
        testDatabaseConnection();
        
        // Test 2: Kiểm tra UserDAO
        testUserDAO();
        
        // Test 3: Kiểm tra UserBO
        testUserBO();
        
        // Test 4: Kiểm tra login với tài khoản mẫu
        testLogin();
        
        System.out.println("\n=== TEST HOÀN THÀNH ===");
    }
    
    /**
     * Test kết nối database
     */
    private static void testDatabaseConnection() {
        System.out.println("1. Kiểm tra kết nối database...");
        
        try {
            com.mobilestore.config.DatabaseConfig.getConnection();
            System.out.println("✅ Kết nối database thành công!");
        } catch (Exception e) {
            System.out.println("❌ Lỗi kết nối database: " + e.getMessage());
            System.out.println("   Hãy kiểm tra:");
            System.out.println("   - XAMPP MySQL đã start chưa?");
            System.out.println("   - Database mobilestore_db đã được import chưa?");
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
            java.util.List<User> users = userDAO.getAllUsers();
            System.out.println("✅ Lấy danh sách users thành công!");
            System.out.println("   - Số lượng users: " + users.size());
            
            // Test tìm user admin
            User adminUser = userDAO.getUserByUsername("admin");
            if (adminUser != null) {
                System.out.println("✅ Tìm user 'admin' thành công!");
                System.out.println("   - Username: " + adminUser.getUsername());
                System.out.println("   - Password: " + adminUser.getPassword());
                System.out.println("   - Role: " + adminUser.getRole());
            } else {
                System.out.println("❌ Không tìm thấy user 'admin'");
            }
            
            // Test authenticate
            User authenticatedUser = userDAO.authenticateUser("admin", "admin123");
            if (authenticatedUser != null) {
                System.out.println("✅ Xác thực user 'admin' thành công!");
            } else {
                System.out.println("❌ Xác thực user 'admin' thất bại!");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Lỗi UserDAO: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Test UserBO
     */
    private static void testUserBO() {
        System.out.println("3. Kiểm tra UserBO...");
        
        try {
            UserBO userBO = new UserBO();
            
            // Test authenticate
            UserBean userBean = userBO.authenticateUser("admin", "admin123");
            if (userBean != null) {
                System.out.println("✅ UserBO authenticate thành công!");
                System.out.println("   - Username: " + userBean.getUsername());
                System.out.println("   - Role: " + userBean.getRole());
            } else {
                System.out.println("❌ UserBO authenticate thất bại!");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Lỗi UserBO: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
    }
    
    /**
     * Test login với tài khoản mẫu
     */
    private static void testLogin() {
        System.out.println("4. Test login với tài khoản mẫu...");
        
        String[] testAccounts = {
            "admin:admin123",
            "customer1:customer123",
            "customer2:customer123",
            "customer3:customer123"
        };
        
        UserBO userBO = new UserBO();
        
        for (String account : testAccounts) {
            String[] parts = account.split(":");
            String username = parts[0];
            String password = parts[1];
            
            UserBean user = userBO.authenticateUser(username, password);
            if (user != null) {
                System.out.println("✅ Login thành công: " + username + " (Role: " + user.getRole() + ")");
            } else {
                System.out.println("❌ Login thất bại: " + username);
            }
        }
        System.out.println();
    }
} 