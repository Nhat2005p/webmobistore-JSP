<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${product.name} - MobileStore</title>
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
        
        .product-detail {
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            overflow: hidden;
        }
        
        .product-header {
            padding: 30px;
            border-bottom: 1px solid #e1e5e9;
        }
        
        .product-title {
            font-size: 28px;
            font-weight: 700;
            margin-bottom: 10px;
            color: #333;
        }
        
        .product-subtitle {
            color: #666;
            font-size: 16px;
            margin-bottom: 20px;
        }
        
        .product-content {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 40px;
            padding: 30px;
        }
        
        .product-images {
            text-align: center;
        }
        
        .main-image {
            width: 100%;
            max-width: 400px;
            height: 400px;
            object-fit: cover;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }
        
        .product-info {
            padding: 20px 0;
        }
        
        .product-price {
            font-size: 32px;
            font-weight: 700;
            color: #667eea;
            margin-bottom: 20px;
        }
        
        .product-original-price {
            text-decoration: line-through;
            color: #999;
            font-size: 20px;
            margin-left: 10px;
        }
        
        .product-description {
            margin-bottom: 30px;
            line-height: 1.6;
            color: #555;
        }
        
        .product-specs {
            margin-bottom: 30px;
        }
        
        .spec-item {
            display: flex;
            justify-content: space-between;
            padding: 10px 0;
            border-bottom: 1px solid #f0f0f0;
        }
        
        .spec-label {
            font-weight: 600;
            color: #333;
        }
        
        .spec-value {
            color: #666;
        }
        
        .product-actions {
            display: flex;
            gap: 15px;
            margin-top: 30px;
        }
        
        .btn-primary {
            flex: 1;
            padding: 15px 30px;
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
            padding: 15px 30px;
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
        
        .quantity-controls {
            display: flex;
            align-items: center;
            gap: 15px;
            margin-bottom: 20px;
        }
        
        .quantity-btn {
            width: 40px;
            height: 40px;
            border: 2px solid #e1e5e9;
            background: white;
            border-radius: 8px;
            cursor: pointer;
            display: flex;
            align-items: center;
            justify-content: center;
            font-weight: 600;
            font-size: 18px;
        }
        
        .quantity-btn:hover {
            background: #f8f9fa;
        }
        
        .quantity-input {
            width: 80px;
            text-align: center;
            border: 2px solid #e1e5e9;
            border-radius: 8px;
            padding: 10px;
            font-size: 16px;
            font-weight: 600;
        }
        
        .stock-info {
            margin-bottom: 20px;
            padding: 15px;
            background: #f8f9fa;
            border-radius: 8px;
            border-left: 4px solid #51cf66;
        }
        
        .stock-info.alert {
            border-left-color: #ff6b6b;
            background: #fff5f5;
        }
        
        @media (max-width: 768px) {
            .product-content {
                grid-template-columns: 1fr;
                gap: 20px;
            }
            
            .product-actions {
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
                    <p>Chi tiết sản phẩm</p>
                </div>
                <nav>
                    <ul class="nav-menu">
                        <li><a href="${pageContext.request.contextPath}/">Trang chủ</a></li>
                        <li><a href="${pageContext.request.contextPath}/product/list">Sản phẩm</a></li>
                        <c:if test="${empty sessionScope.user}">
                            <li><a href="${pageContext.request.contextPath}/user/login">Đăng nhập</a></li>
                        </c:if>
                        <c:if test="${not empty sessionScope.user}">
                            <li><a href="${pageContext.request.contextPath}/user/profile">Tài khoản</a></li>
                            <li><a href="${pageContext.request.contextPath}/user/logout">Đăng xuất</a></li>
                        </c:if>
                    </ul>
                </nav>
            </div>
        </div>
    </header>

    <main class="main-content">
        <div class="container">
            <c:if test="${not empty product}">
                <div class="product-detail">
                    <div class="product-header">
                        <h1 class="product-title">${product.name}</h1>
                        <p class="product-subtitle">${product.brand} ${product.model}</p>
                    </div>
                    
                    <div class="product-content">
                        <div class="product-images">
                            <img src="${pageContext.request.contextPath}/images/products/${product.imageMain}" 
                                 alt="${product.name}" class="main-image"
                                 onerror="this.src='${pageContext.request.contextPath}/images/placeholder.jpg'">
                        </div>
                        
                        <div class="product-info">
                            <div class="product-price">
                                <fmt:formatNumber value="${product.price}" type="currency" currencySymbol="₫"/>
                                <c:if test="${not empty product.originalPrice && product.originalPrice > product.price}">
                                    <span class="product-original-price">
                                        <fmt:formatNumber value="${product.originalPrice}" type="currency" currencySymbol="₫"/>
                                    </span>
                                </c:if>
                            </div>
                            
                            <div class="product-description">
                                <p>${product.description}</p>
                            </div>
                            
                            <div class="product-specs">
                                <c:if test="${not empty product.screenSize}">
                                    <div class="spec-item">
                                        <span class="spec-label">Màn hình:</span>
                                        <span class="spec-value">${product.screenSize}</span>
                                    </div>
                                </c:if>
                                
                                <c:if test="${not empty product.processor}">
                                    <div class="spec-item">
                                        <span class="spec-label">Chip:</span>
                                        <span class="spec-value">${product.processor}</span>
                                    </div>
                                </c:if>
                                
                                <c:if test="${not empty product.ram}">
                                    <div class="spec-item">
                                        <span class="spec-label">RAM:</span>
                                        <span class="spec-value">${product.ram}</span>
                                    </div>
                                </c:if>
                                
                                <c:if test="${not empty product.storage}">
                                    <div class="spec-item">
                                        <span class="spec-label">Bộ nhớ:</span>
                                        <span class="spec-value">${product.storage}</span>
                                    </div>
                                </c:if>
                                
                                <c:if test="${not empty product.camera}">
                                    <div class="spec-item">
                                        <span class="spec-label">Camera:</span>
                                        <span class="spec-value">${product.camera}</span>
                                    </div>
                                </c:if>
                                
                                <c:if test="${not empty product.battery}">
                                    <div class="spec-item">
                                        <span class="spec-label">Pin:</span>
                                        <span class="spec-value">${product.battery}</span>
                                    </div>
                                </c:if>
                                
                                <c:if test="${not empty product.color}">
                                    <div class="spec-item">
                                        <span class="spec-label">Màu sắc:</span>
                                        <span class="spec-value">${product.color}</span>
                                    </div>
                                </c:if>
                            </div>
                            
                            <div class="stock-info ${product.stockQuantity <= 5 ? 'alert' : ''}">
                                <c:if test="${product.stockQuantity > 0}">
                                    <strong>✅ Còn hàng:</strong> ${product.stockQuantity} sản phẩm
                                </c:if>
                                <c:if test="${product.stockQuantity <= 0}">
                                    <strong>❌ Hết hàng</strong>
                                </c:if>
                            </div>
                            
                            <div class="quantity-controls">
                                <label for="quantity">Số lượng:</label>
                                <button type="button" class="quantity-btn" onclick="changeQuantity(-1)">-</button>
                                <input type="number" id="quantity" value="1" min="1" max="${product.stockQuantity}" 
                                       class="quantity-input" onchange="updateTotal()">
                                <button type="button" class="quantity-btn" onclick="changeQuantity(1)">+</button>
                            </div>
                            
                            <div class="product-actions">
                                <a href="${pageContext.request.contextPath}/order/checkout?productId=${product.id}" 
                                   class="btn-primary">🛒 Đặt hàng ngay</a>
                                <a href="${pageContext.request.contextPath}/product/list" 
                                   class="btn-secondary">← Quay lại</a>
                            </div>
                        </div>
                    </div>
                </div>
            </c:if>
            
            <c:if test="${empty product}">
                <div style="text-align: center; padding: 60px 20px;">
                    <h2>Không tìm thấy sản phẩm</h2>
                    <p>Sản phẩm bạn đang tìm kiếm không tồn tại hoặc đã bị xóa.</p>
                    <a href="${pageContext.request.contextPath}/product/list" 
                       style="display: inline-block; margin-top: 20px; padding: 12px 24px; 
                              background: #667eea; color: white; text-decoration: none; border-radius: 8px;">
                        Xem tất cả sản phẩm
                    </a>
                </div>
            </c:if>
        </div>
    </main>

    <script>
        function changeQuantity(delta) {
            const quantityInput = document.getElementById('quantity');
            let currentQuantity = parseInt(quantityInput.value);
            let newQuantity = currentQuantity + delta;
            
            if (newQuantity < 1) newQuantity = 1;
            if (newQuantity > ${product.stockQuantity}) newQuantity = ${product.stockQuantity};
            
            quantityInput.value = newQuantity;
        }
        
        function updateTotal() {
            const quantity = parseInt(document.getElementById('quantity').value);
            const maxStock = ${product.stockQuantity};
            
            if (quantity > maxStock) {
                document.getElementById('quantity').value = maxStock;
            }
        }
    </script>
</body>
</html> 