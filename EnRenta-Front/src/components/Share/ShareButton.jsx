import { FaShareAlt } from "react-icons/fa";
import "./ShareButton.css";

export const ShareButton = ({ car, onOpenShare, className = "" }) => {
  const handleClick = (e) => {
    e.preventDefault();
    e.stopPropagation();
    onOpenShare?.(car);
  };

  return (
    <button
      type="button"
      className={`share-btn ${className}`.trim()}
      onClick={handleClick}
      aria-label={`Compartir ${car?.carName || "vehículo"}`}
      title="Compartir"
    >
      <FaShareAlt />
    </button>
  );
};