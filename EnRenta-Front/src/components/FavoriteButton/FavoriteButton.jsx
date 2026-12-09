import { useNavigate } from "react-router-dom";
import { FaHeart, FaRegHeart } from "react-icons/fa";
import { useFavorites } from "../../context/FavoritesContext";
import { userService } from "../../services/userService";
import "./FavoriteButton.css";

export function FavoriteButton({ car, className = "" }) {
  const navigate = useNavigate();
  const { isFavorite, toggleFavorite } = useFavorites();

  const active = isFavorite(car.id);

  const handleClick = async (e) => {
    e.preventDefault();
    e.stopPropagation();

    const currentUser = userService.getLoggedInUser();
    if (!currentUser) {
      navigate("/login");
      return;
    }

    try {
      await toggleFavorite(car);
    } catch (error) {
      console.error("Error al actualizar favorito:", error);
    }
  };

  return (
    <button
      type="button"
      className={`favorite-btn ${active ? "is-favorite" : ""} ${className}`}
      onClick={handleClick}
      aria-label={active ? "Quitar de favoritos" : "Agregar a favoritos"}
      aria-pressed={active}
    >
      {active ? <FaHeart /> : <FaRegHeart />}
    </button>
  );
}