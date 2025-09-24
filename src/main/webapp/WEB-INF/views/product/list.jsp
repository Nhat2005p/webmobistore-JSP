<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sản phẩm - MobileStore</title>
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
        
        .filters {
            background: white;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 30px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        
        .filter-row {
            display: flex;
            gap: 20px;
            align-items: center;
            flex-wrap: wrap;
        }
        
        .filter-group {
            display: flex;
            align-items: center;
            gap: 10px;
        }
        
        .filter-group label {
            font-weight: 500;
            color: #555;
        }
        
        .filter-group input,
        .filter-group select {
            padding: 8px 12px;
            border: 2px solid #e1e5e9;
            border-radius: 6px;
            font-size: 14px;
        }
        
        .filter-group input:focus,
        .filter-group select:focus {
            outline: none;
            border-color: #667eea;
        }
        
        .btn-search {
            background: #667eea;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 6px;
            cursor: pointer;
            font-weight: 500;
            transition: background 0.3s;
        }
        
        .btn-search:hover {
            background: #5a6fd8;
        }
        
        .products-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
            gap: 25px;
            margin-top: 30px;
        }
        
        .product-card {
            background: white;
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            transition: transform 0.3s, box-shadow 0.3s;
        }
        
        .product-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 25px rgba(0,0,0,0.15);
        }
        
        .product-image {
            width: 100%;
            height: 200px;
            object-fit: cover;
        }
        
        .product-info {
            padding: 20px;
        }
        
        .product-name {
            font-size: 18px;
            font-weight: 600;
            margin-bottom: 10px;
            color: #333;
        }
        
        .product-brand {
            color: #666;
            font-size: 14px;
            margin-bottom: 10px;
        }
        
        .product-price {
            font-size: 20px;
            font-weight: 700;
            color: #667eea;
            margin-bottom: 15px;
        }
        
        .product-original-price {
            text-decoration: line-through;
            color: #999;
            font-size: 16px;
            margin-left: 10px;
        }
        
        .product-actions {
            display: flex;
            gap: 10px;
        }
        
        .btn-view {
            flex: 1;
            background: #667eea;
            color: white;
            border: none;
            padding: 10px;
            border-radius: 6px;
            text-decoration: none;
            text-align: center;
            font-weight: 500;
            transition: background 0.3s;
        }
        
        .btn-view:hover {
            background: #5a6fd8;
        }
        
        .btn-order {
            flex: 1;
            background: #51cf66;
            color: white;
            border: none;
            padding: 10px;
            border-radius: 6px;
            text-decoration: none;
            text-align: center;
            font-weight: 500;
            transition: background 0.3s;
        }
        
        .btn-order:hover {
            background: #40c057;
        }
        
        .no-products {
            text-align: center;
            padding: 60px 20px;
            color: #666;
        }
        
        .no-products h3 {
            font-size: 24px;
            margin-bottom: 10px;
        }
        
        .pagination {
            display: flex;
            justify-content: center;
            gap: 10px;
            margin-top: 40px;
        }
        
        .pagination a {
            padding: 10px 15px;
            background: white;
            border: 2px solid #e1e5e9;
            border-radius: 6px;
            text-decoration: none;
            color: #333;
            transition: all 0.3s;
        }
        
        .pagination a:hover,
        .pagination a.active {
            background: #667eea;
            color: white;
            border-color: #667eea;
        }
    </style>
</head>
<body>
    <header class="header">
        <div class="container">
            <div class="header-content">
                <div class="logo">
                    <h1>📱 MobileStore</h1>
                    <p>Khám phá điện thoại tốt nhất</p>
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
            <!-- Bộ lọc và tìm kiếm -->
            <div class="filters">
                <form action="${pageContext.request.contextPath}/product/list" method="get">
                    <div class="filter-row">
                        <div class="filter-group">
                            <label for="keyword">Tìm kiếm:</label>
                            <input type="text" id="keyword" name="keyword" 
                                   value="${param.keyword}" placeholder="Tên sản phẩm...">
                        </div>
                        
                        <div class="filter-group">
                            <label for="brand">Hãng:</label>
                            <select id="brand" name="brand">
                                <option value="">Tất cả hãng</option>
                                <option value="Apple" ${param.brand == 'Apple' ? 'selected' : ''}>Apple</option>
                                <option value="Samsung" ${param.brand == 'Samsung' ? 'selected' : ''}>Samsung</option>
                                <option value="Xiaomi" ${param.brand == 'Xiaomi' ? 'selected' : ''}>Xiaomi</option>
                                <option value="OPPO" ${param.brand == 'OPPO' ? 'selected' : ''}>OPPO</option>
                                <option value="Vivo" ${param.brand == 'Vivo' ? 'selected' : ''}>Vivo</option>
                            </select>
                        </div>
                        
                        <div class="filter-group">
                            <label for="sort">Sắp xếp:</label>
                            <select id="sort" name="sort">
                                <option value="name" ${param.sort == 'name' ? 'selected' : ''}>Tên A-Z</option>
                                <option value="price_asc" ${param.sort == 'price_asc' ? 'selected' : ''}>Giá tăng dần</option>
                                <option value="price_desc" ${param.sort == 'price_desc' ? 'selected' : ''}>Giá giảm dần</option>
                                <option value="newest" ${param.sort == 'newest' ? 'selected' : ''}>Mới nhất</option>
                            </select>
                        </div>
                        
                        <div class="filter-group">
                            <label for="minPrice">Giá từ:</label>
                            <input type="number" id="minPrice" name="minPrice" 
                                   value="${param.minPrice}" placeholder="0">
                        </div>
                        
                        <div class="filter-group">
                            <label for="maxPrice">đến:</label>
                            <input type="number" id="maxPrice" name="maxPrice" 
                                   value="${param.maxPrice}" placeholder="50,000,000">
                        </div>
                        
                        <button type="submit" class="btn-search">🔍 Tìm kiếm</button>
                    </div>
                </form>
            </div>

            <!-- Danh sách sản phẩm -->
            <c:if test="${not empty products}">
                <div class="products-grid">
                    <c:forEach var="product" items="${products}">
                        <div class="product-card">
                            <img src="${pageContext.request.contextPath}/images/products/${product.imageMain}" 
                                 alt="${product.name}" class="product-image"
                                 onerror="this.src='${pageContext.request.contextPath}/images/placeholder.jpg'">
                            
                            <div class="product-info">
                                <h3 class="product-name">${product.name}</h3>
                                <p class="product-brand">${product.brand} ${product.model}</p>
                                
                                <div class="product-price">
                                    <fmt:formatNumber value="${product.price}" type="currency" currencySymbol="₫"/>
                                    <c:if test="${not empty product.originalPrice && product.originalPrice > product.price}">
                                        <span class="product-original-price">
                                            <fmt:formatNumber value="${product.originalPrice}" type="currency" currencySymbol="₫"/>
                                        </span>
                                    </c:if>
                                </div>
                                
                                <div class="product-actions">
                                    <a href="${pageContext.request.contextPath}/product/view?id=${product.id}" 
                                       class="btn-view">Xem chi tiết</a>
                                    <a href="${pageContext.request.contextPath}/order/add?productId=${product.id}" 
                                       class="btn-order">Đặt hàng</a>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
                
                <!-- Phân trang -->
                <c:if test="${totalPages > 1}">
                    <div class="pagination">
                        <c:if test="${currentPage > 1}">
                            <a href="?page=${currentPage - 1}&keyword=${param.keyword}&brand=${param.brand}&sort=${param.sort}&minPrice=${param.minPrice}&maxPrice=${param.maxPrice}">← Trước</a>
                        </c:if>
                        
                        <c:forEach begin="1" end="${totalPages}" var="page">
                            <a href="?page=${page}&keyword=${param.keyword}&brand=${param.brand}&sort=${param.sort}&minPrice=${param.minPrice}&maxPrice=${param.maxPrice}" 
                               class="${page == currentPage ? 'active' : ''}">${page}</a>
                        </c:forEach>
                        
                        <c:if test="${currentPage < totalPages}">
                            <a href="?page=${currentPage + 1}&keyword=${param.keyword}&brand=${param.brand}&sort=${param.sort}&minPrice=${param.minPrice}&maxPrice=${param.maxPrice}">Sau →</a>
                        </c:if>
                    </div>
                </c:if>
            </c:if>
            
            <c:if test="${empty products}">
                <div class="no-products">
                    <h3>Không tìm thấy sản phẩm</h3>
                    <p>Hãy thử thay đổi bộ lọc hoặc từ khóa tìm kiếm</p>
                </div>
            </c:if>
        </div>
    </main>
</body>
</html> 