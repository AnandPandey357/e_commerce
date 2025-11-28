# 🛍️ E-commerce Product & Order Management API

**Tech Stack:** Spring Boot 3.1.4, PostgreSQL, Hibernate, Spring Security, JWT, Maven, Docker

---

## ⭐ Key Features

- **Product Management**: CRUD operations with categories, pagination, sorting, filtering, and search
- **Shopping Cart**: Add/update/remove items with real-time management
- **Order Processing**: Transactional order creation with automatic inventory decrement
- **Payment Integration**: Mock payment provider (90% success rate simulation)
- **Authentication & Authorization**: JWT-based auth with role-based access control (USER/ADMIN)
- **Concurrency Handling**: Optimistic locking with `@Version` on Product entity
- **API Documentation**: Swagger UI available at `/swagger-ui.html`
- **Outstanding UI/UX**: Beautiful, responsive frontend with gradient design

---

## 🚀 Quick Start

### Option 1: Docker Compose (Recommended)

```bash
mvn clean package
docker-compose up --build
```

The app will be available at `http://localhost:8080`

### Option 2: Local Development

**Prerequisites:**
- Java 17+
- PostgreSQL 15+
- Maven 3.8+

**Steps:**

1. **Start PostgreSQL** and create database:
```sql
CREATE DATABASE ecommerce;
```

2. **Configure** `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. **Build and run:**
```bash
mvn clean package
java -jar target/ecommerce-0.0.1-SNAPSHOT.jar
```

---

## 📚 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token

### Products (Public GET, Admin POST/PUT/DELETE)
- `GET /api/products?page=0&size=10&sortBy=name&category=Electronics&search=phone`
- `GET /api/products/{id}`
- `POST /api/products` (Admin only)
- `PUT /api/products/{id}` (Admin only)
- `DELETE /api/products/{id}` (Admin only)

### Cart (Authenticated)
- `GET /api/cart`
- `POST /api/cart` - Add item `{productId: 1, quantity: 2}`
- `PUT /api/cart/{productId}?quantity=5`
- `DELETE /api/cart` - Clear cart

### Orders (Authenticated)
- `POST /api/orders` - Create order from cart
- `GET /api/orders/{id}`
- `PUT /api/orders/{id}/status?status=SHIPPED` (Admin only)

### Payments (Authenticated)
- `POST /api/payments/process` - Process payment `{orderId: 1, paymentMethod: "card"}`

---

## 🎨 Frontend UI

Access the beautiful, responsive web interface at:
```
http://localhost:8080
```

**Features:**
- Modern gradient design with smooth animations
- Product search and category filtering
- Shopping cart with real-time updates
- Secure authentication flow
- One-click checkout with payment processing

---

## 🧪 Testing

**Run tests:**
```bash
mvn test
```

**Manual Testing Flow:**

1. **Register** a user:
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"user1","password":"pass123","roles":["USER"]}'
```

2. **Login** and get token:
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"user1","password":"pass123"}'
```

3. **Create product** (register ADMIN user first):
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop","description":"High-end laptop","price":999.99,"inventory":10,"categoryName":"Electronics"}'
```

4. **Browse products**:
```bash
curl http://localhost:8080/api/products
```

5. **Add to cart**:
```bash
curl -X POST http://localhost:8080/api/cart \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"productId":1,"quantity":2}'
```

6. **Create order**:
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Authorization: Bearer YOUR_TOKEN"
```

7. **Process payment**:
```bash
curl -X POST http://localhost:8080/api/payments/process \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"orderId":1,"paymentMethod":"card"}'
```

---

## 🏗️ Project Structure

```
ecommerce/
├── src/main/java/com/example/ecommerce/
│   ├── model/          # JPA entities (Product, Order, Cart, User)
│   ├── repository/     # Spring Data JPA repositories
│   ├── service/        # Business logic with @Transactional
│   ├── controller/     # REST controllers
│   ├── security/       # JWT, SecurityConfig, UserDetailsService
│   └── dto/            # Request/Response DTOs
├── src/main/resources/
│   ├── static/         # Frontend HTML/CSS/JS
│   └── application.properties
├── Dockerfile
├── docker-compose.yml
└── pom.xml
```

---

## 🔒 Security

- Passwords encrypted with BCrypt
- JWT tokens with configurable expiration
- Role-based access control (RBAC)
- CORS enabled for frontend integration
- Stateless session management

---

## 📊 Database Schema

**Entities:**
- `users` - User accounts with roles
- `products` - Product catalog with versioning
- `categories` - Product categories
- `carts` - Shopping carts
- `cart_items` - Cart line items
- `orders` - Customer orders with status tracking
- `order_items` - Order line items

**Concurrency:** Products use optimistic locking (`@Version`) to prevent race conditions during inventory updates.

---

## 🎯 Next Steps

- [ ] Integrate real payment gateway (Stripe/Razorpay)
- [ ] Add order history for users
- [ ] Implement product reviews and ratings
- [ ] Add email notifications
- [ ] Implement caching with Redis
- [ ] Add comprehensive integration tests
- [ ] Deploy to cloud (AWS/Azure/Heroku)

---

## 📝 License

MIT License - feel free to use this project for learning and portfolio purposes!

---

**Built with ❤️ using Spring Boot**
