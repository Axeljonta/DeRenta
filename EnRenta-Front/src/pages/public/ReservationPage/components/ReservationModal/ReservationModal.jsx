import { FaCheckCircle, FaExclamationTriangle } from "react-icons/fa";
import "./ReservationModal.css";

export const ReservationModal = ({
  isOpen,
  type = "success", // "success" | "error"
  title,
  message,
  confirmText = "Aceptar",
  onConfirm,
  onClose,
}) => {
  if (!isOpen) return null;

  const isSuccess = type === "success";

  return (
    <div className="reservation-modal-overlay" role="dialog" aria-modal="true">
      <div className={`reservation-modal-card ${isSuccess ? "success" : "error"}`}>
        <div className="reservation-modal-icon">
          {isSuccess ? <FaCheckCircle /> : <FaExclamationTriangle />}
        </div>

        <h2>{title}</h2>
        <p>{message}</p>

        <div className="reservation-modal-actions">
          <button
            type="button"
            className="reservation-modal-btn"
            onClick={isSuccess ? onConfirm : onClose}
          >
            {confirmText}
          </button>
        </div>
      </div>
    </div>
  );
};