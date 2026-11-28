
function Navbar() {
  return (
    <nav className="navbar">
      <div className="logo">
        MediaTool Pro
      </div>

      <div className="nav-links">
        <a href="/">Home</a>
        <a href="#tools">Tools</a>
        <a href="#about">About</a>
      </div>

      <button className="login-btn">
        Login
      </button>
    </nav>
  );
}

export default Navbar;
