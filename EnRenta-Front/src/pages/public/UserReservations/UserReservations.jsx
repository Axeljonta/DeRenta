import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { reservationService } from "../../../services/reservationService";
import "./UserReservations.css";

export const UserReservations = () => {
  const [reservations, setReservations] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const [reservationToCancel, setReservationToCancel] = useState(null);
  const [cancelError, setCancelError] = useState("");

  useEffect(() => {
    const fetchReservations = async () => {
      const user = JSON.parse(localStorage.getItem("user"));

      if (!user?.id) {
        setError("Tenés que iniciar sesión para ver tus reservas.");
        setLoading(false);
        return;
      }

      try {
        const data = await reservationService.getUserReservations(user.id);
        setReservations(data);
      } catch (err) {
        setError(err.message || "Error al obtener tu historial de reservas.");
      } finally {
        setLoading(false);
      }
    };

    fetchReservations();
  }, []);

  const handleConfirmCancel = async () => {
    if (!reservationToCancel) return;

    const user = JSON.parse(localStorage.getItem("user"));
    if (!user?.id) return;

    setCancelError("");
    try {
      await reservationService.cancelReservation(reservationToCancel, user.id);
      setReservations((prev) =>
        prev.map((res) =>
          res.id === reservationToCancel ? { ...res, status: "CANCELLED" } : res
        )
      );
      setReservationToCancel(null);
    } catch (err) {
      setCancelError(err.message || "No se pudo cancelar la reserva.");
      setReservationToCancel(null);
    }
  };

  if (loading) {
    return <div className="user-reservations-state">Cargando tus reservas...</div>;
  }

  if (error) {
    return <div className="user-reservations-state error">{error}</div>;
  }

  return (
    <section className="ur-container">
      <h1 className="ur-title">Mis reservas</h1>

      {cancelError && <div className="ur-cancel-error">{cancelError}</div>}

      {reservations.length === 0 ? (
        <div className="ur-empty">
          <p>
            Todavía no tenés reservas, buscá el vehículo que se adapte a tus
            necesidades.
          </p>
          <Link to="/modelos" className="ur-btn-explore">
            Ver modelos
          </Link>
        </div>
      ) : (
        <div className="ur-list">
          {reservations.map((res) => (
            <article key={res.id} className="ur-card">
              {res.carImage && (
                <img
                  src={res.carImage}
                  alt={res.carName}
                  className="ur-card-img"
                />
              )}

              <div className="ur-card-info">
                {res.categoryName && (
                  <span className="ur-category">{res.categoryName}</span>
                )}
                <h2 className="ur-car-name">{res.carName}</h2>
                <p>
                  <strong>Retiro:</strong> {res.startDate}
                </p>
                <p>
                  <strong>Devolución:</strong> {res.endDate}
                </p>
                <p>
                  <strong>Precio por día:</strong> ${res.pricePerDay}
                </p>
              </div>

              <div className="ur-card-actions">
                {res.status && (
                  <span
                    className={`ur-status ${
                      res.status === "CANCELLED" ? "ur-status-cancelled" : ""
                    }`}
                  >
                    {res.status}
                  </span>
                )}
                <Link to={`/cars/${res.carId}`} className="ur-detail-link">
                  Ver vehículo
                </Link>
                {res.status !== "CANCELLED" && (
                  <button
                    type="button"
                    className="ur-btn-cancel"
                    onClick={() => {
                      setCancelError("");
                      setReservationToCancel(res.id);
                    }}
                  >
                    Cancelar reserva
                  </button>
                )}
              </div>
            </article>
          ))}
        </div>
      )}

      {reservationToCancel && (
        <div className="ur-modal-overlay">
          <div className="ur-modal">
            <h3>Cancelar reserva</h3>
            <p>¿Estás seguro de que querés cancelar esta reserva?</p>
            <div className="ur-modal-actions">
              <button
                type="button"
                className="ur-btn-modal-keep"
                onClick={() => setReservationToCancel(null)}
              >
                Volver
              </button>
              <button
                type="button"
                className="ur-btn-modal-confirm"
                onClick={handleConfirmCancel}
              >
                Sí, cancelar
              </button>
            </div>
          </div>
        </div>
      )}
    </section>
  );
};