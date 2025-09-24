package com.mobilestore.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller xử lý các request liên quan đến admin
 */
public class AdminController extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Kiểm tra quyền admin
        HttpSession session = request.getSession();
        Object user = session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }
        
        String pathInfo = request.getPathInfo();
        if (pathInfo == null) {
            pathInfo = "/";
        }
        
        switch (pathInfo) {
            case "/":
            case "/dashboard":
                showDashboard(request, response);
                break;
            case "/products":
                showProducts(request, response);
                break;
            case "/orders":
                showOrders(request, response);
                break;
            case "/users":
                showUsers(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Kiểm tra quyền admin
        HttpSession session = request.getSession();
        Object user = session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }
        
        String pathInfo = request.getPathInfo();
        if (pathInfo == null) {
            pathInfo = "/";
        }
        
        switch (pathInfo) {
            case "/products/add":
                addProduct(request, response);
                break;
            case "/products/edit":
                editProduct(request, response);
                break;
            case "/products/delete":
                deleteProduct(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }
    
    /**
     * Hiển thị dashboard admin
     */
    private void showDashboard(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // TODO: Lấy thống kê từ database
        // AdminBO adminBO = new AdminBO();
        // Map<String, Object> stats = adminBO.getDashboardStats();
        // request.setAttribute("stats", stats);
        
        // Tạm thời tạo dữ liệu mẫu
        request.setAttribute("totalProducts", 150);
        request.setAttribute("totalOrders", 45);
        request.setAttribute("totalCustomers", 89);
        request.setAttribute("totalRevenue", 1250000000);
        
        // Tạo danh sách đơn hàng gần đây
        List<Object> recentOrders = createSampleRecentOrders();
        request.setAttribute("recentOrders", recentOrders);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp")
               .forward(request, response);
    }
    
    /**
     * Hiển thị trang quản lý sản phẩm
     */
    private void showProducts(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // TODO: Lấy danh sách sản phẩm từ database
        // ProductBO productBO = new ProductBO();
        // List<ProductBean> products = productBO.getAllProducts();
        // request.setAttribute("products", products);
        
        response.sendRedirect(request.getContextPath() + "/admin/products/list");
    }
    
    /**
     * Hiển thị trang quản lý đơn hàng
     */
    private void showOrders(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // TODO: Lấy danh sách đơn hàng từ database
        response.sendRedirect(request.getContextPath() + "/admin/orders/list");
    }
    
    /**
     * Hiển thị trang quản lý khách hàng
     */
    private void showUsers(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // TODO: Lấy danh sách khách hàng từ database
        response.sendRedirect(request.getContextPath() + "/admin/users/list");
    }
    
    /**
     * Thêm sản phẩm mới
     */
    private void addProduct(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // TODO: Xử lý thêm sản phẩm
        response.sendRedirect(request.getContextPath() + "/admin/products?message=add_success");
    }
    
    /**
     * Sửa sản phẩm
     */
    private void editProduct(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // TODO: Xử lý sửa sản phẩm
        response.sendRedirect(request.getContextPath() + "/admin/products?message=edit_success");
    }
    
    /**
     * Xóa sản phẩm
     */
    private void deleteProduct(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // TODO: Xử lý xóa sản phẩm
        response.sendRedirect(request.getContextPath() + "/admin/products?message=delete_success");
    }
    
    /**
     * Tạo dữ liệu đơn hàng gần đây mẫu
     */
    private List<Object> createSampleRecentOrders() {
        List<Object> orders = new ArrayList<>();
        
        // Đơn hàng 1
        orders.add(new Object() {
            public int getId() { return 1001; }
            public String getCustomerName() { return "Nguyễn Văn A"; }
            public String getCustomerPhone() { return "0123456789"; }
            public String getStatus() { return "pending"; }
            public java.util.Date getCreatedAt() { return new java.util.Date(); }
        });
        
        // Đơn hàng 2
        orders.add(new Object() {
            public int getId() { return 1002; }
            public String getCustomerName() { return "Trần Thị B"; }
            public String getCustomerPhone() { return "0987654321"; }
            public String getStatus() { return "confirmed"; }
            public java.util.Date getCreatedAt() { return new java.util.Date(); }
        });
        
        // Đơn hàng 3
        orders.add(new Object() {
            public int getId() { return 1003; }
            public String getCustomerName() { return "Lê Văn C"; }
            public String getCustomerPhone() { return "0555666777"; }
            public String getStatus() { return "shipped"; }
            public java.util.Date getCreatedAt() { return new java.util.Date(); }
        });
        
        return orders;
    }
} 