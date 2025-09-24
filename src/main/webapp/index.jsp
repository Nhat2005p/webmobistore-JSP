<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MobileStore - Cửa hàng điện thoại di động</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            line-height: 1.6;
            color: #333;
        }
        
        .header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 1rem 0;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        
        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 0 20px;
        }
        
        .nav {
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        
        .logo {
            font-size: 1.8rem;
            font-weight: bold;
        }
        
        .nav-links {
            display: flex;
            list-style: none;
        }
        
        .nav-links li {
            margin-left: 2rem;
        }
        
        .nav-links a {
            color: white;
            text-decoration: none;
            transition: color 0.3s;
        }
        
        .nav-links a:hover {
            color: #ffd700;
        }
        
        .auth-buttons {
            display: flex;
            gap: 1rem;
            align-items: center;
        }
        
        .auth-btn {
            padding: 8px 20px;
            border-radius: 20px;
            text-decoration: none;
            font-weight: 500;
            transition: all 0.3s;
        }
        
        .login-btn {
            background: transparent;
            color: white;
            border: 2px solid white;
        }
        
        .login-btn:hover {
            background: white;
            color: #667eea;
        }
        
        .register-btn {
            background: #ff6b6b;
            color: white;
            border: 2px solid #ff6b6b;
        }
        
        .register-btn:hover {
            background: #ff5252;
            border-color: #ff5252;
        }
        
        .hero {
            background: linear-gradient(rgba(0,0,0,0.5), rgba(0,0,0,0.5)), url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1200 400"><rect width="1200" height="400" fill="%23f8f9fa"/><text x="600" y="200" text-anchor="middle" font-size="48" fill="%23666">Mobile Store</text></svg>');
            background-size: cover;
            background-position: center;
            height: 400px;
            display: flex;
            align-items: center;
            text-align: center;
            color: white;
        }
        
        .hero-content h1 {
            font-size: 3rem;
            margin-bottom: 1rem;
        }
        
        .hero-content p {
            font-size: 1.2rem;
            margin-bottom: 2rem;
        }
        
        .btn {
            display: inline-block;
            padding: 12px 30px;
            background: #ff6b6b;
            color: white;
            text-decoration: none;
            border-radius: 25px;
            transition: background 0.3s;
        }
        
        .btn:hover {
            background: #ff5252;
        }
        
        .section {
            padding: 4rem 0;
        }
        
        .section-title {
            text-align: center;
            font-size: 2.5rem;
            margin-bottom: 3rem;
            color: #333;
        }
        
        .products {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 2rem;
            margin-top: 2rem;
        }
        
        .product-card {
            background: white;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            overflow: hidden;
            transition: transform 0.3s;
        }
        
        .product-card:hover {
            transform: translateY(-5px);
        }
        
        .product-image {
            width: 100%;
            height: 200px;
            overflow: hidden;
            border-radius: 10px 10px 0 0;
        }
        
        .product-image img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            transition: transform 0.3s;
        }
        
        .product-card:hover .product-image img {
            transform: scale(1.05);
        }
        
        .product-info {
            padding: 1.5rem;
        }
        
        .product-title {
            font-size: 1.2rem;
            margin-bottom: 0.5rem;
            color: #333;
        }
        
        .product-price {
            font-size: 1.5rem;
            color: #ff6b6b;
            font-weight: bold;
            margin-bottom: 1rem;
        }
        
        .features {
            background: #f8f9fa;
        }
        
        .features-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 2rem;
        }
        
        .feature {
            text-align: center;
            padding: 2rem;
        }
        
        .feature-icon {
            font-size: 3rem;
            color: #667eea;
            margin-bottom: 1rem;
        }
        
        .footer {
            background: #333;
            color: white;
            text-align: center;
            padding: 2rem 0;
        }
        
        @media (max-width: 768px) {
            .nav {
                flex-direction: column;
                gap: 1rem;
            }
            
            .nav-links {
                flex-direction: column;
                gap: 1rem;
            }
            
            .nav-links li {
                margin-left: 0;
            }
            
            .auth-buttons {
                flex-direction: column;
                gap: 0.5rem;
            }
            
            .hero-content h1 {
                font-size: 2rem;
            }
            
            .products {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
    <!-- Header -->
    <header class="header">
        <div class="container">
            <nav class="nav">
                <div class="logo">📱 MobileStore</div>
                <ul class="nav-links">
                    <li><a href="#home">Trang chủ</a></li>
                    <li><a href="#products">Sản phẩm</a></li>
                    <li><a href="#about">Giới thiệu</a></li>
                    <li><a href="#contact">Liên hệ</a></li>
                </ul>
                <div class="auth-buttons">
                    <a href="${pageContext.request.contextPath}/user/login" class="auth-btn login-btn">Đăng nhập</a>
                    <a href="${pageContext.request.contextPath}/user/register" class="auth-btn register-btn">Đăng ký</a>
                </div>
            </nav>
        </div>
    </header>

    <!-- Hero Section -->
    <section class="hero" id="home">
        <div class="container">
            <div class="hero-content">
                <h1>Chào mừng đến với MobileStore</h1>
                <p>Khám phá những chiếc điện thoại di động chất lượng cao với giá cả hợp lý</p>
                <a href="#products" class="btn">Xem sản phẩm</a>
            </div>
        </div>
    </section>

    <!-- Products Section -->
    <section class="section" id="products">
        <div class="container">
            <h2 class="section-title">Sản phẩm nổi bật</h2>
            <div class="products">
                <div class="product-card">
                    <div class="product-image">
                        <img src="images/mobile/iphone-15-plus_1__1.webp" alt="iPhone 15 Plus" style="width: 100%; height: 100%; object-fit: cover;">
                    </div>
                    <div class="product-info">
                        <h3 class="product-title">iPhone 15 Plus</h3>
                        <p class="product-price">22.990.000₫</p>
                        <p>iPhone mới nhất với chip A17 Pro, camera 48MP</p>
                    </div>
                </div>
                
                <div class="product-card">
                    <div class="product-image">
                        <img src="images/mobile/ss-s24-ultra-xam-222.webp" alt="Samsung Galaxy S24 Ultra" style="width: 100%; height: 100%; object-fit: cover;">
                    </div>
                    <div class="product-info">
                        <h3 class="product-title">Samsung Galaxy S24 Ultra</h3>
                        <p class="product-price">28.990.000₫</p>
                        <p>Flagship Android với AI tích hợp, S Pen</p>
                    </div>
                </div>
                
                <div class="product-card">
                    <div class="product-image">
                        <img src="images/mobile/xiaomi_14t_pro_1_.webp" alt="Xiaomi 14T Pro" style="width: 100%; height: 100%; object-fit: cover;">
                    </div>
                    <div class="product-info">
                        <h3 class="product-title">Xiaomi 14T Pro</h3>
                        <p class="product-price">18.990.000₫</p>
                        <p>Camera Leica, hiệu năng mạnh mẽ</p>
                    </div>
                </div>
                
                <div class="product-card">
                    <div class="product-image">
                        <img src="images/mobile/samsung-galaxy-z-flip-7-xanh.webp" alt="Samsung Galaxy Z Flip 7" style="width: 100%; height: 100%; object-fit: cover;">
                    </div>
                    <div class="product-info">
                        <h3 class="product-title">Samsung Galaxy Z Flip 7</h3>
                        <p class="product-price">24.990.000₫</p>
                        <p>Điện thoại gập cao cấp, thiết kế độc đáo</p>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- Features Section -->
    <section class="section features">
        <div class="container">
            <h2 class="section-title">Tại sao chọn chúng tôi?</h2>
            <div class="features-grid">
                <div class="feature">
                    <div class="feature-icon">🚚</div>
                    <h3>Giao hàng miễn phí</h3>
                    <p>Giao hàng miễn phí toàn quốc cho đơn hàng từ 500k</p>
                </div>
                
                <div class="feature">
                    <div class="feature-icon">🛡️</div>
                    <h3>Bảo hành chính hãng</h3>
                    <p>Bảo hành chính hãng từ 12-24 tháng tùy sản phẩm</p>
                </div>
                
                <div class="feature">
                    <div class="feature-icon">💰</div>
                    <h3>Giá cả cạnh tranh</h3>
                    <p>Cam kết giá tốt nhất thị trường</p>
                </div>
                
                <div class="feature">
                    <div class="feature-icon">🎁</div>
                    <h3>Khuyến mãi hấp dẫn</h3>
                    <p>Nhiều ưu đãi và khuyến mãi quanh năm</p>
                </div>
            </div>
        </div>
    </section>

    <!-- Footer -->
    <footer class="footer">
        <div class="container">
            <h3>MobileStore - Cửa hàng điện thoại di động</h3>
            <p>📍 123 Đường ABC, Quận 1, TP.HCM</p>
            <p>📞 1900-1234 | 📧 info@mobilestore.vn</p>
            <p>&copy; 2024 MobileStore. Tất cả quyền được bảo lưu.</p>
        </div>
    </footer>
</body>
</html> 