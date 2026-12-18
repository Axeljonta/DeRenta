import { Link } from "react-router-dom";
import { FaHome, FaCar } from "react-icons/fa";
import "./NotFound.css";

const NotFound = () => {
  return (
    <section className="not-found">
      <div className="not-found-card">
        <span className="not-found-code">404</span>
        <h1>Página no encontrada</h1>
        <p>
          La dirección que buscás no existe o fue movida. Podés volver al inicio
          o explorar nuestros modelos disponibles.
        </p>

        <div className="not-found-actions">
          <Link to="/home" className="not-found-btn not-found-btn-primary">
            <FaHome /> Ir al inicio
          </Link>
          <Link to="/modelos" className="not-found-btn not-found-btn-secondary">
            <FaCar /> Ver modelos
          </Link>
        </div>
      </div>
    </section>
  );
};

export default NotFound;