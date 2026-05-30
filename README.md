# Blog Platform - Full Stack Application

A complete full-stack blog platform built with React, Spring Boot, and MySQL with support for creating, editing, and commenting on blog posts.

## Project Structure

```
blog-platform/
├── frontend/          # React application
├── backend/           # Spring Boot REST API
```

## Tech Stack

### Frontend
- **React** 18.2.0
- **React Router** 6.8.0
- **Axios** 1.3.0
- **CSS3** for styling

### Backend
- **Spring Boot** 3.1.0
- **Spring Data JPA** for database operations
- **MySQL** 8.0.33
- **Java** 17

### Database
- **MySQL** 8.0+

## Prerequisites

Before running the application, ensure you have installed:

1. **Node.js** (v16 or higher) - for frontend
2. **Java JDK** 17 - for backend
3. **Maven** 3.6+ - for building backend
4. **MySQL** 8.0+ - for database

## Database Setup

1. Open MySQL command line or MySQL Workbench
2. Create the database:

```sql
CREATE DATABASE blog_platform_db;
USE blog_platform_db;
```

3. The tables will be created automatically when the Spring Boot application starts (using `spring.jpa.hibernate.ddl-auto=update`)

Default credentials (configured in `application.properties`):
- Username: `root`
- Password: `Root`

## Backend Setup

### Step 1: Navigate to backend directory

```bash
cd blog-platform/backend
```

### Step 2: Build the project using Maven

```bash
mvn clean install
```

### Step 3: Run the application

```bash
mvn spring-boot:run
```

Or run directly with:

```bash
java -jar target/blog-platform-api-1.0.0.jar
```

The backend API will be available at: `http://localhost:8080`

### Verify Backend is Running

Open your browser and visit: `http://localhost:8080/api/posts`

You should see an empty array `[]` or a JSON response.

## Frontend Setup

### Step 1: Navigate to frontend directory

```bash
cd blog-platform/frontend
```

### Step 2: Install dependencies

```bash
npm install
```

### Step 3: Start the development server

```bash
npm start
```

The frontend will automatically open in your browser at: `http://localhost:3000`

## API Endpoints

### Authentication
- `POST /api/auth/signup` - Register a new user
- `POST /api/auth/login` - Login user

### Blog Posts
- `POST /api/posts` - Create a new blog post
- `GET /api/posts` - Get all blog posts
- `GET /api/posts/{id}` - Get a specific blog post
- `GET /api/posts/user/{userId}` - Get user's posts
- `PUT /api/posts/{id}` - Update a blog post
- `DELETE /api/posts/{id}` - Delete a blog post

### Comments
- `POST /api/posts/{postId}/comments` - Add a comment
- `GET /api/posts/{postId}/comments` - Get all comments for a post
- `DELETE /api/comments/{commentId}` - Delete a comment

## Testing with Postman

1. **Signup a user:**
   - URL: `http://localhost:8080/api/auth/signup`
   - Method: POST
   - Body (JSON):
   ```json
   {
     "email": "user@example.com",
     "name": "John Doe",
     "password": "password123",
     "confirmPassword": "password123"
   }
   ```

2. **Login:**
   - URL: `http://localhost:8080/api/auth/login`
   - Method: POST
   - Body (JSON):
   ```json
   {
     "email": "user@example.com",
     "password": "password123"
   }
   ```
   - Save the `id` from response

3. **Create a blog post:**
   - URL: `http://localhost:8080/api/posts`
   - Method: POST
   - Headers: `User-Id: {id_from_login}`
   - Body (JSON):
   ```json
   {
     "title": "My First Blog Post",
     "content": "This is the content of my blog post"
   }
   ```

## Frontend Features

1. **Authentication**
   - User signup with email validation
   - User login
   - Logout functionality
   - Session persistence using localStorage

2. **Blog Posts**
   - View all published blog posts
   - Create new blog posts
   - Edit own blog posts
   - Delete own blog posts
   - View post details

3. **Comments**
   - Add comments to blog posts
   - View all comments on a post
   - Delete own comments

4. **User Profile**
   - View user profile information
   - View user's published posts

5. **Responsive Design**
   - Mobile-friendly interface
   - Desktop-optimized layout
   - Responsive navbar

## Usage Flow

1. **Signup/Register:**
   - Go to http://localhost:3000
   - Click "Signup" in navbar
   - Fill in your details and register

2. **Login:**
   - If not logged in, click "Login"
   - Enter your email and password

3. **Create a Post:**
   - After login, click "Create Post" in navbar
   - Fill in title and content
   - Click "Publish Post"

4. **View Posts:**
   - Home page shows all blog posts
   - Click "Read More" on any post to see details

5. **Add Comments:**
   - On post details page, scroll to comments section
   - Write your comment in the text area
   - Click "Post Comment"

6. **Manage Your Posts:**
   - Click "My Posts" in navbar
   - View, edit, or delete your posts

7. **View Profile:**
   - Click "Profile" in navbar
   - View your account information

## Important Notes

1. **Authentication:** Uses simple email/password authentication stored in database. Password is stored as plain text for simplicity (in production, use bcrypt).

2. **User ID Passing:** The frontend stores user information in `localStorage` and passes `User-Id` as a header in API requests for authorization.

3. **CORS:** Backend is configured to accept requests from `http://localhost:3000`

4. **Database:** MySQL automatically creates tables on first run thanks to Hibernate's `ddl-auto=update` setting.

## Troubleshooting

### Backend won't start
- Check if MySQL is running
- Verify database credentials in `application.properties`
- Check if port 8080 is already in use

### Frontend can't connect to backend
- Ensure backend is running on http://localhost:8080
- Check browser console for CORS errors
- Verify CORS configuration in backend

### Database issues
- Drop and recreate the database:
  ```sql
  DROP DATABASE blog_platform_db;
  CREATE DATABASE blog_platform_db;
  ```
- Restart the backend

## Future Enhancements

- Implement JWT token-based authentication
- Add user profile editing
- Implement post categories/tags
- Add search functionality
- Add post liking/rating system
- Implement email notifications
- Add pagination for posts and comments
- Add user follow system
- Implement real-time notifications

## License

This project is open source and available under the MIT License.
