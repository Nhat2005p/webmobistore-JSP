package com.mobilestore.dao;

import com.mobilestore.config.DatabaseConfig;
import com.mobilestore.model.Product;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object cho bảng products
 */
public class ProductDAO {
    
    /**
     * Lấy tất cả sản phẩm
     */
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Product product = mapResultSetToProduct(rs);
                products.add(product);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy danh sách sản phẩm: " + e.getMessage());
        }
        
        return products;
    }
    
    /**
     * Lấy sản phẩm theo ID
     */
    public Product getProductById(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToProduct(rs);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy sản phẩm theo ID: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Lấy sản phẩm nổi bật
     */
    public List<Product> getFeaturedProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE featured = 1 AND status = 'active' ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Product product = mapResultSetToProduct(rs);
                products.add(product);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy sản phẩm nổi bật: " + e.getMessage());
        }
        
        return products;
    }
    
    /**
     * Lấy sản phẩm theo danh mục
     */
    public List<Product> getProductsByCategory(int categoryId) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE category_id = ? AND status = 'active' ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, categoryId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Product product = mapResultSetToProduct(rs);
                products.add(product);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy sản phẩm theo danh mục: " + e.getMessage());
        }
        
        return products;
    }
    
    /**
     * Tìm kiếm sản phẩm theo tên
     */
    public List<Product> searchProducts(String keyword) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE (name LIKE ? OR description LIKE ? OR brand LIKE ?) AND status = 'active' ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + keyword + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Product product = mapResultSetToProduct(rs);
                products.add(product);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm kiếm sản phẩm: " + e.getMessage());
        }
        
        return products;
    }
    
    /**
     * Thêm sản phẩm mới
     */
    public boolean addProduct(Product product) {
        String sql = "INSERT INTO products (name, description, price, original_price, category_id, brand, model, color, storage, ram, screen_size, battery, camera, processor, image_main, stock_quantity, featured) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, product.getName());
            stmt.setString(2, product.getDescription());
            stmt.setBigDecimal(3, product.getPrice());
            stmt.setBigDecimal(4, product.getOriginalPrice());
            stmt.setInt(5, product.getCategoryId());
            stmt.setString(6, product.getBrand());
            stmt.setString(7, product.getModel());
            stmt.setString(8, product.getColor());
            stmt.setString(9, product.getStorage());
            stmt.setString(10, product.getRam());
            stmt.setString(11, product.getScreenSize());
            stmt.setString(12, product.getBattery());
            stmt.setString(13, product.getCamera());
            stmt.setString(14, product.getProcessor());
            stmt.setString(15, product.getImageMain());
            stmt.setInt(16, product.getStockQuantity());
            stmt.setBoolean(17, product.isFeatured());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi thêm sản phẩm: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Cập nhật sản phẩm
     */
    public boolean updateProduct(Product product) {
        String sql = "UPDATE products SET name = ?, description = ?, price = ?, original_price = ?, category_id = ?, brand = ?, model = ?, color = ?, storage = ?, ram = ?, screen_size = ?, battery = ?, camera = ?, processor = ?, image_main = ?, stock_quantity = ?, featured = ?, status = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, product.getName());
            stmt.setString(2, product.getDescription());
            stmt.setBigDecimal(3, product.getPrice());
            stmt.setBigDecimal(4, product.getOriginalPrice());
            stmt.setInt(5, product.getCategoryId());
            stmt.setString(6, product.getBrand());
            stmt.setString(7, product.getModel());
            stmt.setString(8, product.getColor());
            stmt.setString(9, product.getStorage());
            stmt.setString(10, product.getRam());
            stmt.setString(11, product.getScreenSize());
            stmt.setString(12, product.getBattery());
            stmt.setString(13, product.getCamera());
            stmt.setString(14, product.getProcessor());
            stmt.setString(15, product.getImageMain());
            stmt.setInt(16, product.getStockQuantity());
            stmt.setBoolean(17, product.isFeatured());
            stmt.setString(18, product.getStatus());
            stmt.setInt(19, product.getId());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật sản phẩm: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Xóa sản phẩm
     */
    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi xóa sản phẩm: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Cập nhật số lượng tồn kho
     */
    public boolean updateStockQuantity(int productId, int newQuantity) {
        String sql = "UPDATE products SET stock_quantity = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, newQuantity);
            stmt.setInt(2, productId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật số lượng tồn kho: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Lấy sản phẩm theo khoảng giá
     */
    public List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE price BETWEEN ? AND ? AND status = 'active' ORDER BY price ASC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBigDecimal(1, minPrice);
            stmt.setBigDecimal(2, maxPrice);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Product product = mapResultSetToProduct(rs);
                products.add(product);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy sản phẩm theo khoảng giá: " + e.getMessage());
        }
        
        return products;
    }
    
    /**
     * Map ResultSet thành Product object
     */
    private Product mapResultSetToProduct(ResultSet rs) throws SQLException {
        Product product = new Product();
        product.setId(rs.getInt("id"));
        product.setName(rs.getString("name"));
        product.setDescription(rs.getString("description"));
        product.setPrice(rs.getBigDecimal("price"));
        product.setOriginalPrice(rs.getBigDecimal("original_price"));
        product.setCategoryId(rs.getInt("category_id"));
        product.setBrand(rs.getString("brand"));
        product.setModel(rs.getString("model"));
        product.setColor(rs.getString("color"));
        product.setStorage(rs.getString("storage"));
        product.setRam(rs.getString("ram"));
        product.setScreenSize(rs.getString("screen_size"));
        product.setBattery(rs.getString("battery"));
        product.setCamera(rs.getString("camera"));
        product.setProcessor(rs.getString("processor"));
        product.setImageMain(rs.getString("image_main"));
        product.setImageGallery(rs.getString("image_gallery"));
        product.setStockQuantity(rs.getInt("stock_quantity"));
        product.setSoldQuantity(rs.getInt("sold_quantity"));
        product.setStatus(rs.getString("status"));
        product.setFeatured(rs.getBoolean("featured"));
        product.setCreatedAt(rs.getTimestamp("created_at"));
        product.setUpdatedAt(rs.getTimestamp("updated_at"));
        return product;
    }
} 