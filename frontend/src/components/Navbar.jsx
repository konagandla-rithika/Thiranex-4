import React from 'react';
import { Link, useNavigate } from 'react-router-dom';

function Navbar({ user, onLogout }) {
  const navigate = useNavigate();

  const handleLogout = () => {
    onLogout();
    navigate('/');
  };

  return (
    <nav className="navbar">
      <Link to="/" className="navbar-brand">
        📝 Blog Platform
      </Link>
      <div className="navbar-menu">
        <Link to="/" className="navbar-link">Home</Link>
        {user && (
          <>
            <Link to="/create" className="navbar-link">Create Post</Link>
            <Link to="/my-posts" className="navbar-link">My Posts</Link>
            <Link to="/profile" className="navbar-link">Profile</Link>
            <span className="navbar-link">{user.name}</span>
            <button onClick={handleLogout} className="btn-logout">Logout</button>
          </>
        )}
        {!user && (
          <>
            <Link to="/signup" className="navbar-link">Signup</Link>
            <Link to="/login" className="navbar-link">Login</Link>
          </>
        )}
      </div>
    </nav>
  );
}

export default Navbar;
