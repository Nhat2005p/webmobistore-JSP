package com.mobilestore.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Controller đơn giản để test
 */
public class SimpleTestController extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Test Controller</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>✅ Controller hoạt động!</h1>");
        out.println("<p>Nếu bạn thấy trang này, có nghĩa là servlet mapping hoạt động.</p>");
        out.println("<p><a href='" + request.getContextPath() + "/'>Về trang chủ</a></p>");
        out.println("</body>");
        out.println("</html>");
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
} 