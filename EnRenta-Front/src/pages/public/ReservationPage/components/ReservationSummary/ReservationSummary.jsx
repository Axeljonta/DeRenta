import ProductGallery from "../../../../../components/ProductGallery/ProductGallery.jsx";
import { CarFeaturesDetail } from "../../../CarDetail/CarFeaturesDetail/CarFeaturesDetail.jsx";
import "./ReservationSummary.css";

export const ReservationSummary = ({
  car,
  startDate,
  endDate,
  totalDays,
  totalPrice,
}) => {
  return (
    <aside className="reservation-summary-column">
      <div className="reservation-card">
        <h2>Detalle del vehículo</h2>
        <ProductGallery name={car.carName} images={car.images} />

        <h3>{car.carName}</h3>
        <p className="reservation-description">{car.carDescription}</p>

        <CarFeaturesDetail features={car.features} />

        <div className="reservation-dates-summary">
          <div>
            <span>Retiro:</span>
            <strong>{startDate || "Sin seleccionar"}</strong>
          </div>
          <div>
            <span>Devolución:</span>
            <strong>{endDate || "Sin seleccionar"}</strong>
          </div>
          {car.pricePerDay != null && (
            <div>
              <span>Precio por día:</span>
              <strong>${Number(car.pricePerDay).toLocaleString("es-AR")}</strong>
            </div>
          )}
          {totalPrice != null && (
            <div className="reservation-total">
              <span>
                Total ({totalDays} {totalDays === 1 ? "día" : "días"}):
              </span>
              <strong>${totalPrice.toLocaleString("es-AR")}</strong>
            </div>
          )}
        </div>
      </div>
    </aside>
  );
};