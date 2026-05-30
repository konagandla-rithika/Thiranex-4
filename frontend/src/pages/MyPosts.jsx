import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import * as apiService from '../services/apiService';

function MyPosts({ user }) {
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchUserPosts();
  }, [user]);

  const fetchUserPosts = async () => {
    try {
      setLoading(true);
      const response = await apiService.getUserBlogPosts(user.id);
      if (response.data.success) {
        setPosts(response.data.data);
      }
    } catch (err) {
      setError('Failed to load your posts');
    } finally {
      setLoading(false);
    }
  };

  const handleDeletePost = async (postId) => {
    if (window.confirm('Are you sure you want to delete this post?')) {
      try {
        await apiService.deleteBlogPost(postId);
        setPosts(posts.filter(p => p.id !== postId));
      } catch (err) {
        setError('Failed to delete post');
      }
    }
  };

  if (loading) {
    return (
      <div className="container">
        <div style={{ textAlign: 'center', padding: '2rem' }}>
          <div className="spinner"></div>
        </div>
      </div>
    );
  }

  return (
    <div className="container">
      <h1 style={{ marginBottom: '2rem', color: '#333' }}>My Posts</h1>
      {error && <div className="alert alert-error">{error}</div>}

      {posts.length === 0 ? (
        <div className="empty-state">
          <div className="empty-state-icon">✍️</div>
          <p>You haven't created any posts yet. <Link to="/create">Create your first post!</Link></p>
        </div>
      ) : (
        <div>
          {posts.map(post => (
            <div key={post.id} className="blog-card">
              <h3 className="blog-card-title">{post.title}</h3>
              <div className="blog-card-meta">
                Created: {new Date(post.createdAt).toLocaleDateString()}
                {post.updatedAt !== post.createdAt && (
                  <span> • Updated: {new Date(post.updatedAt).toLocaleDateString()}</span>
                )}
              </div>
              <p className="blog-card-content">{post.content}</p>
              <div className="blog-card-actions">
                <Link to={`/post/${post.id}`} className="btn btn-primary btn-small">
                  View
                </Link>
                <Link to={`/edit/${post.id}`} className="btn btn-secondary btn-small">
                  Edit
                </Link>
                <button 
                  onClick={() => handleDeletePost(post.id)}
                  className="btn btn-danger btn-small"
                >
                  Delete
                </button>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

export default MyPosts;
