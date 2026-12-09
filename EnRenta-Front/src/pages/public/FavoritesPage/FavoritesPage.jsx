import { Link } from "react-router-dom";
import { useFavorites } from "../../../context/FavoritesContext";
import { CarCard } from "../../../components/CarCard/CarCard";
import "./FavoritesPage.css";

export function FavoritesPage() {
  const { favorites, loading, error, removeFavorite } = useFavorites();

  const handleRemove = async (carId) => {
    try {
      await removeFavorite(carId);
    } catch (err) {
      console.error("Error al quitar favorito:", err);
    }
  };

  if (loading) {
    return (
      <section className="favorites-page">
        <h2>Mis favoritos</h2>
        <p>Cargando tus autos favoritos...</p>
      </section>
    );
  }

  if (error) {
    return (
      <section className="favorites-page">
        <h2>Mis favoritos</h2>
        <p className="favorites-error">{error}</p>
      </section>
    );
  }

  return (
    <section className="favorites-page">
      <div className="favorites-header">
        <h2>Mis favoritos</h2>
        <span>{favorites.length}</span>
      </div>

      {favorites.length === 0 ? (
        <div className="favorites-empty">
          <p>Todavía no agregaste ningún auto a favoritos.</p>
          <Link to="/Home" className="favorites-link">
            Ver autos disponibles
          </Link>
        </div>
      ) : (
        <div className="favorites-grid">
          {favorites.map((car) => (
            <div key={car.id} className="favorites-card-wrapper">
              <CarCard car={car} />
              <button
                type="button"
                className="favorites-remove-btn"
                onClick={() => handleRemove(car.id)}
              >
                Eliminar de favoritos
              </button>
            </div>
          ))}
        </div>
      )}
    </section>
  );
}