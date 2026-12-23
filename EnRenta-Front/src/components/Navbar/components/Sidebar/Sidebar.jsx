import { Link } from "react-router-dom";
import {
  FaHome,
  FaCar,
  FaMapMarkerAlt,
  FaQuestionCircle,
  FaShieldAlt,
  FaCalendarAlt
} from "react-icons/fa";
import "./Sidebar.css";

export const Sidebar = ({ open, onClose, user }) => {
  return (
    <>
      <div
        className={`sidebar-overlay ${open ? "active" : ""}`}
        onClick={onClose}
      />

      <aside className={`sidebar ${open ? "active" : ""}`}>
        <nav className="sidebar-nav" onClick={onClose}>
          <ul className="sidebar-list">
            <li>
              <Link to="/home">
                <FaHome className="sidebar-icon" />
                <span>Inicio</span>
              </Link>
            </li>
            <li>
              <Link to="/modelos">
                <FaCar className="sidebar-icon" />
                <span>Modelos</span>
              </Link>
            </li>
            <li>
              <Link to="/sucursales">
                <FaMapMarkerAlt className="sidebar-icon" />
                <span>Sucursales</span>
              </Link>
            </li>
            <li>
              <Link to="/faqs">
                <FaQuestionCircle className="sidebar-icon" />
                <span>FAQs</span>
              </Link>
            </li>

            {user && user.role !== "ADMIN" && (
              <li>
                <Link to="/mis-reservas">
                  <FaCalendarAlt className="sidebar-icon" />
                  <span>Mis reservas</span>
                </Link>
              </li>
            )}

            {user?.role === "ADMIN" && (
              <li className="sidebar-item-admin">
                <Link to="/admin">
                  <FaShieldAlt className="sidebar-icon" />
                  <span>Panel Admin</span>
                </Link>
              </li>
            )}
          </ul>
        </nav>
      </aside>
    </>
  );
};