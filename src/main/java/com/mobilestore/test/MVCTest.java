package com.mobilestore.test;

import com.mobilestore.business.UserBO;
import com.mobilestore.business.ProductBO;
import com.mobilestore.model.bean.UserBean;
import com.mobilestore.model.bean.ProductBean;

import java.math.BigDecimal;
import java.util.List;

/**
 * Test class để kiểm tra MVC architecture
 */
public class MVCTest {
    
    public static void main(String[] args) {
        System.out.println("=== KIỂM TRA MVC ARCHITECTURE ===");
        
        // Test UserBO
        testUserBO();
        
        // Test ProductBO
        testProductBO();
        
        System.out.println("=== HOÀN THÀNH KIỂM TRA MVC ===");
    }
    
    /**
     * Test UserBO
     */
    private static void testUserBO() {
        System.out.println("\n1. Test UserBO...");
        
        try {
            UserBO userBO = new UserBO();
            
            // Test lấy tất cả users
            List<UserBean> users = userBO.getAllUsers();
            System.out.println("✅ UserBO.getAllUsers(): " + users.size() + " users");
            
            // Test lấy user theo username
            UserBean admin = userBO.getUserByUsername("admin");
            if (admin != null) {
                System.out.println("✅ UserBO.getUserByUsername(): " + admin.getFullName());
            }
            
            // Test xác thực user
            UserBean authenticatedUser = userBO.authenticateUser("admin", "password");
            if (authenticatedUser != null) {
                System.out.println("✅ UserBO.authenticateUser(): " + authenticatedUser.getUsername());
            }
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi UserBO: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Test ProductBO
     */
    private static void testProductBO() {
        System.out.println("\n2. Test ProductBO...");
        
        try {
            ProductBO productBO = new ProductBO();
            
            // Test lấy tất cả sản phẩm
            List<ProductBean> products = productBO.getAllProducts();
            System.out.println("✅ ProductBO.getAllProducts(): " + products.size() + " products");
            
            // Test lấy sản phẩm nổi bật
            List<ProductBean> featuredProducts = productBO.getFeaturedProducts();
            System.out.println("✅ ProductBO.getFeaturedProducts(): " + featuredProducts.size() + " featured products");
            
            // Test tìm kiếm sản phẩm
            List<ProductBean> searchResults = productBO.searchProducts("Samsung");
            System.out.println("✅ ProductBO.searchProducts(): " + searchResults.size() + " search results");
            
            // Test lấy sản phẩm theo khoảng giá
            List<ProductBean> priceRangeProducts = productBO.getProductsByPriceRange(
                new BigDecimal("20000000"), 
                new BigDecimal("30000000")
            );
            System.out.println("✅ ProductBO.getProductsByPriceRange(): " + priceRangeProducts.size() + " products");
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi ProductBO: " + e.getMessage());
            e.printStackTrace();
        }
    }
} 