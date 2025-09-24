<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đặt hàng - MobileStore</title>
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
        
        .checkout-container {
            display: grid;
            grid-template-columns: 2fr 1fr;
            gap: 40px;
        }
        
        .checkout-form {
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }
        
        .form-section {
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
        
        .form-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
            margin-bottom: 20px;
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        .form-group label {
            display: block;
            margin-bottom: 8px;
            color: #333;
            font-weight: 500;
        }
        
        .form-group input,
        .form-group textarea,
        .form-group select {
            width: 100%;
            padding: 12px 15px;
            border: 2px solid #e1e5e9;
            border-radius: 8px;
            font-size: 16px;
            transition: border-color 0.3s ease;
        }
        
        .form-group input:focus,
        .form-group textarea:focus,
        .form-group select:focus {
            outline: none;
            border-color: #667eea;
        }
        
        .required {
            color: #ff6b6b;
        }
        
        .order-summary {
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            height: fit-content;
        }
        
        .product-item {
            display: flex;
            align-items: center;
            gap: 15px;
            padding: 15px 0;
            border-bottom: 1px solid #e1e5e9;
        }
        
        .product-image {
            width: 80px;
            height: 80px;
            object-fit: cover;
            border-radius: 8px;
        }
        
        .product-info h4 {
            margin-bottom: 5px;
            color: #333;
        }
        
        .product-info p {
            color: #666;
            font-size: 14px;
        }
        
        .product-price {
            font-weight: 600;
            color: #667eea;
        }
        
        .quantity-controls {
            display: flex;
            align-items: center;
            gap: 10px;
        }
        
        .quantity-btn {
            width: 30px;
            height: 30px;
            border: 1px solid #e1e5e9;
            background: white;
            border-radius: 4px;
            cursor: pointer;
            display: flex;
            align-items: center;
            justify-content: center;
            font-weight: 600;
        }
        
        .quantity-btn:hover {
            background: #f8f9fa;
        }
        
        .quantity-input {
            width: 50px;
            text-align: center;
            border: 1px solid #e1e5e9;
            border-radius: 4px;
            padding: 5px;
        }
        
        .summary-total {
            margin-top: 20px;
            padding-top: 20px;
            border-top: 2px solid #e1e5e9;
        }
        
        .total-row {
            display: flex;
            justify-content: space-between;
            margin-bottom: 10px;
        }
        
        .total-row.final {
            font-size: 20px;
            font-weight: 700;
            color: #667eea;
            border-top: 1px solid #e1e5e9;
            padding-top: 10px;
        }
        
        .btn-place-order {
            width: 100%;
            padding: 15px;
            background: linear-gradient(135deg, #51cf66 0%, #40c057 100%);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 18px;
            font-weight: 600;
            cursor: pointer;
            transition: transform 0.2s ease;
            margin-top: 20px;
        }
        
        .btn-place-order:hover {
            transform: translateY(-2px);
        }
        
        .btn-place-order:disabled {
            background: #ccc;
            cursor: not-allowed;
            transform: none;
        }
        
        .error-message {
            background: #ff6b6b;
            color: white;
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 20px;
            text-align: center;
        }
        
        .success-message {
            background: #51cf66;
            color: white;
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 20px;
            text-align: center;
        }
        
        @media (max-width: 768px) {
            .checkout-container {
                grid-template-columns: 1fr;
            }
            
            .form-row {
                grid-template-columns: 1fr;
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
                    <p>Hoàn tất đặt hàng</p>
                </div>
                <nav>
                    <ul class="nav-menu">
                        <li><a href="${pageContext.request.contextPath}/">Trang chủ</a></li>
                        <li><a href="${pageContext.request.contextPath}/product/list">Sản phẩm</a></li>
                        <li><a href="${pageContext.request.contextPath}/user/profile">Tài khoản</a></li>
                    </ul>
                </nav>
            </div>
        </div>
    </header>

    <main class="main-content">
        <div class="container">
            <!-- Hiển thị thông báo lỗi -->
            <c:if test="${not empty error}">
                <div class="error-message">
                    ${error}
                </div>
            </c:if>
            
            <!-- Hiển thị thông báo thành công -->
            <c:if test="${not empty message}">
                <div class="success-message">
                    ${message}
                </div>
            </c:if>

            <div class="checkout-container">
                <!-- Form thông tin đặt hàng -->
                <div class="checkout-form">
                    <form action="${pageContext.request.contextPath}/order/place" method="post" id="checkoutForm">
                        <!-- Thông tin khách hàng -->
                        <div class="form-section">
                            <h3 class="section-title">👤 Thông tin khách hàng</h3>
                            <div class="form-row">
                                <div class="form-group">
                                    <label for="customerName">Họ và tên <span class="required">*</span></label>
                                    <input type="text" id="customerName" name="customerName" required 
                                           value="${sessionScope.user.fullName}" placeholder="Nhập họ và tên">
                                </div>
                                <div class="form-group">
                                    <label for="customerPhone">Số điện thoại <span class="required">*</span></label>
                                    <input type="tel" id="customerPhone" name="customerPhone" required 
                                           value="${sessionScope.user.phone}" placeholder="Nhập số điện thoại">
                                </div>
                            </div>
                            <div class="form-group">
                                <label for="customerEmail">Email <span class="required">*</span></label>
                                <input type="email" id="customerEmail" name="customerEmail" required 
                                       value="${sessionScope.user.email}" placeholder="Nhập email">
                            </div>
                        </div>

                        <!-- Địa chỉ giao hàng -->
                        <div class="form-section">
                            <h3 class="section-title">📍 Địa chỉ giao hàng</h3>
                            <div class="form-group">
                                <label for="shippingAddress">Địa chỉ chi tiết <span class="required">*</span></label>
                                <textarea id="shippingAddress" name="shippingAddress" rows="3" required 
                                          placeholder="Nhập địa chỉ giao hàng chi tiết">${sessionScope.user.address}</textarea>
                            </div>
                            <div class="form-row">
                                <div class="form-group">
                                    <label for="city">Tỉnh/Thành phố <span class="required">*</span></label>
                                    <select id="city" name="city" required>
                                        <option value="">Chọn tỉnh/thành phố</option>
                                        <option value="Hà Nội">Hà Nội</option>
                                        <option value="TP. Hồ Chí Minh">TP. Hồ Chí Minh</option>
                                        <option value="Đà Nẵng">Đà Nẵng</option>
                                        <option value="Hải Phòng">Hải Phòng</option>
                                        <option value="Cần Thơ">Cần Thơ</option>
                                    </select>
                                </div>
                                <div class="form-group">
                                    <label for="district">Quận/Huyện <span class="required">*</span></label>
                                    <input type="text" id="district" name="district" required 
                                           placeholder="Nhập quận/huyện">
                                </div>
                            </div>
                        </div>

                        <!-- Phương thức thanh toán -->
                        <div class="form-section">
                            <h3 class="section-title">💳 Phương thức thanh toán</h3>
                            <div class="form-group">
                                <label for="paymentMethod">Chọn phương thức thanh toán <span class="required">*</span></label>
                                <select id="paymentMethod" name="paymentMethod" required>
                                    <option value="">Chọn phương thức thanh toán</option>
                                    <option value="cod">Thanh toán khi nhận hàng (COD)</option>
                                    <option value="bank">Chuyển khoản ngân hàng</option>
                                    <option value="momo">Ví MoMo</option>
                                    <option value="zalopay">Ví ZaloPay</option>
                                </select>
                            </div>
                        </div>

                        <!-- Ghi chú -->
                        <div class="form-section">
                            <h3 class="section-title">📝 Ghi chú</h3>
                            <div class="form-group">
                                <label for="notes">Ghi chú đơn hàng</label>
                                <textarea id="notes" name="notes" rows="3" 
                                          placeholder="Ghi chú về đơn hàng (không bắt buộc)"></textarea>
                            </div>
                        </div>
                    </form>
                </div>

                <!-- Tóm tắt đơn hàng -->
                <div class="order-summary">
                    <h3 class="section-title">🛒 Tóm tắt đơn hàng</h3>
                    
                    <c:if test="${not empty product}">
                        <div class="product-item">
                            <img src="${pageContext.request.contextPath}/images/products/${product.imageMain}" 
                                 alt="${product.name}" class="product-image"
                                 onerror="this.src='${pageContext.request.contextPath}/images/placeholder.jpg'">
                            <div class="product-info">
                                <h4>${product.name}</h4>
                                <p>${product.brand} ${product.model}</p>
                                <div class="product-price">
                                    <fmt:formatNumber value="${product.price}" type="currency" currencySymbol="₫"/>
                                </div>
                            </div>
                            <div class="quantity-controls">
                                <button type="button" class="quantity-btn" onclick="changeQuantity(-1)">-</button>
                                <input type="number" id="quantity" name="quantity" value="1" min="1" 
                                       class="quantity-input" onchange="updateTotal()">
                                <button type="button" class="quantity-btn" onclick="changeQuantity(1)">+</button>
                            </div>
                        </div>
                    </c:if>

                    <div class="summary-total">
                        <div class="total-row">
                            <span>Tạm tính:</span>
                            <span id="subtotal">
                                <fmt:formatNumber value="${product.price}" type="currency" currencySymbol="₫"/>
                            </span>
                        </div>
                        <div class="total-row">
                            <span>Phí vận chuyển:</span>
                            <span id="shipping">30,000 ₫</span>
                        </div>
                        <div class="total-row final">
                            <span>Tổng cộng:</span>
                            <span id="total">
                                <fmt:formatNumber value="${product.price + 30000}" type="currency" currencySymbol="₫"/>
                            </span>
                        </div>
                    </div>

                    <button type="submit" form="checkoutForm" class="btn-place-order">
                        ✅ Đặt hàng ngay
                    </button>
                </div>
            </div>
        </div>
    </main>

    <script>
        function changeQuantity(delta) {
            const quantityInput = document.getElementById('quantity');
            let currentQuantity = parseInt(quantityInput.value);
            let newQuantity = currentQuantity + delta;
            
            if (newQuantity < 1) newQuantity = 1;
            
            quantityInput.value = newQuantity;
            updateTotal();
        }
        
        function updateTotal() {
            const quantity = parseInt(document.getElementById('quantity').value);
            const productPrice = ${product.price};
            const shippingCost = 30000;
            
            const subtotal = productPrice * quantity;
            const total = subtotal + shippingCost;
            
            document.getElementById('subtotal').textContent = formatCurrency(subtotal);
            document.getElementById('total').textContent = formatCurrency(total);
        }
        
        function formatCurrency(amount) {
            return new Intl.NumberFormat('vi-VN', {
                style: 'currency',
                currency: 'VND'
            }).format(amount);
        }
        
        // Cập nhật tổng tiền khi trang load
        document.addEventListener('DOMContentLoaded', function() {
            updateTotal();
        });
    </script>
</body>
</html> 