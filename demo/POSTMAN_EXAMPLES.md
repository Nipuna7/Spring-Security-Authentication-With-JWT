# Postman Testing Examples - Quick Reference

## 🔓 PUBLIC ENDPOINTS (No token needed)

### 1. Register a New User
```
POST http://localhost:8080/register
Content-Type: application/json

Body:
{
    "username": "john",
    "password": "password123"
}
```

### 2. Login (Get JWT Token)
```
POST http://localhost:8080/login
Content-Type: application/json

Body:
{
    "username": "john",
    "password": "password123"
}

Response:
{
    "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

## 🔒 PROTECTED ENDPOINTS (JWT token required)

**⚠️ All requests below need this header:**
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
```

### 3. Get User Profile
```
GET http://localhost:8080/profile
Authorization: Bearer YOUR_TOKEN_HERE

Response:
{
    "username": "john",
    "message": "This is your profile",
    "authorities": "[ROLE_USER]"
}
```

### 4. Access Dashboard
```
GET http://localhost:8080/dashboard
Authorization: Bearer YOUR_TOKEN_HERE

Response:
{
    "message": "Welcome to your dashboard, john!",
    "status": "authenticated"
}
```

### 5. Get Greeting
```
GET http://localhost:8080/hello
Authorization: Bearer YOUR_TOKEN_HERE

Response:
{
    "message": "Hello, john! This is a protected endpoint."
}
```

### 6. Update Profile
```
POST http://localhost:8080/update-profile
Authorization: Bearer YOUR_TOKEN_HERE
Content-Type: application/json

Body:
{
    "email": "john@example.com",
    "phone": "123-456-7890"
}

Response:
{
    "message": "Profile updated successfully for john",
    "updatedFields": "{email=john@example.com, phone=123-456-7890}"
}
```

### 7. Admin Endpoint
```
GET http://localhost:8080/admin
Authorization: Bearer YOUR_TOKEN_HERE

Response:
{
    "message": "Admin area accessed by john",
    "role": "This endpoint could be restricted to ADMIN role only"
}
```

---

## Testing Order

1. ✅ Register → Create account
2. ✅ Login → Get token
3. ✅ Copy the token from response
4. ✅ Add "Authorization: Bearer TOKEN" header to all protected endpoints
5. ✅ Test each protected endpoint

---

## Remember:
- Token format: `Bearer YOUR_TOKEN` (with space!)
- Tokens expire after 24 hours
- Without token on protected endpoints → 403 Forbidden ❌
- With valid token → 200 OK ✅

