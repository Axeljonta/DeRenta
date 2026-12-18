// importo el logo
import logo from '../../assets/LogoNegro.png'
// importo estilos del componente
import './Navbar.css' 
import { UserAvatar } from './components/UserAvatar/UserAvatar.jsx'
import { Sidebar } from './components/Sidebar/Sidebar.jsx';
// Importo iconos
import { FaAngleDoubleRight } from "react-icons/fa";
import { HiMenuAlt2 } from "react-icons/hi";
import { FaHeart } from "react-icons/fa";
// Importo useState para el menu responsive
import { useState } from 'react'
import { Link } from 'react-router-dom';

function Navbar({ user, onLogout }) {
  const [open, setOpen] = useState(false);

  return (
    <>
      <nav className="navbar">
        <div className="menu" onClick={() => setOpen(!open)}>
          <HiMenuAlt2 className="menu-icon" />
        </div>

        <div className="navbar-logo">
          <Link to="/home">
            <img src={logo} alt="Logo" />
          </Link>
        </div>

        <ul className="navbar-links">
          {user ? (
            <>
              {user.role === "ADMIN" ? (
                <li>
                  <Link to="/admin" className="navbar-btn navbar-btn-admin">
                    Admin
                  </Link>
                </li>
              ) : (
                <li className="navbar-item-favorites">
                  <Link
                    to="/favorites"
                    className="navbar-fav-link"
                    aria-label="Mis favoritos"
                    title="Mis favoritos"
                  >
                    <FaHeart />
                  </Link>
                </li>
              )}
              <li className="navbar-item-profile">
                <Link to="/profile" className="navbar-user-link">
                  <UserAvatar
                    firstName={user.firstName}
                    lastName={user.lastName}
                  />
                </Link>
              </li>
              <li>
                <button
                  onClick={onLogout}
                  className="navbar-btn navbar-btn-logout"
                >
                  Cerrar Sesión
                </button>
              </li>
            </>
          ) : (
            <>
              <li>
                <Link to="/register" className="navbar-btn navbar-btn-register">
                  <FaAngleDoubleRight /> Crear cuenta
                </Link>
              </li>
              <li>
                <Link to="/login" className="navbar-btn navbar-btn-login">
                  Iniciar sesión
                </Link>
              </li>
            </>
          )}
        </ul>
      </nav>

      <Sidebar open={open} onClose={() => setOpen(false)} user={user} />
    </>
  );
}

export default Navbar;