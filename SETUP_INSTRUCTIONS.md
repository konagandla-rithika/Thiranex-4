# Blog Platform - Complete Setup Instructions

## 📋 Project Overview

A fully functional full-stack blog platform with:
- **Frontend**: React with responsive design
- **Backend**: Spring Boot REST API
- **Database**: MySQL
- **Features**: User authentication, blog post CRUD, comments system

---

## 🗂️ Project Structure

```
blog-platform/
├── frontend/
│   ├── public/
│   │   └── index.html
│   ├── src/
│   │   ├── components/
│   │   │   └── Navbar.jsx
│   │   ├── pages/
│   │   │   ├── Signup.jsx
│   │   │   ├── Login.jsx
│   │   │   ├── Home.jsx
│   │   │   ├── CreatePost.jsx
│   │   │   ├── EditPost.jsx
│   │   │   ├── PostDetails.jsx
│   │   │   ├── MyPosts.jsx
│   │   │   └── Profile.jsx
│   │   ├── services/
│   │   │   └── apiService.js
│   │   ├── App.jsx
│   │   ├── index.js
│   │   └── index.css
│   ├── package.json
│   └── .gitignore
│
├── backend/
│   ├── src/main/java/com/blogplatform/
│   │   ├── entity/
│   │   │   ├── User.java
│   │   │   ├── BlogPost.java
│   │   │   └── Comment.java
│   │   ├── repository/
│   │   │   ├── UserRepository.java
│   │   │   ├── BlogPostRepository.java
│   │   │   └── CommentRepository.java
│   │   ├── dto/
│   │   │   ├── UserDTO.java
│   │   │   ├── LoginRequest.java
│   │   │   ├── SignupRequest.java
│   │   │   ├── BlogPostDTO.java
│   │   │   ├── CreateBlogPostRequest.java
│   │   │   ├── CommentDTO.java
│   │   │   ├── CreateCommentRequest.java
│   │   │   └── ApiResponse.java
│   │   ├── service/
│   │   │   ├── UserService.java
│   │   │   ├── BlogPostService.java
│   │   │   └── CommentService.java
│   │   ├── controller/
│   │   │   ├── AuthController.java
│   │   │   ├── BlogPostController.java
│   │   │   └── CommentController.java
│   │   ├── config/
│   │   │   └── CorsConfig.java
│   │   └── BlogPlatformApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── pom.xml
│   └── .gitignore
│
├── README.md
└── QUICK_START.md
```

---

## 🔧 Installation Steps

### Step 1: Setup MySQL Database

```sql
CREATE DATABASE blog_platform_db;
```

**Connection Details:**
- Host: localhost
- Port: 3306
- Database: blog_platform_db
- Username: root
- Password: Root

### Step 2: Backend Setup

```bash
# Navigate to backend directory
cd blog-platform/backend

# Install dependencies using Maven
mvn clean install

# Run the Spring Boot application
mvn spring-boot:run
```

**Verify Backend:**
- Open browser and go to: http://localhost:8080/api/posts
- Should return empty JSON array: `[]`

### Step 3: Frontend Setup

```bash
# Navigate to frontend directory
cd blog-platform/frontend

# Install Node.js dependencies
npm install

# Start React development server
npm start
```

**Frontend URL:**
- Opens automatically at: http://localhost:3000

---

## 📱 Using the Application

### User Flow:

1. **Register (Signup)**
   - Click "Signup" in navbar
   - Enter email, name, password
   - Account is created and auto-logged in

2. **Login**
   - If not signed up, click "Login"
   - Enter email and password
   - Session stored in localStorage

3. **Create Blog Post**
   - Click "Create Post"
   - Enter title and content
   - Click "Publish Post"

4. **View Blog Posts**
   - Home page shows all published posts
   - Shows post preview and author info
   - Click "Read More" to see full post

5. **Add Comments**
   - On post details page
   - Write your comment in textarea
   - Click "Post Comment"
   - Comments appear immediately

6. **Edit Your Posts**
   - Click "My Posts"
   - Click "Edit" on any post
   - Modify title or content
   - Click "Update Post"

7. **Delete Posts/Comments**
   - Own posts: Click "Delete" on My Posts page
   - Own comments: Click "Delete" under comment
   - Requires confirmation

8. **View Profile**
   - Click "Profile" to see your information
   - Shows name, email, role, user ID

---

## 🔐 Security & Authentication

**Current Implementation:**
- Simple email/password authentication
- Passwords stored as plain text (for simplicity)
- User ID passed as header in requests
- localStorage stores user session

**For Production, Add:**
- Bcrypt password hashing
- JWT tokens instead of User-Id header
- HTTPS encryption
- Input validation & sanitization
- CSRF protection

---

## 📡 API Testing with Postman

### 1. Signup
```
POST http://localhost:8080/api/auth/signup
Content-Type: application/json

{
  "email": "john@example.com",
  "name": "John Doe",
  "password": "password123",
  "confirmPassword": "password123"
}
```

**Response:**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "id": 1,
    "email": "john@example.com",
    "name": "John Doe",
    "role": "USER"
  }
}
```

### 2. Login
```
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "password123"
}
```

### 3. Create Blog Post
```
POST http://localhost:8080/api/posts
Content-Type: application/json
User-Id: 1

{
  "title": "My First Blog Post",
  "content": "This is the content of my blog post..."
}
```

### 4. Get All Posts
```
GET http://localhost:8080/api/posts
```

### 5. Get Single Post
```
GET http://localhost:8080/api/posts/1
```

### 6. Get User Posts
```
GET http://localhost:8080/api/posts/user/1
```

### 7. Update Post
```
PUT http://localhost:8080/api/posts/1
Content-Type: application/json
User-Id: 1

{
  "title": "Updated Title",
  "content": "Updated content..."
}
```

### 8. Delete Post
```
DELETE http://localhost:8080/api/posts/1
User-Id: 1
```

### 9. Add Comment
```
POST http://localhost:8080/api/posts/1/comments
Content-Type: application/json
User-Id: 1

{
  "content": "Great blog post!"
}
```

### 10. Get Comments
```
GET http://localhost:8080/api/posts/1/comments
```

### 11. Delete Comment
```
DELETE http://localhost:8080/api/comments/1
User-Id: 1
```

---

## 🎨 Frontend Features

### Pages
- ✅ Signup / Registration
- ✅ Login
- ✅ Home (Blog Feed)
- ✅ Create Post
- ✅ Edit Post
- ✅ Post Details with Comments
- ✅ My Posts
- ✅ User Profile

### UI Components
- ✅ Responsive Navbar
- ✅ Blog Cards with Preview
- ✅ Forms with Validation
- ✅ Comment Section
- ✅ Loading Spinners
- ✅ Error Messages
- ✅ Empty States

### Design
- ✅ Modern gradient navbar
- ✅ Clean card-based layout
- ✅ Mobile responsive (all screen sizes)
- ✅ Smooth animations
- ✅ Professional color scheme

---

## ⚙️ Backend Features

### Entities
- **User**: id, email, name, password, role
- **BlogPost**: id, title, content, createdAt, updatedAt, user
- **Comment**: id, content, createdAt, user, blogPost

### Services
- **UserService**: Signup, Login, User retrieval
- **BlogPostService**: CRUD operations for posts
- **CommentService**: CRUD operations for comments

### Controllers
- **AuthController**: Signup and Login endpoints
- **BlogPostController**: Post management endpoints
- **CommentController**: Comment management endpoints

### Architecture
- Repository pattern for data access
- Service layer for business logic
- DTO pattern for API responses
- CORS configuration
- Layered architecture

---

## 🚀 Running the Application

### Option 1: VS Code Terminal

**Terminal 1 - Backend:**
```bash
cd blog-platform/backend
mvn spring-boot:run
```

**Terminal 2 - Frontend:**
```bash
cd blog-platform/frontend
npm start
```

### Option 2: Separate Command Prompts

**Command Prompt 1:**
```bash
cd C:\Users\konag\OneDrive\Desktop\Thiranex-4\blog-platform\backend
mvn spring-boot:run
```

**Command Prompt 2:**
```bash
cd C:\Users\konag\OneDrive\Desktop\Thiranex-4\blog-platform\frontend
npm start
```

---

## ✅ Verification Checklist

- [ ] MySQL database created: `blog_platform_db`
- [ ] Backend running on port 8080
- [ ] Frontend running on port 3000
- [ ] Can access http://localhost:3000
- [ ] Can access http://localhost:8080/api/posts
- [ ] Can signup new user
- [ ] Can login with user
- [ ] Can create blog post
- [ ] Can view blog posts
- [ ] Can add comments
- [ ] Can edit own posts
- [ ] Can delete own posts
- [ ] Can delete own comments
- [ ] Can view profile

---

## 🐛 Troubleshooting

### Backend Issues
**"Connection refused" error:**
- Ensure MySQL is running
- Check database exists: `blog_platform_db`
- Verify MySQL credentials in `application.properties`

**"Port 8080 already in use":**
- Find and kill process on port 8080
- Or change port in `application.properties`

**"mvn command not found":**
- Ensure Maven is installed and in PATH
- Or use: `./mvnw spring-boot:run` (Maven wrapper)

### Frontend Issues
**"Cannot find module" errors:**
- Run: `npm install`
- Delete `node_modules` and `package-lock.json`, then reinstall

**"Cannot connect to API":**
- Verify backend is running on 8080
- Check browser console for CORS errors
- Verify API URL in `apiService.js`

**"Port 3000 already in use":**
- Use: `npm start -- --port 3001`

---

## 📝 Notes

- **No Lombok**: All getters, setters, constructors written manually
- **No JWT yet**: Uses simple User-Id header for demo (add JWT for production)
- **Plaintext Passwords**: For demo only (use bcrypt in production)
- **Auto-migration**: Tables created automatically on startup
- **CORS Enabled**: Frontend can communicate with backend
- **Responsive Design**: Works on desktop, tablet, and mobile

---

## 🔄 Next Steps (Optional Enhancements)

1. Add JWT authentication
2. Implement password hashing with BCrypt
3. Add post categories/tags
4. Implement search functionality
5. Add pagination
6. User profile editing
7. Post liking/rating
8. Email notifications
9. User follow system
10. Real-time notifications

---

## 📞 Support

For issues or questions:
1. Check the README.md file
2. Review the QUICK_START.md file
3. Check browser console (F12) for errors
4. Check backend logs in terminal
5. Verify database connection

---

**Created:** May 30, 2026
**Status:** ✅ Ready to Deploy
