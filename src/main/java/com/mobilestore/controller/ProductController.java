package com.mobilestore.controller;

import com.mobilestore.business.ProductBO;
import com.mobilestore.model.bean.ProductBean;
import com.mobilestore.model.bean.UserBean;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * Controller cho Product - Tầng Controller (C)
 * Xử lý các request liên quan đến Product
 */
public class ProductController extends HttpServlet {
    
    private ProductBO productBO;
    
    @Override
    public void init() throws ServletException {
        productBO = new ProductBO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null) {
            pathInfo = "/";
        }
        
        switch (pathInfo) {
            case "/":
            case "/list":
                listProducts(request, response);
                break;
            case "/view":
                viewProduct(request, response);
                break;
            case "/search":
                searchProducts(request, response);
                break;
            case "/category":
                getProductsByCategory(request, response);
                break;
            case "/featured":
                getFeaturedProducts(request, response);
                break;
            case "/price-range":
                getProductsByPriceRange(request, response);
                break;
            case "/top-selling":
                getTopSellingProducts(request, response);
                break;
            case "/latest":
                getLatestProducts(request, response);
                break;
            case "/add":
                showAddProductForm(request, response);
                break;
            case "/edit":
                showEditProductForm(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null) {
            pathInfo = "/";
        }
        
        switch (pathInfo) {
            case "/add":
                addProduct(request, response);
                break;
            case "/edit":
                updateProduct(request, response);
                break;
            case "/delete":
                deleteProduct(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }
    
    /**
     * Hiển thị danh sách sản phẩm
     */
    private void listProducts(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<ProductBean> products = productBO.getAllProducts();
        request.setAttribute("products", products);
        request.getRequestDispatcher("/WEB-INF/views/product/list.jsp").forward(request, response);
    }
    
    /**
     * Xem chi tiết sản phẩm
     */
    private void viewProduct(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String productIdStr = request.getParameter("id");
        if (productIdStr == null || productIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        
        try {
            int productId = Integer.parseInt(productIdStr);
            ProductBean product = productBO.getProductById(productId);
            
            if (product == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            
            request.setAttribute("product", product);
            request.getRequestDispatcher("/WEB-INF/views/product/view.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    /**
     * Tìm kiếm sản phẩm
     */
    private void searchProducts(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String keyword = request.getParameter("keyword");
        if (keyword == null || keyword.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/product/list");
            return;
        }
        
        List<ProductBean> products = productBO.searchProducts(keyword);
        request.setAttribute("products", products);
        request.setAttribute("keyword", keyword);
        request.getRequestDispatcher("/WEB-INF/views/product/search.jsp").forward(request, response);
    }
    
    /**
     * Lấy sản phẩm theo danh mục
     */
    private void getProductsByCategory(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String categoryIdStr = request.getParameter("id");
        if (categoryIdStr == null || categoryIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        
        try {
            int categoryId = Integer.parseInt(categoryIdStr);
            List<ProductBean> products = productBO.getProductsByCategory(categoryId);
            
            request.setAttribute("products", products);
            request.setAttribute("categoryId", categoryId);
            request.getRequestDispatcher("/WEB-INF/views/product/category.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    /**
     * Lấy sản phẩm nổi bật
     */
    private void getFeaturedProducts(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<ProductBean> products = productBO.getFeaturedProducts();
        request.setAttribute("products", products);
        request.getRequestDispatcher("/WEB-INF/views/product/featured.jsp").forward(request, response);
    }
    
    /**
     * Lấy sản phẩm theo khoảng giá
     */
    private void getProductsByPriceRange(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String minPriceStr = request.getParameter("minPrice");
        String maxPriceStr = request.getParameter("maxPrice");
        
        if (minPriceStr == null || maxPriceStr == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        
        try {
            BigDecimal minPrice = new BigDecimal(minPriceStr);
            BigDecimal maxPrice = new BigDecimal(maxPriceStr);
            
            List<ProductBean> products = productBO.getProductsByPriceRange(minPrice, maxPrice);
            
            request.setAttribute("products", products);
            request.setAttribute("minPrice", minPrice);
            request.setAttribute("maxPrice", maxPrice);
            request.getRequestDispatcher("/WEB-INF/views/product/price-range.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    /**
     * Lấy sản phẩm bán chạy
     */
    private void getTopSellingProducts(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String limitStr = request.getParameter("limit");
        int limit = 10; // Mặc định 10 sản phẩm
        
        if (limitStr != null && !limitStr.trim().isEmpty()) {
            try {
                limit = Integer.parseInt(limitStr);
            } catch (NumberFormatException e) {
                // Sử dụng giá trị mặc định
            }
        }
        
        List<ProductBean> products = productBO.getTopSellingProducts(limit);
        request.setAttribute("products", products);
        request.getRequestDispatcher("/WEB-INF/views/product/top-selling.jsp").forward(request, response);
    }
    
    /**
     * Lấy sản phẩm mới nhất
     */
    private void getLatestProducts(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String limitStr = request.getParameter("limit");
        int limit = 10; // Mặc định 10 sản phẩm
        
        if (limitStr != null && !limitStr.trim().isEmpty()) {
            try {
                limit = Integer.parseInt(limitStr);
            } catch (NumberFormatException e) {
                // Sử dụng giá trị mặc định
            }
        }
        
        List<ProductBean> products = productBO.getLatestProducts(limit);
        request.setAttribute("products", products);
        request.getRequestDispatcher("/WEB-INF/views/product/latest.jsp").forward(request, response);
    }
    
    /**
     * Hiển thị form thêm sản phẩm (chỉ admin)
     */
    private void showAddProductForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Kiểm tra quyền admin
        HttpSession session = request.getSession();
        UserBean currentUser = (UserBean) session.getAttribute("user");
        
        if (currentUser == null || !"admin".equals(currentUser.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        
        request.getRequestDispatcher("/WEB-INF/views/product/add.jsp").forward(request, response);
    }
    
    /**
     * Thêm sản phẩm mới (chỉ admin)
     */
    private void addProduct(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Kiểm tra quyền admin
        HttpSession session = request.getSession();
        UserBean currentUser = (UserBean) session.getAttribute("user");
        
        if (currentUser == null || !"admin".equals(currentUser.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        
        // Lấy thông tin từ form
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String priceStr = request.getParameter("price");
        String originalPriceStr = request.getParameter("originalPrice");
        String categoryIdStr = request.getParameter("categoryId");
        String brand = request.getParameter("brand");
        String model = request.getParameter("model");
        String color = request.getParameter("color");
        String storage = request.getParameter("storage");
        String ram = request.getParameter("ram");
        String screenSize = request.getParameter("screenSize");
        String battery = request.getParameter("battery");
        String camera = request.getParameter("camera");
        String processor = request.getParameter("processor");
        String imageMain = request.getParameter("imageMain");
        String stockQuantityStr = request.getParameter("stockQuantity");
        String featuredStr = request.getParameter("featured");
        
        // Validation
        if (name == null || priceStr == null || categoryIdStr == null || brand == null ||
            name.trim().isEmpty() || priceStr.trim().isEmpty() || 
            categoryIdStr.trim().isEmpty() || brand.trim().isEmpty()) {
            
            request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin bắt buộc!");
            request.getRequestDispatcher("/WEB-INF/views/product/add.jsp").forward(request, response);
            return;
        }
        
        try {
            // Tạo ProductBean
            ProductBean product = new ProductBean();
            product.setName(name);
            product.setDescription(description);
            product.setPrice(new BigDecimal(priceStr));
            
            if (originalPriceStr != null && !originalPriceStr.trim().isEmpty()) {
                product.setOriginalPrice(new BigDecimal(originalPriceStr));
            }
            
            product.setCategoryId(Integer.parseInt(categoryIdStr));
            product.setBrand(brand);
            product.setModel(model);
            product.setColor(color);
            product.setStorage(storage);
            product.setRam(ram);
            product.setScreenSize(screenSize);
            product.setBattery(battery);
            product.setCamera(camera);
            product.setProcessor(processor);
            product.setImageMain(imageMain);
            
            if (stockQuantityStr != null && !stockQuantityStr.trim().isEmpty()) {
                product.setStockQuantity(Integer.parseInt(stockQuantityStr));
            }
            
            if (featuredStr != null && "on".equals(featuredStr)) {
                product.setFeatured(true);
            }
            
            boolean success = productBO.addProduct(product);
            
            if (success) {
                response.sendRedirect(request.getContextPath() + "/product/list");
            } else {
                request.setAttribute("error", "Có lỗi xảy ra khi thêm sản phẩm!");
                request.getRequestDispatcher("/WEB-INF/views/product/add.jsp").forward(request, response);
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Dữ liệu không hợp lệ!");
            request.getRequestDispatcher("/WEB-INF/views/product/add.jsp").forward(request, response);
        }
    }
    
    /**
     * Hiển thị form chỉnh sửa sản phẩm (chỉ admin)
     */
    private void showEditProductForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Kiểm tra quyền admin
        HttpSession session = request.getSession();
        UserBean currentUser = (UserBean) session.getAttribute("user");
        
        if (currentUser == null || !"admin".equals(currentUser.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        
        String productIdStr = request.getParameter("id");
        if (productIdStr == null || productIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        
        try {
            int productId = Integer.parseInt(productIdStr);
            ProductBean product = productBO.getProductById(productId);
            
            if (product == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            
            request.setAttribute("product", product);
            request.getRequestDispatcher("/WEB-INF/views/product/edit.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    /**
     * Cập nhật sản phẩm (chỉ admin)
     */
    private void updateProduct(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Kiểm tra quyền admin
        HttpSession session = request.getSession();
        UserBean currentUser = (UserBean) session.getAttribute("user");
        
        if (currentUser == null || !"admin".equals(currentUser.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        
        String productIdStr = request.getParameter("id");
        if (productIdStr == null || productIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        
        try {
            int productId = Integer.parseInt(productIdStr);
            ProductBean product = productBO.getProductById(productId);
            
            if (product == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            
            // Cập nhật thông tin từ form
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            String originalPriceStr = request.getParameter("originalPrice");
            String categoryIdStr = request.getParameter("categoryId");
            String brand = request.getParameter("brand");
            String model = request.getParameter("model");
            String color = request.getParameter("color");
            String storage = request.getParameter("storage");
            String ram = request.getParameter("ram");
            String screenSize = request.getParameter("screenSize");
            String battery = request.getParameter("battery");
            String camera = request.getParameter("camera");
            String processor = request.getParameter("processor");
            String imageMain = request.getParameter("imageMain");
            String stockQuantityStr = request.getParameter("stockQuantity");
            String featuredStr = request.getParameter("featured");
            
            // Cập nhật thông tin
            if (name != null) product.setName(name);
            if (description != null) product.setDescription(description);
            if (priceStr != null && !priceStr.trim().isEmpty()) {
                product.setPrice(new BigDecimal(priceStr));
            }
            if (originalPriceStr != null && !originalPriceStr.trim().isEmpty()) {
                product.setOriginalPrice(new BigDecimal(originalPriceStr));
            }
            if (categoryIdStr != null && !categoryIdStr.trim().isEmpty()) {
                product.setCategoryId(Integer.parseInt(categoryIdStr));
            }
            if (brand != null) product.setBrand(brand);
            if (model != null) product.setModel(model);
            if (color != null) product.setColor(color);
            if (storage != null) product.setStorage(storage);
            if (ram != null) product.setRam(ram);
            if (screenSize != null) product.setScreenSize(screenSize);
            if (battery != null) product.setBattery(battery);
            if (camera != null) product.setCamera(camera);
            if (processor != null) product.setProcessor(processor);
            if (imageMain != null) product.setImageMain(imageMain);
            if (stockQuantityStr != null && !stockQuantityStr.trim().isEmpty()) {
                product.setStockQuantity(Integer.parseInt(stockQuantityStr));
            }
            if (featuredStr != null && "on".equals(featuredStr)) {
                product.setFeatured(true);
            } else {
                product.setFeatured(false);
            }
            
            boolean success = productBO.updateProduct(product);
            
            if (success) {
                response.sendRedirect(request.getContextPath() + "/product/view?id=" + productId);
            } else {
                request.setAttribute("error", "Có lỗi xảy ra khi cập nhật sản phẩm!");
                request.setAttribute("product", product);
                request.getRequestDispatcher("/WEB-INF/views/product/edit.jsp").forward(request, response);
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Dữ liệu không hợp lệ!");
            request.getRequestDispatcher("/WEB-INF/views/product/edit.jsp").forward(request, response);
        }
    }
    
    /**
     * Xóa sản phẩm (chỉ admin)
     */
    private void deleteProduct(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Kiểm tra quyền admin
        HttpSession session = request.getSession();
        UserBean currentUser = (UserBean) session.getAttribute("user");
        
        if (currentUser == null || !"admin".equals(currentUser.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        
        String productIdStr = request.getParameter("id");
        if (productIdStr == null || productIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        
        try {
            int productId = Integer.parseInt(productIdStr);
            boolean success = productBO.deleteProduct(productId);
            
            if (success) {
                response.sendRedirect(request.getContextPath() + "/product/list");
            } else {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
} 