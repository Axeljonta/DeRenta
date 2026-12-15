import { useState, useEffect, useCallback } from "react";
import { useNavigate } from "react-router-dom";
import { FaChevronLeft, FaChevronRight } from "react-icons/fa";
import { carService } from "../../../../services/carService"; // ajustá ruta según tu estructura
import "./CarAvailability.css";

const MONTH_NAMES = [
  "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
  "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
];

const WEEK_DAYS = ["Lu", "Ma", "Mi", "Ju", "Vi", "Sá", "Do"];

const formatDateISO = (year, month, day) => {
  const m = String(month + 1).padStart(2, "0");
  const d = String(day).padStart(2, "0");
  return `${year}-${m}-${d}`;
};

export const CarAvailability = ({ carId }) => {
  const navigate = useNavigate();

  const [occupiedRanges, setOccupiedRanges] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  

  // Mes base del calendario doble (izquierdo = baseMonth, derecho = baseMonth + 1)
  const [baseDate, setBaseDate] = useState(() => {
    const now = new Date();
    return new Date(now.getFullYear(), now.getMonth(), 1);
  });

  // Selección de rango del usuario
  const [selectedStart, setSelectedStart] = useState("");
  const [selectedEnd, setSelectedEnd] = useState("");
  const [selectionWarning, setSelectionWarning] = useState("");

  const todayISO = (() => {
    const now = new Date();
    return formatDateISO(now.getFullYear(), now.getMonth(), now.getDate());
  })();

  const fetchOccupiedDates = useCallback(async () => {
    if (!carId) return;
    setLoading(true);
    setError(null);
    try {
      const data = await carService.getOccupiedDates(carId);
      setOccupiedRanges(Array.isArray(data) ? data : []);
    } catch (err) {
      console.error("Error al obtener disponibilidad:", err);
      setError("No se pudo obtener la información de fechas disponibles en este momento.");
    } finally {
      setLoading(false);
    }
  }, [carId]);

  useEffect(() => {
    fetchOccupiedDates();
  }, [fetchOccupiedDates]);

  const isDateOccupied = (dateISO) => {
    return occupiedRanges.some(
      (range) => dateISO >= range.startDate && dateISO <= range.endDate
    );
  };

  const hasOccupiedInRange = (startISO, endISO) => {
    return occupiedRanges.some(
      (range) => range.startDate <= endISO && range.endDate >= startISO
    );
  };

  const handleDayClick = (dateISO) => {
    if (dateISO < todayISO || isDateOccupied(dateISO)) return;
    setSelectionWarning("");

    if (!selectedStart || (selectedStart && selectedEnd)) {
      setSelectedStart(dateISO);
      setSelectedEnd("");
      return;
    }

    if (dateISO < selectedStart) {
      setSelectedStart(dateISO);
      setSelectedEnd("");
      return;
    }

    if (hasOccupiedInRange(selectedStart, dateISO)) {
      setSelectionWarning("El rango seleccionado incluye fechas ya reservadas. Elegí otro período.");
      return;
    }

    setSelectedEnd(dateISO);
  };

  const handlePrevMonth = () => {
    setBaseDate((prev) => new Date(prev.getFullYear(), prev.getMonth() - 1, 1));
  };

  const handleNextMonth = () => {
    setBaseDate((prev) => new Date(prev.getFullYear(), prev.getMonth() + 1, 1));
  };

  const handleGoToReservation = () => {
    const loggedUser = localStorage.getItem("user");

    if (!loggedUser) {
      navigate("/login", {
        state: {
          from: `/cars/${carId}/reserve`,
          bookingData: {
            carId,
            startDate: selectedStart,
            endDate: selectedEnd,
          },
          authWarning:
            "El inicio de sesión es obligatorio para realizar una reserva. En caso de no estar registrado, deberás registrarte.",
        },
      });
      return;
    }

    navigate(`/cars/${carId}/reserve`, {
      state: {
        carId,
        startDate: selectedStart,
        endDate: selectedEnd,
      },
    });
  };

  const renderMonth = (year, month) => {
    const firstDayOfWeek = (new Date(year, month, 1).getDay() + 6) % 7; // Lunes = 0
    const daysInMonth = new Date(year, month + 1, 0).getDate();

    const cells = [];
    for (let i = 0; i < firstDayOfWeek; i++) {
      cells.push(<div key={`empty-${i}`} className="calendar-day-empty" />);
    }

    for (let day = 1; day <= daysInMonth; day++) {
      const dateISO = formatDateISO(year, month, day);
      const isPast = dateISO < todayISO;
      const occupied = isDateOccupied(dateISO);
      const isSelectedEdge = dateISO === selectedStart || dateISO === selectedEnd;
      const isInSelectedRange =
        selectedStart && selectedEnd && dateISO > selectedStart && dateISO < selectedEnd;

      let statusClass = "available";
      if (isPast) statusClass = "past";
      else if (occupied) statusClass = "occupied";
      else if (isSelectedEdge) statusClass = "selected-edge";
      else if (isInSelectedRange) statusClass = "selected-range";

      cells.push(
        <button
          key={dateISO}
          type="button"
          disabled={isPast || occupied}
          onClick={() => handleDayClick(dateISO)}
          className={`calendar-day ${statusClass}`}
          title={occupied ? "Fecha ocupada" : isPast ? "Fecha pasada" : "Disponible"}
        >
          {day}
        </button>
      );
    }

    return (
      <div className="calendar-month">
        <h4>
          {MONTH_NAMES[month]} {year}
        </h4>
        <div className="calendar-weekdays">
          {WEEK_DAYS.map((wd) => (
            <span key={wd}>{wd}</span>
          ))}
        </div>
        <div className="calendar-days-grid">{cells}</div>
      </div>
    );
  };

  const leftYear = baseDate.getFullYear();
  const leftMonth = baseDate.getMonth();
  const rightDate = new Date(leftYear, leftMonth + 1, 1);

  return (
    <section className="car-availability-section">
      <h3>Fechas disponibles</h3>

      {loading ? (
        <p className="availability-status">Cargando disponibilidad...</p>
      ) : error ? (
        <div className="availability-error-box" role="alert">
          <p>{error}</p>
          <button
            type="button"
            className="availability-retry-btn"
            onClick={fetchOccupiedDates}
          >
            Reintentar
          </button>
        </div>
      ) : (
        <div className="availability-content">
          {/* Calendario doble */}
          <div className="double-calendar-card">
            <div className="double-calendar-nav">
              <button
                type="button"
                onClick={handlePrevMonth}
                aria-label="Mes anterior"
                className="calendar-nav-btn"
              >
                <FaChevronLeft />
              </button>
              <button
                type="button"
                onClick={handleNextMonth}
                aria-label="Mes siguiente"
                className="calendar-nav-btn"
              >
                <FaChevronRight />
              </button>
            </div>

            <div className="double-calendar-months">
              {renderMonth(leftYear, leftMonth)}
              {renderMonth(rightDate.getFullYear(), rightDate.getMonth())}
            </div>

            <div className="calendar-legend">
              <span>
                <i className="legend-dot available" /> Disponible
              </span>
              <span>
                <i className="legend-dot occupied" /> Ocupada
              </span>
              <span>
                <i className="legend-dot selected" /> Tu selección
              </span>
            </div>
          </div>

          {/* Panel lateral para acceder a la sección de reservas */}
          <div className="availability-booking-card">
            <p className="booking-card-title">
              Agregá tus fechas de viaje para obtener precios exactos y reservar.
            </p>

            <div className="booking-selected-dates">
              <div>
                <span>Retiro:</span>
                <strong>{selectedStart || "Seleccioná en el calendario"}</strong>
              </div>
              <div>
                <span>Devolución:</span>
                <strong>{selectedEnd || "Seleccioná en el calendario"}</strong>
              </div>
            </div>

            {selectionWarning && (
              <p className="availability-warning">{selectionWarning}</p>
            )}

            <button
              type="button"
              className="availability-reserve-btn"
              onClick={handleGoToReservation}
            >
              Iniciar reserva
            </button>
          </div>
        </div>
      )}
    </section>
  );
};