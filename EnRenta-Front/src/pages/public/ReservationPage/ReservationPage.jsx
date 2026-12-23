import { useState, useMemo, useEffect } from "react";
import { Navigate, useLocation, useNavigate } from "react-router-dom";
import { FaAngleDoubleLeft } from "react-icons/fa";
import { useCarById } from "../../../hooks/useCarById.js";
import { reservationService } from "../../../services/reservationService.js"; // ajustá la ruta
import { ReservationForm } from "./components/ReservationForm/ReservationForm.jsx";
import { ReservationModal } from "./components/ReservationModal/ReservationModal.jsx";
import { ReservationSummary } from "./components/ReservationSummary/ReservationSummary.jsx";
import "./ReservationPage.css";

export const ReservationPage = ({ user }) => {
  const { car, loading } = useCarById();
  const location = useLocation();
  const navigate = useNavigate();

  const initialDates = location.state || {};
  const [startDate, setStartDate] = useState(initialDates.startDate || "");
  const [endDate, setEndDate] = useState(initialDates.endDate || "");
  const [city, setCity] = useState("");
  const [notes, setNotes] = useState("");
  const [dateError, setDateError] = useState("");
  const [submitting, setSubmitting] = useState(false);
  const [reservedRanges, setReservedRanges] = useState([]);
  const [modal, setModal] = useState({
    isOpen: false,
    type: "success",
    title: "",
    message: "",
  });

  // Cargar las fechas ya reservadas de este vehículo
  useEffect(() => {
    if (!car?.id) return;

    const fetchReservedDates = async () => {
      try {
        const data = await reservationService.getReservedDatesByCar(car.id);
        setReservedRanges(Array.isArray(data) ? data : []);
      } catch (err) {
        console.error("Error al cargar fechas ocupadas:", err);
      }
    };

    fetchReservedDates();
  }, [car?.id]);

  // Bloqueo para ADMIN en la página de reserva (#32)
  if (user?.role === "ADMIN") {
    return <Navigate to="/admin" replace />;
  }

  const todayISO = new Date().toISOString().split("T")[0];

  const hasDateOverlap = (start, end) => {
    if (!start || !end) return false;
    return reservedRanges.some(
      (range) => start <= range.endDate && end >= range.startDate
    );
  };

  const totalDays = useMemo(() => {
    if (!startDate || !endDate || endDate < startDate) return 0;
    const start = new Date(`${startDate}T00:00:00`);
    const end = new Date(`${endDate}T00:00:00`);
    const diff = Math.round((end - start) / (1000 * 60 * 60 * 24)) + 1;
    return diff > 0 ? diff : 0;
  }, [startDate, endDate]);

  const totalPrice = useMemo(() => {
    if (!car?.pricePerDay || totalDays <= 0) return null;
    return Number(car.pricePerDay) * totalDays;
  }, [car, totalDays]);

  const isDateRangeValid =
    Boolean(startDate) &&
    Boolean(endDate) &&
    startDate >= todayISO &&
    endDate >= startDate &&
    !hasDateOverlap(startDate, endDate);

  const handleConfirm = async (e) => {
    e.preventDefault();

    if (hasDateOverlap(startDate, endDate)) {
      setDateError("El rango seleccionado incluye fechas ya reservadas.");
      return;
    }

    if (!isDateRangeValid) {
      setDateError("Seleccioná un rango de fechas válido (retiro y devolución).");
      return;
    }

    setDateError("");
    setSubmitting(true);
    try {
      await reservationService.createReservation({
        carId: car.id,
        userId: user.id,
        startDate,
        endDate,
      });

      setModal({
        isOpen: true,
        type: "success",
        title: "¡Reserva realizada con éxito!",
        message: `Tu reserva para ${car.carName} del ${startDate} al ${endDate} quedó confirmada.`,
      });
    } catch (err) {
      setModal({
        isOpen: true,
        type: "error",
        title: "No se pudo completar la reserva",
        message:
          err.message ||
          "Ocurrió un error al procesar tu reserva. Por favor, intentá nuevamente.",
      });
    } finally {
      setSubmitting(false);
    }
  };

  if (loading || !car) {
    return <p className="reservation-loading">Cargando detalle de reserva...</p>;
  }

  return (
    <section className="reservation-page">
      <header className="reservation-header">
        <div>
          <span className="reservation-category">
            {car.category?.name || "Vehículo"}
          </span>
          <h1>Confirmar reserva: {car.carName}</h1>
        </div>
        <button type="button" onClick={() => navigate(-1)} aria-label="Volver">
          <FaAngleDoubleLeft />
        </button>
      </header>

      <div className="reservation-grid">
        <ReservationForm
          user={user}
          startDate={startDate}
          endDate={endDate}
          city={city}
          notes={notes}
          todayISO={todayISO}
          dateError={dateError}
          isDateRangeValid={isDateRangeValid && !dateError && !submitting}
          onStartDateChange={(val) => {
            setStartDate(val);
            if (endDate && hasDateOverlap(val, endDate)) {
              setDateError("El rango seleccionado incluye fechas ya reservadas.");
            } else {
              setDateError("");
            }
          }}
          onEndDateChange={(val) => {
            setEndDate(val);
            if (startDate && hasDateOverlap(startDate, val)) {
              setDateError("El rango seleccionado incluye fechas ya reservadas.");
            } else {
              setDateError("");
            }
          }}
          onCityChange={setCity}
          onNotesChange={setNotes}
          onSubmit={handleConfirm}
        />

        <ReservationSummary
          car={car}
          startDate={startDate}
          endDate={endDate}
          totalDays={totalDays}
          totalPrice={totalPrice}
        />

        <ReservationModal
          isOpen={modal.isOpen}
          type={modal.type}
          title={modal.title}
          message={modal.message}
          confirmText={modal.type === "success" ? "Volver al inicio" : "Intentar de nuevo"}
          onConfirm={() => {
            setModal((prev) => ({ ...prev, isOpen: false }));
            navigate(`/cars/${car.id}`); // o "/" si preferís llevarlo al home
          }}
          onClose={() => setModal((prev) => ({ ...prev, isOpen: false }))}
        />
      </div>
    </section>
  );
};
