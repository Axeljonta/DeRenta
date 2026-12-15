import { useState, useMemo } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { FaAngleDoubleLeft } from "react-icons/fa";
import { useCarById } from "../../../hooks/useCarById.js";
import { ReservationForm } from "./components/ReservationForm/ReservationForm.jsx";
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

  const todayISO = new Date().toISOString().split("T")[0];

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
    endDate >= startDate;

  const handleConfirm = (e) => {
    e.preventDefault();
    if (!isDateRangeValid) {
      setDateError("Seleccioná un rango de fechas válido (retiro y devolución).");
      return;
    }
    setDateError("");
    console.log("Datos listos para reservar (#32):", {
      carId: car.id,
      userId: user.id,
      startDate,
      endDate,
      city,
      notes,
    });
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
          isDateRangeValid={isDateRangeValid}
          onStartDateChange={(val) => {
            setStartDate(val);
            setDateError("");
          }}
          onEndDateChange={(val) => {
            setEndDate(val);
            setDateError("");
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
      </div>
    </section>
  );
};