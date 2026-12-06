# Project Folder and File Chart

This chart reflects the checked-in project tree. Build output, installed dependencies, IDE metadata, and uploaded media filenames are omitted.

```text
Cart24Seven/
├── .github/
│   └── workflows/
│       └── ci.yml
├── easycart-backend/
│   ├── .mvn/
│   │   └── wrapper/
│   │       └── maven-wrapper.properties
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── EasyCart/
│   │   │   │       └── Backend/
│   │   │   │           ├── config/
│   │   │   │           │   ├── AdminBootstrap.java
│   │   │   │           │   ├── AsyncExecutionConfig.java
│   │   │   │           │   ├── JwtFilter.java
│   │   │   │           │   ├── JwtService.java
│   │   │   │           │   ├── ProductDescriptionMigration.java
│   │   │   │           │   ├── ProductModerationMigration.java
│   │   │   │           │   ├── SecurityConfig.java
│   │   │   │           │   └── WebConfig.java
│   │   │   │           ├── controller/
│   │   │   │           │   ├── AdminUserController.java
│   │   │   │           │   ├── AuthController.java
│   │   │   │           │   ├── BuyerProfileController.java
│   │   │   │           │   ├── CartController.java
│   │   │   │           │   ├── CatalogAnalyticsController.java
│   │   │   │           │   ├── CategoryController.java
│   │   │   │           │   ├── HealthServlet.java
│   │   │   │           │   ├── HomeController.java
│   │   │   │           │   ├── OrderController.java
│   │   │   │           │   ├── ProductController.java
│   │   │   │           │   ├── ReviewController.java
│   │   │   │           │   ├── SellerController.java
│   │   │   │           │   └── UploadController.java
│   │   │   │           ├── dto/
│   │   │   │           │   ├── AuthResponse.java
│   │   │   │           │   ├── CatalogSummary.java
│   │   │   │           │   ├── CategoryDTO.java
│   │   │   │           │   ├── DeliveryAddress.java
│   │   │   │           │   ├── LoginRequest.java
│   │   │   │           │   ├── ProductDTO.java
│   │   │   │           │   ├── ProductResponse.java
│   │   │   │           │   └── RegisterRequest.java
│   │   │   │           ├── entity/
│   │   │   │           │   ├── Admin.java
│   │   │   │           │   ├── Buyer.java
│   │   │   │           │   ├── Cart.java
│   │   │   │           │   ├── CartItem.java
│   │   │   │           │   ├── Category.java
│   │   │   │           │   ├── Order.java
│   │   │   │           │   ├── PaymentAttempt.java
│   │   │   │           │   ├── Product.java
│   │   │   │           │   ├── ProductMedia.java
│   │   │   │           │   ├── Role.java
│   │   │   │           │   ├── Seller.java
│   │   │   │           │   └── User.java
│   │   │   │           ├── exception/
│   │   │   │           │   ├── CategoryNotFoundException.java
│   │   │   │           │   ├── GlobalExceptionHandler.java
│   │   │   │           │   └── ProductNotFoundException.java
│   │   │   │           ├── repository/
│   │   │   │           │   ├── CartItemRepository.java
│   │   │   │           │   ├── CartRepository.java
│   │   │   │           │   ├── CategoryRepository.java
│   │   │   │           │   ├── JdbcRepositorySupport.java
│   │   │   │           │   ├── OrderRepository.java
│   │   │   │           │   ├── PaymentAttemptRepository.java
│   │   │   │           │   ├── ProductMediaRepository.java
│   │   │   │           │   ├── ProductRepository.java
│   │   │   │           │   └── UserRepository.java
│   │   │   │           ├── service/
│   │   │   │           │   ├── AuthService.java
│   │   │   │           │   ├── CatalogAnalyticsService.java
│   │   │   │           │   ├── CatalogAnalyticsServiceImpl.java
│   │   │   │           │   ├── CategoryService.java
│   │   │   │           │   ├── ConcurrentCatalogReader.java
│   │   │   │           │   ├── OrderService.java
│   │   │   │           │   ├── ProductPricingInitializer.java
│   │   │   │           │   ├── ProductService.java
│   │   │   │           │   ├── RazorpayPaymentService.java
│   │   │   │           │   └── StockService.java
│   │   │   │           ├── serviceImpl/
│   │   │   │           │   ├── CategoryServiceImpl.java
│   │   │   │           │   └── ProductServiceImpl.java
│   │   │   │           ├── utils/
│   │   │   │           │   ├── DeliveryChargeCalculator.java
│   │   │   │           │   ├── FileUploadService.java
│   │   │   │           │   └── ProductPricing.java
│   │   │   │           └── EasycartBackendApplication.java
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── schema.sql
│   │   └── test/
│   │       └── java/
│   │           └── EasyCart/
│   │               └── Backend/
│   │                   ├── AuthControllerWebMvcTest.java
│   │                   ├── AuthServiceTest.java
│   │                   ├── DeliveryChargeCalculatorTest.java
│   │                   ├── EasycartBackendApplicationTests.java
│   │                   ├── GlobalExceptionHandlerTest.java
│   │                   ├── GlobalExceptionHandlerWebMvcTest.java
│   │                   ├── JwtFilterTest.java
│   │                   ├── JwtServiceTest.java
│   │                   ├── OrderServiceTest.java
│   │                   ├── ProductBinControllerTest.java
│   │                   ├── ProductControllerWebMvcTest.java
│   │                   ├── ProductPricingTest.java
│   │                   └── StockServiceTest.java
│   ├── uploads/ [media omitted]
│   ├── .dockerignore
│   ├── .gitattributes
│   ├── .gitignore
│   ├── Dockerfile
│   ├── JDBC_SETUP.md
│   ├── mvnw
│   ├── mvnw.cmd
│   └── pom.xml
├── easycart-frontend/
│   ├── public/
│   │   ├── favicon.svg
│   │   └── icons.svg
│   ├── src/
│   │   ├── assets/
│   │   │   ├── hero.png
│   │   │   ├── iphone16pro.png
│   │   │   ├── lenovo-loq-rtx5050.png
│   │   │   ├── logo.png
│   │   │   ├── nike-airmax-red.png
│   │   │   ├── oneplus-nord-ce5.png
│   │   │   ├── react.svg
│   │   │   ├── samsung-s26-ultra.png
│   │   │   ├── sony-headphones.png
│   │   │   └── vite.svg
│   │   ├── components/
│   │   │   ├── components.test.jsx
│   │   │   ├── Footer.jsx
│   │   │   ├── HeroSlider.jsx
│   │   │   ├── Navbar.jsx
│   │   │   ├── Pagination.jsx
│   │   │   ├── ProductCard.jsx
│   │   │   ├── ProductMediaSlider.jsx
│   │   │   ├── ProductSkeletonGrid.jsx
│   │   │   └── RatingStars.jsx
│   │   ├── context/
│   │   │   ├── AuthContext.jsx
│   │   │   ├── CartContext.jsx
│   │   │   ├── ProductContext.jsx
│   │   │   ├── ThemeContext.jsx
│   │   │   ├── ToastContext.jsx
│   │   │   └── WishlistContext.jsx
│   │   ├── pages/
│   │   │   ├── AddProduct.jsx
│   │   │   ├── AdminDashboard.jsx
│   │   │   ├── AdminOrders.jsx
│   │   │   ├── AdminProfile.jsx
│   │   │   ├── BrowsingHistory.jsx
│   │   │   ├── BuyerProfile.jsx
│   │   │   ├── Cart.jsx
│   │   │   ├── Categories.jsx
│   │   │   ├── Checkout.jsx
│   │   │   ├── Customers.jsx
│   │   │   ├── EditProduct.jsx
│   │   │   ├── Home.jsx
│   │   │   ├── Login.jsx
│   │   │   ├── ManageProducts.jsx
│   │   │   ├── MyOrders.jsx
│   │   │   ├── OrderDetails.jsx
│   │   │   ├── OrderSuccess.jsx
│   │   │   ├── ProductDetails.jsx
│   │   │   ├── Register.jsx
│   │   │   ├── SearchResults.jsx
│   │   │   ├── SellerDashboard.jsx
│   │   │   ├── SellerProfile.jsx
│   │   │   └── Wishlist.jsx
│   │   ├── router/
│   │   │   ├── AppRoutes.jsx
│   │   │   └── RequireRole.jsx
│   │   ├── services/
│   │   │   ├── api.js
│   │   │   ├── authService.jsx
│   │   │   ├── cartService.js
│   │   │   ├── orderService.js
│   │   │   ├── pricing.js
│   │   │   ├── pricing.test.js
│   │   │   ├── productService.js
│   │   │   └── resolveProductImage.js
│   │   ├── test/
│   │   │   └── setup.js
│   │   ├── utils/
│   │   │   ├── deliveryCharge.js
│   │   │   ├── deliveryCharge.test.js
│   │   │   ├── productSearch.js
│   │   │   └── productSearch.test.js
│   │   ├── App.css
│   │   ├── App.jsx
│   │   ├── index.css
│   │   └── main.jsx
│   ├── .gitignore
│   ├── .oxlintrc.json
│   ├── index.html
│   ├── package-lock.json
│   ├── package.json
│   ├── README.md
│   └── vite.config.js
├── uploads/ [media omitted]
├── .gitignore
├── PROJECT_STRUCTURE.md
├── README.md
└── render.yaml
```
