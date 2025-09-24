package com.mobilestore.business;

import com.mobilestore.dao.ProductDAO;
import com.mobilestore.model.Product;
import com.mobilestore.model.bean.ProductBean;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Business Object cho Product - Tầng Business Logic (BO)
 * Cầu nối giữa Controller và DAO
 */
public class ProductBO {
    
    private ProductDAO productDAO;
    
    public ProductBO() {
        this.productDAO = new ProductDAO();
    }
    
    /**
     * Lấy tất cả sản phẩm
     */
    public List<ProductBean> getAllProducts() {
        List<Product> products = productDAO.getAllProducts();
        return convertToBeanList(products);
    }
    
    /**
     * Lấy sản phẩm theo ID
     */
    public ProductBean getProductById(int id) {
        Product product = productDAO.getProductById(id);
        return convertToBean(product);
    }
    
    /**
     * Lấy sản phẩm nổi bật
     */
    public List<ProductBean> getFeaturedProducts() {
        List<Product> products = productDAO.getFeaturedProducts();
        return convertToBeanList(products);
    }
    
    /**
     * Lấy sản phẩm theo danh mục
     */
    public List<ProductBean> getProductsByCategory(int categoryId) {
        List<Product> products = productDAO.getProductsByCategory(categoryId);
        return convertToBeanList(products);
    }
    
    /**
     * Tìm kiếm sản phẩm
     */
    public List<ProductBean> searchProducts(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        List<Product> products = productDAO.searchProducts(keyword);
        return convertToBeanList(products);
    }
    
    /**
     * Thêm sản phẩm mới
     */
    public boolean addProduct(ProductBean productBean) {
        // Validation
        if (!validateProduct(productBean)) {
            return false;
        }
        
        Product product = convertToEntity(productBean);
        return productDAO.addProduct(product);
    }
    
    /**
     * Cập nhật sản phẩm
     */
    public boolean updateProduct(ProductBean productBean) {
        // Validation
        if (!validateProduct(productBean)) {
            return false;
        }
        
        Product product = convertToEntity(productBean);
        return productDAO.updateProduct(product);
    }
    
    /**
     * Xóa sản phẩm
     */
    public boolean deleteProduct(int id) {
        return productDAO.deleteProduct(id);
    }
    
    /**
     * Cập nhật số lượng tồn kho
     */
    public boolean updateStockQuantity(int productId, int newQuantity) {
        if (newQuantity < 0) {
            return false;
        }
        
        return productDAO.updateStockQuantity(productId, newQuantity);
    }
    
    /**
     * Lấy sản phẩm theo khoảng giá
     */
    public List<ProductBean> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        if (minPrice == null || maxPrice == null || minPrice.compareTo(maxPrice) > 0) {
            return new ArrayList<>();
        }
        
        List<Product> products = productDAO.getProductsByPriceRange(minPrice, maxPrice);
        return convertToBeanList(products);
    }
    
    /**
     * Lấy sản phẩm có giá dưới mức nhất định
     */
    public List<ProductBean> getProductsUnderPrice(BigDecimal maxPrice) {
        return getProductsByPriceRange(BigDecimal.ZERO, maxPrice);
    }
    
    /**
     * Lấy sản phẩm có giá trên mức nhất định
     */
    public List<ProductBean> getProductsOverPrice(BigDecimal minPrice) {
        List<Product> products = productDAO.getProductsByPriceRange(minPrice, new BigDecimal("999999999"));
        return convertToBeanList(products);
    }
    
    /**
     * Kiểm tra sản phẩm còn hàng không
     */
    public boolean isProductInStock(int productId) {
        ProductBean product = getProductById(productId);
        return product != null && product.getStockQuantity() > 0;
    }
    
    /**
     * Giảm số lượng tồn kho khi đặt hàng
     */
    public boolean reduceStockQuantity(int productId, int quantity) {
        ProductBean product = getProductById(productId);
        if (product == null || product.getStockQuantity() < quantity) {
            return false;
        }
        
        int newQuantity = product.getStockQuantity() - quantity;
        return updateStockQuantity(productId, newQuantity);
    }
    
    /**
     * Tăng số lượng đã bán
     */
    public boolean increaseSoldQuantity(int productId, int quantity) {
        ProductBean product = getProductById(productId);
        if (product == null) {
            return false;
        }
        
        int newSoldQuantity = product.getSoldQuantity() + quantity;
        Product updatedProduct = convertToEntity(product);
        updatedProduct.setSoldQuantity(newSoldQuantity);
        
        return productDAO.updateProduct(updatedProduct);
    }
    
    /**
     * Lấy sản phẩm bán chạy (top selling)
     */
    public List<ProductBean> getTopSellingProducts(int limit) {
        List<Product> products = productDAO.getAllProducts();
        
        // Sắp xếp theo số lượng đã bán giảm dần
        products.sort((p1, p2) -> Integer.compare(p2.getSoldQuantity(), p1.getSoldQuantity()));
        
        // Giới hạn số lượng
        if (limit > 0 && products.size() > limit) {
            products = products.subList(0, limit);
        }
        
        return convertToBeanList(products);
    }
    
    /**
     * Lấy sản phẩm mới nhất
     */
    public List<ProductBean> getLatestProducts(int limit) {
        List<Product> products = productDAO.getAllProducts();
        
        // Giới hạn số lượng
        if (limit > 0 && products.size() > limit) {
            products = products.subList(0, limit);
        }
        
        return convertToBeanList(products);
    }
    
    /**
     * Validation cho Product
     */
    private boolean validateProduct(ProductBean productBean) {
        if (productBean == null) {
            return false;
        }
        
        // Kiểm tra tên sản phẩm
        if (productBean.getName() == null || productBean.getName().trim().isEmpty()) {
            return false;
        }
        
        // Kiểm tra giá
        if (productBean.getPrice() == null || productBean.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        
        // Kiểm tra danh mục
        if (productBean.getCategoryId() <= 0) {
            return false;
        }
        
        // Kiểm tra thương hiệu
        if (productBean.getBrand() == null || productBean.getBrand().trim().isEmpty()) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Convert Product entity sang ProductBean
     */
    private ProductBean convertToBean(Product product) {
        if (product == null) {
            return null;
        }
        
        ProductBean productBean = new ProductBean();
        productBean.setId(product.getId());
        productBean.setName(product.getName());
        productBean.setDescription(product.getDescription());
        productBean.setPrice(product.getPrice());
        productBean.setOriginalPrice(product.getOriginalPrice());
        productBean.setCategoryId(product.getCategoryId());
        productBean.setBrand(product.getBrand());
        productBean.setModel(product.getModel());
        productBean.setColor(product.getColor());
        productBean.setStorage(product.getStorage());
        productBean.setRam(product.getRam());
        productBean.setScreenSize(product.getScreenSize());
        productBean.setBattery(product.getBattery());
        productBean.setCamera(product.getCamera());
        productBean.setProcessor(product.getProcessor());
        productBean.setImageMain(product.getImageMain());
        productBean.setImageGallery(product.getImageGallery());
        productBean.setStockQuantity(product.getStockQuantity());
        productBean.setSoldQuantity(product.getSoldQuantity());
        productBean.setStatus(product.getStatus());
        productBean.setFeatured(product.isFeatured());
        productBean.setCreatedAt(product.getCreatedAt());
        productBean.setUpdatedAt(product.getUpdatedAt());
        
        return productBean;
    }
    
    /**
     * Convert ProductBean sang Product entity
     */
    private Product convertToEntity(ProductBean productBean) {
        if (productBean == null) {
            return null;
        }
        
        Product product = new Product();
        product.setId(productBean.getId());
        product.setName(productBean.getName());
        product.setDescription(productBean.getDescription());
        product.setPrice(productBean.getPrice());
        product.setOriginalPrice(productBean.getOriginalPrice());
        product.setCategoryId(productBean.getCategoryId());
        product.setBrand(productBean.getBrand());
        product.setModel(productBean.getModel());
        product.setColor(productBean.getColor());
        product.setStorage(productBean.getStorage());
        product.setRam(productBean.getRam());
        product.setScreenSize(productBean.getScreenSize());
        product.setBattery(productBean.getBattery());
        product.setCamera(productBean.getCamera());
        product.setProcessor(productBean.getProcessor());
        product.setImageMain(productBean.getImageMain());
        product.setImageGallery(productBean.getImageGallery());
        product.setStockQuantity(productBean.getStockQuantity());
        product.setSoldQuantity(productBean.getSoldQuantity());
        product.setStatus(productBean.getStatus());
        product.setFeatured(productBean.isFeatured());
        product.setCreatedAt(productBean.getCreatedAt());
        product.setUpdatedAt(productBean.getUpdatedAt());
        
        return product;
    }
    
    /**
     * Convert List<Product> sang List<ProductBean>
     */
    private List<ProductBean> convertToBeanList(List<Product> products) {
        List<ProductBean> productBeans = new ArrayList<>();
        
        if (products != null) {
            for (Product product : products) {
                ProductBean productBean = convertToBean(product);
                if (productBean != null) {
                    productBeans.add(productBean);
                }
            }
        }
        
        return productBeans;
    }
} 