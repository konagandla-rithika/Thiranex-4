import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

// Get user from localStorage
const getAuthHeaders = () => {
  const user = JSON.parse(localStorage.getItem('user') || 'null');
  return {
    'User-Id': user?.id || '',
  };
};

// Auth APIs
export const signup = (email, name, password, confirmPassword) => {
  return axios.post(`${API_BASE_URL}/auth/signup`, {
    email,
    name,
    password,
    confirmPassword,
  });
};

export const login = (email, password) => {
  return axios.post(`${API_BASE_URL}/auth/login`, {
    email,
    password,
  });
};

// Blog Post APIs
export const createBlogPost = (title, content) => {
  return axios.post(
    `${API_BASE_URL}/posts`,
    { title, content },
    { headers: getAuthHeaders() }
  );
};

export const getAllBlogPosts = () => {
  return axios.get(`${API_BASE_URL}/posts`);
};

export const getBlogPostById = (id) => {
  return axios.get(`${API_BASE_URL}/posts/${id}`);
};

export const getUserBlogPosts = (userId) => {
  return axios.get(`${API_BASE_URL}/posts/user/${userId}`);
};

export const updateBlogPost = (id, title, content) => {
  return axios.put(
    `${API_BASE_URL}/posts/${id}`,
    { title, content },
    { headers: getAuthHeaders() }
  );
};

export const deleteBlogPost = (id) => {
  return axios.delete(`${API_BASE_URL}/posts/${id}`, {
    headers: getAuthHeaders(),
  });
};

// Comment APIs
export const createComment = (postId, content) => {
  return axios.post(
    `${API_BASE_URL}/posts/${postId}/comments`,
    { content },
    { headers: getAuthHeaders() }
  );
};

export const getCommentsByPostId = (postId) => {
  return axios.get(`${API_BASE_URL}/posts/${postId}/comments`);
};

export const deleteComment = (commentId) => {
  return axios.delete(`${API_BASE_URL}/comments/${commentId}`, {
    headers: getAuthHeaders(),
  });
};
