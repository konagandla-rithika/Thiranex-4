import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import * as apiService from '../services/apiService';

function Home({ user }) {
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchPosts();
  }, []);

  const fetchPosts = async () => {
    try {
      setLoading(true);
      const response = await apiService.getAllBlogPosts();
      if (response.data.success) {
        setPosts(response.data.data);
      }
    } catch (err) {
      setError('Failed to load posts');
    } finally {
      setLoading(false);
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
      <h1 style={{ marginBottom: '2rem', color: '#333' }}>Blog Feed</h1>
      {error && <div className="alert alert-error">{error}</div>}

      {posts.length === 0 ? (
        <div className="empty-state">
          <div className="empty-state-icon">📚</div>
          <p>No blog posts yet. {user && <Link to="/create">Create the first one!</Link>}</p>
        </div>
      ) : (
        <div>
          {posts.map(post => (
            <div key={post.id} className="blog-card">
              <h3 className="blog-card-title">{post.title}</h3>
              <div className="blog-card-meta">
                By <strong>{post.user.name}</strong> • {new Date(post.createdAt).toLocaleDateString()}
              </div>
              <p className="blog-card-content">{post.content}</p>
              <div className="blog-card-actions">
                <Link to={`/post/${post.id}`} className="btn btn-primary btn-small">
                  Read More
                </Link>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

export default Home;
