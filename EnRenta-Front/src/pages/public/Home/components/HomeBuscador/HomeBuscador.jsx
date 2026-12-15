import { useState, useEffect, useRef } from "react";
import { carService } from "../../../../../services/carService"; // ajustá ruta según tu estructura
import { CarCard } from "../../../../../components/CarCard/CarCard.jsx";
import "./HomeBuscador.css";

export const HomeBuscador = () => {
  const [query, setQuery] = useState("");
  const [suggestions, setSuggestions] = useState([]);
  const [showSuggestions, setShowSuggestions] = useState(false);

  // Rango de fechas (calendario doble)
  const [startDate, setStartDate] = useState("");
  const [endDate, setEndDate] = useState("");
  const [showCalendar, setShowCalendar] = useState(false);
  const [dateError, setDateError] = useState("");

  // Estados de búsqueda y resultados
  const [results, setResults] = useState([]);
  const [hasSearched, setHasSearched] = useState(false);
  const [loading, setLoading] = useState(false);

  const searchWrapperRef = useRef(null);
  const calendarWrapperRef = useRef(null);

  const today = new Date().toISOString().split("T")[0];

  // Autocompletado con debounce
  useEffect(() => {
    const trimmed = query.trim();
    if (trimmed.length < 2) {
      setSuggestions([]);
      setShowSuggestions(false);
      return;
    }

    const timer = setTimeout(async () => {
      try {
        const data = await carService.getCarSuggestions(trimmed);
        setSuggestions(Array.isArray(data) ? data : []);
        setShowSuggestions(true);
      } catch (err) {
        console.error("Error obteniendo sugerencias:", err);
        setSuggestions([]);
      }
    }, 250);

    return () => clearTimeout(timer);
  }, [query]);

  // Cerrar desplegables al hacer clic fuera
  useEffect(() => {
    const handleClickOutside = (e) => {
      if (searchWrapperRef.current && !searchWrapperRef.current.contains(e.target)) {
        setShowSuggestions(false);
      }
      if (calendarWrapperRef.current && !calendarWrapperRef.current.contains(e.target)) {
        setShowCalendar(false);
      }
    };
    document.addEventListener("mousedown", handleClickOutside);
    return () => document.removeEventListener("mousedown", handleClickOutside);
  }, []);

  const handleSelectSuggestion = (suggestion) => {
    setQuery(suggestion);
    setShowSuggestions(false);
  };

  const handleStartDateChange = (value) => {
    setStartDate(value);
    setDateError("");
    if (endDate && value > endDate) {
      setEndDate("");
    }
  };

  const handleEndDateChange = (value) => {
    if (startDate && value < startDate) {
      setDateError("La fecha de devolución no puede ser anterior al retiro.");
      return;
    }
    setDateError("");
    setEndDate(value);
  };

 const handleSubmit = async (e) => {
    e.preventDefault();

    if ((startDate && !endDate) || (!startDate && endDate)) {
      setDateError("Seleccioná tanto la fecha de retiro como la de devolución.");
      return;
    }

    if (startDate && endDate && endDate < startDate) {
      setDateError("La fecha de devolución no puede ser anterior al retiro.");
      return;
    }

    setShowSuggestions(false);
    setShowCalendar(false);
    setLoading(true);
    setHasSearched(true);

    try {
      const cleanQuery = query.trim();
      const data =
        startDate && endDate
          ? await carService.searchAvailableCars(cleanQuery, startDate, endDate)
          : await carService.searchCars(cleanQuery);

      setResults(Array.isArray(data) ? data : []);
    } catch (error) {
      console.error("Error al buscar vehículos:", error);
      setResults([]);
    } finally {
      setLoading(false);
    }
  };
  const handleClear = () => {
    setQuery("");
    setStartDate("");
    setEndDate("");
    setSuggestions([]);
    setDateError("");
    setHasSearched(false);
    setResults([]);
  };

  return (
    <div className="home-buscador-container">
      {/* Parte 1: Bloque del buscador */}
      <div className="home-buscador-box">
        <div className="home-buscador-header">
          <h1>Encuentrá el auto que buscás</h1>
          <p>
            Buscá por modelo, marca o categoría y elegí las fechas de tu próximo viaje.
          </p>
        </div>

        <form className="home-buscador-bar" onSubmit={handleSubmit}>
          {/* Campo 1: Nombre / Categoría con autocompletado */}
          <div className="home-buscador-field home-buscador-field-query" ref={searchWrapperRef}>
            <label htmlFor="search-car-input">VEHÍCULO O CATEGORÍA</label>
            <input
              id="search-car-input"
              type="text"
              placeholder="Ej: Toyota, Corolla, SUV..."
              value={query}
              onChange={(e) => setQuery(e.target.value)}
              onFocus={() => suggestions.length > 0 && setShowSuggestions(true)}
              autoComplete="off"
            />

            {showSuggestions && suggestions.length > 0 && (
              <ul className="home-buscador-suggestions-dropdown" role="listbox">
                {suggestions.map((item, idx) => (
                  <li
                    key={idx}
                    role="option"
                    onClick={() => handleSelectSuggestion(item)}
                  >
                    {item}
                  </li>
                ))}
              </ul>
            )}
          </div>

          {/* Campo 2: Calendario doble (Retiro / Devolución) */}
          <div className="home-buscador-field home-buscador-field-dates" ref={calendarWrapperRef}>
            <label>FECHAS DE ALQUILER</label>
            <button
              type="button"
              className="home-buscador-date-trigger"
              onClick={() => setShowCalendar((prev) => !prev)}
            >
              <span>{startDate ? `Retiro: ${startDate}` : "Retiro"}</span>
              <span className="home-buscador-date-separator">|</span>
              <span>{endDate ? `Devolución: ${endDate}` : "Devolución"}</span>
            </button>

            {showCalendar && (
              <div className="home-buscador-double-calendar">
                <div className="home-buscador-calendar-column">
                  <label htmlFor="pickup-date">Fecha de retiro</label>
                  <input
                    id="pickup-date"
                    type="date"
                    min={today}
                    value={startDate}
                    onChange={(e) => handleStartDateChange(e.target.value)}
                  />
                </div>
                <div className="home-buscador-calendar-column">
                  <label htmlFor="dropoff-date">Fecha de devolución</label>
                  <input
                    id="dropoff-date"
                    type="date"
                    min={startDate || today}
                    value={endDate}
                    onChange={(e) => handleEndDateChange(e.target.value)}
                  />
                </div>
              </div>
            )}
          </div>

          {/* Botones de acción */}
          <div className="home-buscador-actions">
            <button type="submit" className="home-buscador-search-btn">
              Realizar búsqueda
            </button>
            {hasSearched && (
              <button
                type="button"
                className="home-buscador-clear-btn"
                onClick={handleClear}
              >
                Limpiar
              </button>
            )}
          </div>
        </form>

        {dateError && <p className="home-buscador-error-msg">{dateError}</p>}
      </div>

      {/* Parte 2: Resultados renderizados con la misma estructura de HomeRecommendations */}
      {hasSearched && (
        <div className="home-buscador-results-wrapper">
          <h3>RESULTADOS DE BÚSQUEDA ({results.length})</h3>

          {loading ? (
            <p className="home-buscador-status">Buscando vehículos...</p>
          ) : results.length === 0 ? (
            <p className="home-buscador-status">
              No se encontraron vehículos para tu búsqueda.
            </p>
          ) : (
            <section className="recommendations">
              {results.map((car) => (
                <CarCard
                  key={car.id}
                  car={car}
                />
              ))}
            </section>
          )}
        </div>
      )}
    </div>
  );
};