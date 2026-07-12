import { Link } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function Navbar() {
  const { logout, user } = useAuth();
  return (
    <nav className="navbar">
      <span className="brand">MediTrack</span>
      <div className="nav-links">
        <Link to="/dashboard">Dashboard</Link>
        <Link to="/medications">Medications</Link>
        <Link to="/health-log">Health Log</Link>
      </div>
      <div className="nav-user">
        <span>{user?.fullName}</span>
        <button onClick={logout}>Logout</button>
      </div>
    </nav>
  );
}
