w# Quick Start Guide

## Prerequisites
- MySQL 8.0+ running with database `blog_platform_db` created
- Node.js v16+
- Java JDK 17
- Maven 3.6+

## Database Setup
```sql
CREATE DATABASE blog_platform_db;
```

## Terminal 1: Start Backend (Spring Boot)
```bash
cd blog-platform/backend
mvn clean install
mvn spring-boot:run
```
✅ Backend runs on: http://localhost:8080

## Terminal 2: Start Frontend (React)
```bash
cd blog-platform/frontend
npm install
npm start
```
✅ Frontend opens on: http://localhost:3000

## Test the Application

### 1. Signup
- Go to http://localhost:3000
- Click "Signup"
- Fill in email, name, password
- Click "Sign Up"

### 2. Create a Post
- Click "Create Post" in navbar
- Enter title and content
- Click "Publish Post"

### 3. View Posts
- Home page shows all posts
- Click "Read More" to view full post

### 4. Add Comments
- On post details page
- Write comment and click "Post Comment"

### 5. Manage Posts
- Click "My Posts" to view/edit/delete your posts

### 6. View Profile
- Click "Profile" to see your information

## Postman Testing (Optional)

### Signup
```
POST http://localhost:8080/api/auth/signup
Body (JSON):
{
  "email": "test@example.com",
  "name": "Test User",
  "password": "password123",
  "confirmPassword": "password123"
}
```

### Login
```
POST http://localhost:8080/api/auth/login
Body (JSON):
{
  "email": "test@example.com",
  "password": "password123"
}
```
Copy the `id` from response.

### Create Post
```
POST http://localhost:8080/api/posts
Headers: User-Id: {user_id_from_login}
Body (JSON):
{
  "title": "My Blog Post",
  "content": "This is my blog post content"
}
```

### Get All Posts
```
GET http://localhost:8080/api/posts
```

### Get Single Post
```
GET http://localhost:8080/api/posts/{post_id}
```

### Create Comment
```
POST http://localhost:8080/api/posts/{post_id}/comments
Headers: User-Id: {user_id}
Body (JSON):
{
  "content": "Great post!"
}
```

### Get Comments
```
GET http://localhost:8080/api/posts/{post_id}/comments
```

### Update Post
```
PUT http://localhost:8080/api/posts/{post_id}
Headers: User-Id: {user_id}
Body (JSON):
{
  "title": "Updated Title",
  "content": "Updated content"
}
```

### Delete Post
```
DELETE http://localhost:8080/api/posts/{post_id}
Headers: User-Id: {user_id}
```

### Delete Comment
```
DELETE http://localhost:8080/api/comments/{comment_id}
Headers: User-Id: {user_id}
```

## Features Implemented ✅

### Frontend
- ✅ Signup page with validation
- ✅ Login page with authentication
- ✅ Home page with blog feed
- ✅ Create post page
- ✅ Edit post page
- ✅ Post details page with comments
- ✅ My posts page
- ✅ User profile page
- ✅ Responsive navbar
- ✅ localStorage for session management
- ✅ Clean, professional UI
- ✅ Mobile-responsive design

### Backend
- ✅ User entity with email, name, password, role
- ✅ BlogPost entity with title, content, timestamps
- ✅ Comment entity with content, user, post relationships
- ✅ User repository and service
- ✅ BlogPost repository and service
- ✅ Comment repository and service
- ✅ Auth controller (signup, login)
- ✅ BlogPost controller (CRUD operations)
- ✅ Comment controller (create, read, delete)
- ✅ CORS configuration
- ✅ Proper layered architecture
- ✅ DTOs for API responses
- ✅ MySQL integration
- ✅ Automatic table creation

## Default Credentials
- MySQL Username: `root`
- MySQL Password: `Root`

## Ports
- Backend: 8080
- Frontend: 3000
- MySQL: 3306
