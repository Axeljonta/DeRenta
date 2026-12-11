import "./CarCard.css";
import { Link } from "react-router-dom";
import { FavoriteButton } from "../FavoriteButton/FavoriteButton";

export const CarCard = ({ car }) => {
  return (
    <article className="car-card">
      <div className="car-card-media">
        <img src={car.mainImageUrl} alt={car.carName} />
        <FavoriteButton car={car} className="car-card-fav-btn" />
      </div>

      <div className="car-card-content">
        <Link to={`/cars/${car.id}`} className="car-card-title">
          <h5>{car.carName}</h5>
        </Link>
        <small>{car.category?.name || "Categoría no disponible"}</small>
        <p>{car.carDescription}</p>
        {car.pricePerDay != null && (
          <div className="car-card-price">
            <strong>
              ${Number(car.pricePerDay).toLocaleString("es-AR")}
            </strong>{" "}
            <span>/ día</span>
          </div>
        )}
      </div>
    </article>
  );
};