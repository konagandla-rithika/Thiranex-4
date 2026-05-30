import React from 'react';
import { Link } from 'react-router-dom';

function Profile({ user }) {
  return (
    <div className="container">
      <div className="post-detail" style={{ maxWidth: '600px' }}>
        <h1 style={{ marginBottom: '2rem', color: '#333' }}>User Profile</h1>
        
        <div className="form-group">
          <label>Name</label>
          <input 
            type="text" 
            value={user.name} 
            disabled 
            style={{ backgroundColor: '#f5f5f5' }}
          />
        </div>

        <div className="form-group">
          <label>Email</label>
          <input 
            type="email" 
            value={user.email} 
            disabled 
            style={{ backgroundColor: '#f5f5f5' }}
          />
        </div>

        <div className="form-group">
          <label>Role</label>
          <input 
            type="text" 
            value={user.role} 
            disabled 
            style={{ backgroundColor: '#f5f5f5' }}
          />
        </div>

        <div className="form-group">
          <label>User ID</label>
          <input 
            type="text" 
            value={user.id} 
            disabled 
            style={{ backgroundColor: '#f5f5f5' }}
          />
        </div>

        <div style={{ marginTop: '2rem' }}>
          <Link to="/my-posts" className="btn btn-primary">
            View My Posts
          </Link>
        </div>
      </div>
    </div>
  );
}

export default Profile;
