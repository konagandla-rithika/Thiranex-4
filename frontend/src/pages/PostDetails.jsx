import React, { useState, useEffect } from 'react';
import { useParams, Link, useNavigate } from 'react-router-dom';
import * as apiService from '../services/apiService';

function PostDetails({ user }) {
  const { postId } = useParams();
  const navigate = useNavigate();
  const [post, setPost] = useState(null);
  const [comments, setComments] = useState([]);
  const [commentText, setCommentText] = useState('');
  const [loading, setLoading] = useState(true);
  const [submittingComment, setSubmittingComment] = useState(false);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchPost();
    fetchComments();
  }, [postId]);

  const fetchPost = async () => {
    try {
      const response = await apiService.getBlogPostById(postId);
      if (response.data.success) {
        setPost(response.data.data);
      }
    } catch (err) {
      setError('Failed to load post');
    } finally {
      setLoading(false);
    }
  };

  const fetchComments = async () => {
    try {
      const response = await apiService.getCommentsByPostId(postId);
      if (response.data.success) {
        setComments(response.data.data);
      }
    } catch (err) {
      console.error('Failed to load comments');
    }
  };

  const handleAddComment = async (e) => {
    e.preventDefault();
    if (!user) {
      navigate('/login');
      return;
    }

    if (!commentText.trim()) {
      return;
    }

    setSubmittingComment(true);
    try {
      const response = await apiService.createComment(postId, commentText);
      if (response.data.success) {
        setComments([response.data.data, ...comments]);
        setCommentText('');
      }
    } catch (err) {
      setError('Failed to add comment');
    } finally {
      setSubmittingComment(false);
    }
  };

  const handleDeleteComment = async (commentId) => {
    try {
      await apiService.deleteComment(commentId);
      setComments(comments.filter(c => c.id !== commentId));
    } catch (err) {
      setError('Failed to delete comment');
    }
  };

  const handleDeletePost = async () => {
    if (window.confirm('Are you sure you want to delete this post?')) {
      try {
        await apiService.deleteBlogPost(postId);
        navigate('/my-posts');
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

  if (!post) {
    return (
      <div className="container">
        <div className="empty-state">
          <p>Post not found</p>
        </div>
      </div>
    );
  }

  const isPostOwner = user && user.id === post.user.id;

  return (
    <div className="container">
      {error && <div className="alert alert-error">{error}</div>}
      
      <div className="post-detail">
        <h1 className="post-detail-title">{post.title}</h1>
        <div className="post-detail-meta">
          By <strong>{post.user.name}</strong> • {new Date(post.createdAt).toLocaleString()}
          {post.updatedAt !== post.createdAt && (
            <span> (Updated: {new Date(post.updatedAt).toLocaleString()})</span>
          )}
        </div>
        <div className="post-detail-content">{post.content}</div>

        {isPostOwner && (
          <div className="post-actions">
            <Link to={`/edit/${post.id}`} className="btn btn-primary">
              Edit
            </Link>
            <button onClick={handleDeletePost} className="btn btn-danger">
              Delete
            </button>
          </div>
        )}
      </div>

      <div className="comments-section">
        <h2 className="comments-title">Comments</h2>

        {user && (
          <form className="comment-form" onSubmit={handleAddComment}>
            <div className="form-group">
              <textarea
                value={commentText}
                onChange={(e) => setCommentText(e.target.value)}
                placeholder="Add a comment..."
                rows="3"
              ></textarea>
            </div>
            <button 
              type="submit" 
              className="btn btn-primary"
              disabled={submittingComment}
            >
              {submittingComment ? 'Posting...' : 'Post Comment'}
            </button>
          </form>
        )}

        {!user && (
          <div className="alert alert-info">
            <Link to="/login">Login</Link> to add comments
          </div>
        )}

        {comments.length === 0 ? (
          <div className="empty-state">
            <p>No comments yet. Be the first to comment!</p>
          </div>
        ) : (
          <div className="comment-list">
            {comments.map(comment => (
              <div key={comment.id} className="comment-item">
                <div className="comment-author">{comment.user.name}</div>
                <div className="comment-date">
                  {new Date(comment.createdAt).toLocaleString()}
                </div>
                <div className="comment-content">{comment.content}</div>
                {user && user.id === comment.user.id && (
                  <div className="comment-actions">
                    <button 
                      onClick={() => handleDeleteComment(comment.id)}
                      className="btn btn-danger btn-small"
                    >
                      Delete
                    </button>
                  </div>
                )}
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
}

export default PostDetails;
