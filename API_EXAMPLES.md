# 🔌 API Examples Collection

Complete cURL examples for testing the E-commerce API.

---

## 🔐 Authentication

### Register New User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "johndoe",
    "password": "secure123",
    "roles": ["USER"]
  }'
```

### Register Admin User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin2",
    "password": "admin456",
    "roles": ["ADMIN", "USER"]
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "johndoe",
    "password": "secure123"
  }'
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "username": "johndoe"
}
```

**💡 Save the token for subsequent requests!**

---

## 📦 Products

### Get All Products (Paginated)
```bash
curl http://localhost:8080/api/products
```

### Get Products with Pagination & Sorting
```bash
curl "http://localhost:8080/api/products?page=0&size=5&sortBy=price"
```

### Filter by Category
```bash
curl "http://localhost:8080/api/products?category=Electronics"
```

### Search Products
```bash
curl "http://localhost:8080/api/products?search=laptop"
```

### Get Single Product
```bash
curl http://localhost:8080/api/products/1
```

### Create Product (Admin Only)
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Gaming Mouse",
    "description": "RGB mechanical gaming mouse",
    "price": 79.99,
    "inventory": 150,
    "categoryName": "Electronics"
  }'
```

### Update Product (Admin Only)
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Updated Product Name",
    "price": 899.99,
    "inventory": 20
  }'
```

### Delete Product (Admin Only)
```bash
curl -X DELETE http://localhost:8080/api/products/1 \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

---

## 🛒 Shopping Cart

### View Cart
```bash
curl http://localhost:8080/api/cart \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

### Add Item to Cart
```bash
curl -X POST http://localhost:8080/api/cart \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 2
  }'
```

### Update Cart Item Quantity
```bash
curl -X PUT "http://localhost:8080/api/cart/1?quantity=5" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

### Remove Item from Cart (set quantity to 0)
```bash
curl -X PUT "http://localhost:8080/api/cart/1?quantity=0" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

### Clear Cart
```bash
curl -X DELETE http://localhost:8080/api/cart \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

---

## 📋 Orders

### Create Order (from cart)
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

**Response:**
```json
{
  "id": 1,
  "user": {...},
  "items": [...],
  "total": 1999.98,
  "status": "PROCESSING",
  "createdAt": "2024-11-28T10:30:00Z"
}
```

### Get Order Details
```bash
curl http://localhost:8080/api/orders/1 \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

### Update Order Status (Admin Only)
```bash
curl -X PUT "http://localhost:8080/api/orders/1/status?status=SHIPPED" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

**Valid Statuses:** `CREATED`, `PROCESSING`, `PAID`, `SHIPPED`, `CANCELLED`, `FAILED`

---

## 💳 Payments

### Process Payment
```bash
curl -X POST http://localhost:8080/api/payments/process \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": 1,
    "paymentMethod": "card"
  }'
```

**Success Response:**
```json
{
  "status": "success",
  "message": "Payment processed successfully"
}
```

**Failure Response (10% chance):**
```json
{
  "status": "failed",
  "message": "Payment failed"
}
```

---

## 🏥 Health Check

### Check API Health
```bash
curl http://localhost:8080/api/health
```

**Response:**
```json
{
  "status": "UP",
  "timestamp": "2024-11-28T10:30:00.000Z",
  "service": "E-commerce API"
}
```

---

## 🔄 Complete Workflow Example

### 1. Register & Login
```bash
# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"test123","roles":["USER"]}'

# Login
TOKEN=$(curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"test123"}' | jq -r '.token')

echo "Token: $TOKEN"
```

### 2. Browse Products
```bash
curl http://localhost:8080/api/products?size=3
```

### 3. Add Items to Cart
```bash
# Add MacBook (product ID 1)
curl -X POST http://localhost:8080/api/cart \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"productId":1,"quantity":1}'

# Add iPhone (product ID 2)
curl -X POST http://localhost:8080/api/cart \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"productId":2,"quantity":2}'
```

### 4. View Cart
```bash
curl http://localhost:8080/api/cart \
  -H "Authorization: Bearer $TOKEN"
```

### 5. Create Order
```bash
ORDER_ID=$(curl -X POST http://localhost:8080/api/orders \
  -H "Authorization: Bearer $TOKEN" | jq -r '.id')

echo "Order ID: $ORDER_ID"
```

### 6. Process Payment
```bash
curl -X POST http://localhost:8080/api/payments/process \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{\"orderId\":$ORDER_ID,\"paymentMethod\":\"card\"}"
```

### 7. Check Order Status
```bash
curl http://localhost:8080/api/orders/$ORDER_ID \
  -H "Authorization: Bearer $TOKEN"
```

---

## 📊 Advanced Queries

### Search with Multiple Filters
```bash
curl "http://localhost:8080/api/products?search=pro&category=Electronics&page=0&size=5&sortBy=price"
```

### Get Expensive Products (sorted by price descending)
```bash
curl "http://localhost:8080/api/products?sortBy=price&page=0&size=10"
```

---

## 🧪 Testing Scenarios

### Scenario 1: Concurrent Inventory Update
Run these commands simultaneously to test optimistic locking:

**Terminal 1:**
```bash
curl -X POST http://localhost:8080/api/cart \
  -H "Authorization: Bearer $TOKEN1" \
  -H "Content-Type: application/json" \
  -d '{"productId":1,"quantity":10}'
```

**Terminal 2:**
```bash
curl -X POST http://localhost:8080/api/cart \
  -H "Authorization: Bearer $TOKEN2" \
  -H "Content-Type: application/json" \
  -d '{"productId":1,"quantity":10}'
```

### Scenario 2: Insufficient Inventory
```bash
# Try to order more than available inventory
curl -X POST http://localhost:8080/api/cart \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"productId":1,"quantity":1000}'
```

### Scenario 3: Unauthorized Access
```bash
# Try to create product without admin role
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer USER_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"name":"Test","price":99.99}'
```

---

## 🎯 PowerShell Examples (Windows)

### Login and Save Token
```powershell
$response = Invoke-RestMethod -Uri "http://localhost:8080/api/auth/login" `
  -Method Post `
  -ContentType "application/json" `
  -Body '{"username":"user","password":"user123"}'

$token = $response.token
Write-Host "Token: $token"
```

### Get Products
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/products"
```

### Add to Cart
```powershell
$headers = @{
    "Authorization" = "Bearer $token"
    "Content-Type" = "application/json"
}

Invoke-RestMethod -Uri "http://localhost:8080/api/cart" `
  -Method Post `
  -Headers $headers `
  -Body '{"productId":1,"quantity":2}'
```

---

## 📝 Notes

- Replace `YOUR_TOKEN_HERE` with actual JWT token from login response
- All authenticated endpoints require `Authorization: Bearer TOKEN` header
- Dates are in ISO 8601 format (UTC)
- Prices are in decimal format (e.g., 99.99)
- Mock payment has 90% success rate

---

## 🔗 Swagger UI

For interactive API testing, visit:
```
http://localhost:8080/swagger-ui.html
```

---

**Happy Testing! 🚀**
