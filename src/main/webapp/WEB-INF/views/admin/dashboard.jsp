<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - MobileStore</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f8f9fa;
            color: #333;
        }
        
        .header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px 0;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        
        .container {
            max-width: 1400px;
            margin: 0 auto;
            padding: 0 20px;
        }
        
        .header-content {
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        
        .logo h1 {
            font-size: 24px;
            margin-bottom: 5px;
        }
        
        .nav-menu {
            display: flex;
            gap: 20px;
            list-style: none;
        }
        
        .nav-menu a {
            color: white;
            text-decoration: none;
            padding: 8px 16px;
            border-radius: 20px;
            transition: background 0.3s;
        }
        
        .nav-menu a:hover {
            background: rgba(255,255,255,0.2);
        }
        
        .main-content {
            padding: 40px 0;
        }
        
        .dashboard-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 25px;
            margin-bottom: 40px;
        }
        
        .stat-card {
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            text-align: center;
        }
        
        .stat-icon {
            font-size: 48px;
            margin-bottom: 15px;
        }
        
        .stat-number {
            font-size: 32px;
            font-weight: 700;
            color: #667eea;
            margin-bottom: 10px;
        }
        
        .stat-label {
            color: #666;
            font-size: 16px;
        }
        
        .admin-sections {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 30px;
        }
        
        .section-card {
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            overflow: hidden;
        }
        
        .section-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px;
            font-size: 18px;
            font-weight: 600;
        }
        
        .section-content {
            padding: 20px;
        }
        
        .quick-actions {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 15px;
        }
        
        .action-btn {
            display: flex;
            align-items: center;
            gap: 10px;
            padding: 15px;
            background: #f8f9fa;
            border: 2px solid #e1e5e9;
            border-radius: 8px;
            text-decoration: none;
            color: #333;
            transition: all 0.3s;
        }
        
        .action-btn:hover {
            background: #667eea;
            color: white;
            border-color: #667eea;
            transform: translateY(-2px);
        }
        
        .action-icon {
            font-size: 24px;
        }
        
        .recent-orders {
            max-height: 400px;
            overflow-y: auto;
        }
        
        .order-item {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 0;
            border-bottom: 1px solid #e1e5e9;
        }
        
        .order-item:last-child {
            border-bottom: none;
        }
        
        .order-info h4 {
            margin-bottom: 5px;
            color: #333;
        }
        
        .order-info p {
            color: #666;
            font-size: 14px;
        }
        
        .order-status {
            padding: 5px 12px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 500;
        }
        
        .status-pending {
            background: #fff3cd;
            color: #856404;
        }
        
        .status-confirmed {
            background: #d1ecf1;
            color: #0c5460;
        }
        
        .status-shipped {
            background: #d4edda;
            color: #155724;
        }
        
        .status-delivered {
            background: #c3e6cb;
            color: #155724;
        }
        
        .chart-container {
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            padding: 25px;
            margin-top: 30px;
        }
        
        .chart-title {
            font-size: 20px;
            font-weight: 600;
            margin-bottom: 20px;
            color: #333;
        }
        
        .chart-placeholder {
            height: 300px;
            background: #f8f9fa;
            border: 2px dashed #dee2e6;
            border-radius: 8px;
            display: flex;
            align-items: center;
            justify-content: center;
            color: #666;
        }
    </style>
</head>
<body>
    <header class="header">
        <div class="container">
            <div class="header-content">
                <div class="logo">
                    <h1>📱 MobileStore Admin</h1>
                    <p>Quản lý hệ thống</p>
                </div>
                <nav>
                    <ul class="nav-menu">
                        <li><a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/products">Sản phẩm</a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/orders">Đơn hàng</a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/users">Khách hàng</a></li>
                        <li><a href="${pageContext.request.contextPath}/user/logout">Đăng xuất</a></li>
                    </ul>
                </nav>
            </div>
        </div>
    </header>

    <main class="main-content">
        <div class="container">
            <!-- Thống kê tổng quan -->
            <div class="dashboard-grid">
                <div class="stat-card">
                    <div class="stat-icon">📱</div>
                    <div class="stat-number">${totalProducts}</div>
                    <div class="stat-label">Tổng sản phẩm</div>
                </div>
                
                <div class="stat-card">
                    <div class="stat-icon">🛒</div>
                    <div class="stat-number">${totalOrders}</div>
                    <div class="stat-label">Tổng đơn hàng</div>
                </div>
                
                <div class="stat-card">
                    <div class="stat-icon">👥</div>
                    <div class="stat-number">${totalCustomers}</div>
                    <div class="stat-label">Khách hàng</div>
                </div>
                
                <div class="stat-card">
                    <div class="stat-icon">💰</div>
                    <div class="stat-number">
                        <fmt:formatNumber value="${totalRevenue}" type="currency" currencySymbol="₫"/>
                    </div>
                    <div class="stat-label">Doanh thu</div>
                </div>
            </div>

            <!-- Các phần quản lý -->
            <div class="admin-sections">
                <!-- Quản lý sản phẩm -->
                <div class="section-card">
                    <div class="section-header">
                        🛍️ Quản lý sản phẩm
                    </div>
                    <div class="section-content">
                        <div class="quick-actions">
                            <a href="${pageContext.request.contextPath}/admin/products" class="action-btn">
                                <span class="action-icon">📋</span>
                                <span>Xem tất cả sản phẩm</span>
                            </a>
                            <a href="${pageContext.request.contextPath}/admin/products/add" class="action-btn">
                                <span class="action-icon">➕</span>
                                <span>Thêm sản phẩm mới</span>
                            </a>
                            <a href="${pageContext.request.contextPath}/admin/products/featured" class="action-btn">
                                <span class="action-icon">⭐</span>
                                <span>Sản phẩm nổi bật</span>
                            </a>
                            <a href="${pageContext.request.contextPath}/admin/products/low-stock" class="action-btn">
                                <span class="action-icon">⚠️</span>
                                <span>Sản phẩm sắp hết</span>
                            </a>
                        </div>
                    </div>
                </div>

                <!-- Quản lý đơn hàng -->
                <div class="section-card">
                    <div class="section-header">
                        📦 Quản lý đơn hàng
                    </div>
                    <div class="section-content">
                        <div class="quick-actions">
                            <a href="${pageContext.request.contextPath}/admin/orders" class="action-btn">
                                <span class="action-icon">📋</span>
                                <span>Xem tất cả đơn hàng</span>
                            </a>
                            <a href="${pageContext.request.contextPath}/admin/orders/pending" class="action-btn">
                                <span class="action-icon">⏳</span>
                                <span>Đơn hàng chờ xử lý</span>
                            </a>
                            <a href="${pageContext.request.contextPath}/admin/orders/today" class="action-btn">
                                <span class="action-icon">📅</span>
                                <span>Đơn hàng hôm nay</span>
                            </a>
                            <a href="${pageContext.request.contextPath}/admin/orders/reports" class="action-btn">
                                <span class="action-icon">📊</span>
                                <span>Báo cáo đơn hàng</span>
                            </a>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Đơn hàng gần đây -->
            <div class="section-card" style="margin-top: 30px;">
                <div class="section-header">
                    🕒 Đơn hàng gần đây
                </div>
                <div class="section-content">
                    <div class="recent-orders">
                        <c:if test="${not empty recentOrders}">
                            <c:forEach var="order" items="${recentOrders}">
                                <div class="order-item">
                                    <div class="order-info">
                                        <h4>Đơn hàng #${order.id}</h4>
                                        <p>${order.customerName} - ${order.customerPhone}</p>
                                        <p><fmt:formatDate value="${order.createdAt}" pattern="dd/MM/yyyy HH:mm"/></p>
                                    </div>
                                    <div class="order-actions">
                                        <span class="order-status status-${order.status.toLowerCase()}">
                                            ${order.status}
                                        </span>
                                        <a href="${pageContext.request.contextPath}/admin/orders/view?id=${order.id}" 
                                           style="margin-left: 10px; color: #667eea; text-decoration: none;">
                                            Xem chi tiết
                                        </a>
                                    </div>
                                </div>
                            </c:forEach>
                        </c:if>
                        <c:if test="${empty recentOrders}">
                            <p style="text-align: center; color: #666; padding: 20px;">
                                Chưa có đơn hàng nào
                            </p>
                        </c:if>
                    </div>
                </div>
            </div>

            <!-- Biểu đồ thống kê -->
            <div class="chart-container">
                <div class="chart-title">📈 Biểu đồ doanh thu</div>
                <div class="chart-placeholder">
                    <div style="text-align: center;">
                        <div style="font-size: 48px; margin-bottom: 10px;">📊</div>
                        <div>Biểu đồ doanh thu sẽ được hiển thị ở đây</div>
                        <div style="font-size: 14px; color: #999; margin-top: 10px;">
                            (Cần tích hợp thư viện chart như Chart.js)
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </main>
</body>
</html> 