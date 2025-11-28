# ⚡ Quick Start Guide

## 🚀 Fastest Way to Run (Docker)

```bash
cd c:\Users\anand\Desktop\java2\ecommerce
mvn clean package
docker-compose up --build
```

Then open your browser to **http://localhost:8080**

---

## 🎯 Test Credentials

**Admin Account:**
- Username: `admin`
- Password: `admin123`

**Regular User:**
- Username: `user`
- Password: `user123`

---

## 📱 Using the Web Interface

1. **Login** with credentials above
2. **Browse Products** - 10 sample products pre-loaded
3. **Search & Filter** - Try searching "laptop" or filter by "Electronics"
4. **Add to Cart** - Click "Add to Cart" on any product
5. **Checkout** - Go to Cart and click "Proceed to Checkout"
6. **Payment** - Mock payment (90% success rate)

---

## 🔧 Local Development (No Docker)

**Prerequisites:** Java 17+, PostgreSQL, Maven

1. **Start PostgreSQL:**
```bash
# Create database
createdb ecommerce
```

2. **Configure application.properties:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce
spring.datasource.username=postgres
spring.datasource.password=your_password
```

3. **Run:**
```bash
mvn spring-boot:run
```

---

## 🧪 API Testing with cURL

**1. Register:**
```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"testuser\",\"password\":\"test123\",\"roles\":[\"USER\"]}"
```

**2. Login:**
```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"testuser\",\"password\":\"test123\"}"
```

Copy the token from response.

**3. Browse Products:**
```bash
curl http://localhost:8080/api/products?page=0^&size=5
```

**4. Add to Cart:**
```bash
curl -X POST http://localhost:8080/api/cart ^
  -H "Authorization: Bearer YOUR_TOKEN_HERE" ^
  -H "Content-Type: application/json" ^
  -d "{\"productId\":1,\"quantity\":2}"
```

**5. Create Order:**
```bash
curl -X POST http://localhost:8080/api/orders ^
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

**6. Process Payment:**
```bash
curl -X POST http://localhost:8080/api/payments/process ^
  -H "Authorization: Bearer YOUR_TOKEN_HERE" ^
  -H "Content-Type: application/json" ^
  -d "{\"orderId\":1,\"paymentMethod\":\"card\"}"
```

---

## 📚 Swagger API Docs

Once running, visit: **http://localhost:8080/swagger-ui.html**

---

## ✅ Key Features Demonstrated

✔️ **Pagination & Filtering** - Products with query params
✔️ **Search** - Full-text search across name/description
✔️ **JWT Auth** - Secure token-based authentication
✔️ **RBAC** - Role-based access (Admin vs User)
✔️ **Transactions** - Atomic order processing
✔️ **Concurrency** - Optimistic locking on inventory
✔️ **Mock Payments** - Simulated payment gateway
✔️ **Beautiful UI** - Modern gradient design

---

## 🎨 UI Features

- Responsive design (mobile-friendly)
- Real-time cart updates
- Smooth animations and transitions
- Category filtering
- Product search
- Gradient theme with modern aesthetics

---

## 📂 Project Structure

```
ecommerce/
├── controller/      # REST APIs
├── service/        # Business logic
├── repository/     # Data access
├── model/          # JPA entities
├── security/       # JWT + Spring Security
├── dto/            # Request/Response objects
└── config/         # Data initialization
```

---

## 🐛 Troubleshooting

**Port 8080 in use?**
```properties
# Change in application.properties
server.port=8081
```

**Database connection failed?**
- Verify PostgreSQL is running
- Check credentials in `application.properties`

**Build failed?**
```bash
mvn clean install -U
```

---

**Happy Coding! 🎉**
