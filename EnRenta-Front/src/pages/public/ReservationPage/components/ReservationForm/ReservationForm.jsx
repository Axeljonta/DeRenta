import "./ReservationForm.css";

export const ReservationForm = ({
  user,
  startDate,
  endDate,
  city,
  notes,
  todayISO,
  dateError,
  isDateRangeValid,
  submitting = false,
  onStartDateChange,
  onEndDateChange,
  onCityChange,
  onNotesChange,
  onSubmit,
}) => {
  return (
    <form className="reservation-form-column" onSubmit={onSubmit}>
      <div className="reservation-card">
        <h2>Tus datos</h2>
        <div className="reservation-form-row">
          <label>
            Nombre
            <input type="text" value={user?.firstName || ""} disabled />
          </label>
          <label>
            Apellido
            <input type="text" value={user?.lastName || ""} disabled />
          </label>
        </div>

        <div className="reservation-form-row">
          <label>
            Correo electrónico
            <input type="email" value={user?.email || ""} disabled />
          </label>
          <label>
            Ciudad (opcional)
            <input
              type="text"
              placeholder="Ej. Buenos Aires"
              value={city}
              onChange={(e) => onCityChange(e.target.value)}
            />
          </label>
        </div>

        <label className="reservation-full-field">
          Comentarios o horario estimado de retiro (opcional)
          <textarea
            rows="3"
            placeholder="Agregá información adicional para tu reserva..."
            value={notes}
            onChange={(e) => onNotesChange(e.target.value)}
          />
        </label>
      </div>

      <div className="reservation-card">
        <h2>Período de reserva</h2>
        <div className="reservation-form-row">
          <label>
            Fecha de retiro
            <input
              type="date"
              min={todayISO}
              value={startDate}
              onChange={(e) => onStartDateChange(e.target.value)}
              required
            />
          </label>
          <label>
            Fecha de devolución
            <input
              type="date"
              min={startDate || todayISO}
              value={endDate}
              onChange={(e) => onEndDateChange(e.target.value)}
              required
            />
          </label>
        </div>

        {dateError && <p className="reservation-error">{dateError}</p>}
      </div>

      <button
        type="submit"
        className="reservation-submit-btn"
        disabled={!isDateRangeValid}
      >
        Confirmar reserva
      </button>
    </form>
  );
};