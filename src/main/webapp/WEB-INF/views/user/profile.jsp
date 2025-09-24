<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tài khoản - MobileStore</title>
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
            max-width: 1200px;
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
        
        .profile-container {
            max-width: 800px;
            margin: 0 auto;
        }
        
        .profile-card {
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            overflow: hidden;
        }
        
        .profile-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 30px;
            text-align: center;
        }
        
        .profile-avatar {
            width: 100px;
            height: 100px;
            border-radius: 50%;
            background: rgba(255,255,255,0.2);
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 48px;
            margin: 0 auto 20px;
        }
        
        .profile-name {
            font-size: 24px;
            font-weight: 600;
            margin-bottom: 10px;
        }
        
        .profile-role {
            font-size: 16px;
            opacity: 0.9;
        }
        
        .profile-content {
            padding: 30px;
        }
        
        .info-section {
            margin-bottom: 30px;
        }
        
        .section-title {
            font-size: 20px;
            font-weight: 600;
            margin-bottom: 20px;
            color: #333;
            border-bottom: 2px solid #e1e5e9;
            padding-bottom: 10px;
        }
        
        .info-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }
        
        .info-item {
            margin-bottom: 20px;
        }
        
        .info-label {
            font-weight: 600;
            color: #555;
            margin-bottom: 8px;
            display: block;
        }
        
        .info-value {
            color: #333;
            font-size: 16px;
        }
        
        .profile-actions {
            display: flex;
            gap: 15px;
            margin-top: 30px;
        }
        
        .btn-primary {
            flex: 1;
            padding: 12px 24px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            text-decoration: none;
            text-align: center;
            transition: transform 0.2s ease;
        }
        
        .btn-primary:hover {
            transform: translateY(-2px);
        }
        
        .btn-secondary {
            flex: 1;
            padding: 12px 24px;
            background: white;
            color: #667eea;
            border: 2px solid #667eea;
            border-radius: 8px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            text-decoration: none;
            text-align: center;
            transition: all 0.2s ease;
        }
        
        .btn-secondary:hover {
            background: #667eea;
            color: white;
        }
        
        .success-message {
            background: #51cf66;
            color: white;
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 20px;
            text-align: center;
        }
        
        .error-message {
            background: #ff6b6b;
            color: white;
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 20px;
            text-align: center;
        }
        
        @media (max-width: 768px) {
            .info-grid {
                grid-template-columns: 1fr;
            }
            
            .profile-actions {
                flex-direction: column;
            }
        }
    </style>
</head>
<body>
    <header class="header">
        <div class="container">
            <div class="header-content">
                <div class="logo">
                    <h1>📱 MobileStore</h1>
                    <p>Thông tin tài khoản</p>
                </div>
                <nav>
                    <ul class="nav-menu">
                        <li><a href="${pageContext.request.contextPath}/">Trang chủ</a></li>
                        <li><a href="${pageContext.request.contextPath}/product/list">Sản phẩm</a></li>
                        <li><a href="${pageContext.request.contextPath}/user/profile">Tài khoản</a></li>
                        <li><a href="${pageContext.request.contextPath}/user/logout">Đăng xuất</a></li>
                    </ul>
                </nav>
            </div>
        </div>
    </header>

    <main class="main-content">
        <div class="container">
            <div class="profile-container">
                <!-- Hiển thị thông báo thành công -->
                <c:if test="${not empty message}">
                    <div class="success-message">
                        ${message}
                    </div>
                </c:if>
                
                <!-- Hiển thị thông báo lỗi -->
                <c:if test="${not empty error}">
                    <div class="error-message">
                        ${error}
                    </div>
                </c:if>
                
                <div class="profile-card">
                    <div class="profile-header">
                        <div class="profile-avatar">
                            👤
                        </div>
                        <div class="profile-name">${sessionScope.user.fullName}</div>
                        <div class="profile-role">
                            <c:if test="${sessionScope.user.role == 'admin'}">
                                👨‍💼 Quản trị viên
                            </c:if>
                            <c:if test="${sessionScope.user.role == 'customer'}">
                                👤 Khách hàng
                            </c:if>
                        </div>
                    </div>
                    
                    <div class="profile-content">
                        <div class="info-section">
                            <h3 class="section-title">📋 Thông tin cá nhân</h3>
                            <div class="info-grid">
                                <div class="info-item">
                                    <span class="info-label">Tên đăng nhập:</span>
                                    <div class="info-value">${sessionScope.user.username}</div>
                                </div>
                                
                                <div class="info-item">
                                    <span class="info-label">Email:</span>
                                    <div class="info-value">${sessionScope.user.email}</div>
                                </div>
                                
                                <div class="info-item">
                                    <span class="info-label">Họ và tên:</span>
                                    <div class="info-value">${sessionScope.user.fullName}</div>
                                </div>
                                
                                <div class="info-item">
                                    <span class="info-label">Số điện thoại:</span>
                                    <div class="info-value">
                                        <c:if test="${not empty sessionScope.user.phone}">
                                            ${sessionScope.user.phone}
                                        </c:if>
                                        <c:if test="${empty sessionScope.user.phone}">
                                            Chưa cập nhật
                                        </c:if>
                                    </div>
                                </div>
                                
                                <div class="info-item">
                                    <span class="info-label">Địa chỉ:</span>
                                    <div class="info-value">
                                        <c:if test="${not empty sessionScope.user.address}">
                                            ${sessionScope.user.address}
                                        </c:if>
                                        <c:if test="${empty sessionScope.user.address}">
                                            Chưa cập nhật
                                        </c:if>
                                    </div>
                                </div>
                                
                                <div class="info-item">
                                    <span class="info-label">Ngày tạo:</span>
                                    <div class="info-value">
                                        <c:if test="${not empty sessionScope.user.createdAt}">
                                            ${sessionScope.user.createdAt}
                                        </c:if>
                                        <c:if test="${empty sessionScope.user.createdAt}">
                                            Chưa có thông tin
                                        </c:if>
                                    </div>
                                </div>
                            </div>
                        </div>
                        
                        <div class="profile-actions">
                            <a href="${pageContext.request.contextPath}/user/edit" class="btn-primary">
                                ✏️ Chỉnh sửa thông tin
                            </a>
                            <a href="${pageContext.request.contextPath}/user/change-password" class="btn-secondary">
                                🔒 Đổi mật khẩu
                            </a>
                        </div>
                        
                        <c:if test="${sessionScope.user.role == 'admin'}">
                            <div style="margin-top: 30px; padding-top: 20px; border-top: 1px solid #e1e5e9;">
                                <h3 class="section-title">👨‍💼 Quản trị</h3>
                                <div style="display: flex; gap: 15px; flex-wrap: wrap;">
                                    <a href="${pageContext.request.contextPath}/admin/dashboard" 
                                       style="padding: 10px 20px; background: #667eea; color: white; 
                                              text-decoration: none; border-radius: 6px;">
                                        📊 Dashboard
                                    </a>
                                    <a href="${pageContext.request.contextPath}/admin/products" 
                                       style="padding: 10px 20px; background: #51cf66; color: white; 
                                              text-decoration: none; border-radius: 6px;">
                                        📱 Quản lý sản phẩm
                                    </a>
                                    <a href="${pageContext.request.contextPath}/admin/orders" 
                                       style="padding: 10px 20px; background: #ffd43b; color: #333; 
                                              text-decoration: none; border-radius: 6px;">
                                        📦 Quản lý đơn hàng
                                    </a>
                                </div>
                            </div>
                        </c:if>
                    </div>
                </div>
            </div>
        </div>
    </main>
</body>
</html> 