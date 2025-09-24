package com.mobilestore.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Controller xử lý các request liên quan đến đơn hàng
 */
public class OrderController extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        if (pathInfo == null) {
            pathInfo = "/";
        }
        
        switch (pathInfo) {
            case "/checkout":
                showCheckoutPage(request, response);
                break;
            case "/add":
                addToOrder(request, response);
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
            case "/place":
                placeOrder(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }
    
    /**
     * Hiển thị trang checkout
     */
    private void showCheckoutPage(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String productId = request.getParameter("productId");
        
        // TODO: Lấy thông tin sản phẩm từ database
        // ProductBO productBO = new ProductBO();
        // ProductBean product = productBO.getProductById(Integer.parseInt(productId));
        // request.setAttribute("product", product);
        
        // Tạm thời tạo dữ liệu mẫu
        request.setAttribute("product", createSampleProduct());
        
        request.getRequestDispatcher("/WEB-INF/views/order/checkout.jsp")
               .forward(request, response);
    }
    
    /**
     * Thêm sản phẩm vào đơn hàng
     */
    private void addToOrder(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String productId = request.getParameter("productId");
        
        // TODO: Thêm sản phẩm vào giỏ hàng
        // Redirect về trang checkout
        response.sendRedirect(request.getContextPath() + "/order/checkout?productId=" + productId);
    }
    
    /**
     * Đặt hàng
     */
    private void placeOrder(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Lấy thông tin từ form
        String customerName = request.getParameter("customerName");
        String customerPhone = request.getParameter("customerPhone");
        String customerEmail = request.getParameter("customerEmail");
        String shippingAddress = request.getParameter("shippingAddress");
        String city = request.getParameter("city");
        String district = request.getParameter("district");
        String paymentMethod = request.getParameter("paymentMethod");
        String notes = request.getParameter("notes");
        
        // TODO: Lưu đơn hàng vào database
        // OrderBO orderBO = new OrderBO();
        // boolean success = orderBO.placeOrder(customerName, customerPhone, customerEmail, 
        //                                    shippingAddress, city, district, paymentMethod, notes);
        
        // Tạm thời giả lập thành công
        boolean success = true;
        
        if (success) {
            request.setAttribute("message", "Đặt hàng thành công! Chúng tôi sẽ liên hệ với bạn sớm nhất.");
            response.sendRedirect(request.getContextPath() + "/?message=order_success");
        } else {
            request.setAttribute("error", "Có lỗi xảy ra khi đặt hàng. Vui lòng thử lại.");
            request.getRequestDispatcher("/WEB-INF/views/order/checkout.jsp")
                   .forward(request, response);
        }
    }
    
    /**
     * Tạo dữ liệu sản phẩm mẫu
     */
    private Object createSampleProduct() {
        // Tạo một object giả để test
        return new Object() {
            public int getId() { return 1; }
            public String getName() { return "iPhone 15 Pro Max"; }
            public String getBrand() { return "Apple"; }
            public String getModel() { return "iPhone 15 Pro Max"; }
            public double getPrice() { return 35000000; }
            public String getImageMain() { return "iphone15.jpg"; }
        };
    }
} 