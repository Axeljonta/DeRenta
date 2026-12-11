import { useEffect, useState } from "react";
import { FaFacebook, FaInstagram, FaTimes, FaCopy, FaCheck } from "react-icons/fa";
import { FaXTwitter } from "react-icons/fa6";
import "./ShareModal.css";

const NETWORKS = [
  { id: "facebook", label: "Facebook", icon: FaFacebook },
  { id: "twitter", label: "X / Twitter", icon: FaXTwitter },
  { id: "instagram", label: "Instagram", icon: FaInstagram }
];

export const ShareModal = ({ car, isOpen, onClose }) => {
  const [selectedNetwork, setSelectedNetwork] = useState("facebook");
  const [message, setMessage] = useState("");
  const [copied, setCopied] = useState(false);

  const shareUrl = car
    ? `${window.location.origin}/cars/${car.id}`
    : window.location.origin;

  useEffect(() => {
    if (isOpen && car) {
      setMessage(`¡Mirá este ${car.carName} disponible en el sitio!`);
      setSelectedNetwork("facebook");
      setCopied(false);
    }
  }, [isOpen, car]);

  useEffect(() => {
    if (!isOpen) return;

    const handleKeyDown = (e) => {
      if (e.key === "Escape") {
        onClose?.();
      }
    };

    window.addEventListener("keydown", handleKeyDown);
    return () => window.removeEventListener("keydown", handleKeyDown);
  }, [isOpen, onClose]);

  if (!isOpen || !car) return null;

  const shortDescription = car.carDescription
    ? car.carDescription.length > 120
      ? `${car.carDescription.slice(0, 120).trim()}...`
      : car.carDescription
    : "Vehículo disponible para alquiler.";

  const handleCopyLink = async () => {
    try {
      await navigator.clipboard.writeText(`${message} ${shareUrl}`.trim());
      setCopied(true);
      setTimeout(() => setCopied(false), 2000);
    } catch (err) {
      console.error("Error al copiar enlace:", err);
    }
  };

  const handleShareSubmit = async (e) => {
    e.preventDefault();

    const encodedUrl = encodeURIComponent(shareUrl);
    const encodedText = encodeURIComponent(message.trim());

    if (selectedNetwork === "facebook") {
      window.open(
        `https://www.facebook.com/sharer/sharer.php?u=${encodedUrl}&quote=${encodedText}`,
        "_blank",
        "noopener,noreferrer"
      );
      return;
    }

    if (selectedNetwork === "twitter") {
      window.open(
        `https://twitter.com/intent/tweet?text=${encodedText}&url=${encodedUrl}`,
        "_blank",
        "noopener,noreferrer"
      );
      return;
    }

    if (selectedNetwork === "instagram") {
      try {
        await navigator.clipboard.writeText(`${message.trim()} ${shareUrl}`.trim());
        setCopied(true);
        setTimeout(() => setCopied(false), 2500);
      } catch (err) {
        console.error("No se pudo copiar para Instagram:", err);
      }
      window.open("https://www.instagram.com/", "_blank", "noopener,noreferrer");
    }
  };

  return (
    <div className="share-modal-backdrop" onClick={onClose}>
      <div
        className="share-modal"
        role="dialog"
        aria-modal="true"
        aria-labelledby="share-modal-title"
        onClick={(e) => e.stopPropagation()}
      >
        <div className="share-modal-header">
          <h3 id="share-modal-title">Compartir vehículo</h3>
          <button
            type="button"
            className="share-modal-close"
            onClick={onClose}
            aria-label="Cerrar ventana"
          >
            <FaTimes />
          </button>
        </div>

        <div className="share-modal-preview">
          <img src={car.mainImageUrl} alt={car.carName} />
          <div className="share-modal-preview-info">
            <h4>{car.carName}</h4>
            <p>{shortDescription}</p>
            <div className="share-modal-link-box">
              <span className="share-modal-url">{shareUrl}</span>
              <button
                type="button"
                className="share-modal-copy-btn"
                onClick={handleCopyLink}
              >
                {copied ? <FaCheck /> : <FaCopy />}
                <span>{copied ? "Copiado" : "Copiar"}</span>
              </button>
            </div>
          </div>
        </div>

        <form onSubmit={handleShareSubmit} className="share-modal-form">
          <div className="share-modal-networks">
            <span>Elegí una red social</span>
            <div className="share-modal-network-list">
              {NETWORKS.map(({ id, label, icon: Icon }) => (
                <button
                  key={id}
                  type="button"
                  className={`share-network-btn ${
                    selectedNetwork === id ? "is-selected" : ""
                  }`}
                  onClick={() => setSelectedNetwork(id)}
                >
                  <Icon />
                  <span>{label}</span>
                </button>
              ))}
            </div>
          </div>

          <div className="share-modal-field">
            <label htmlFor="share-custom-message">Mensaje personalizado</label>
            <textarea
              id="share-custom-message"
              rows={3}
              value={message}
              onChange={(e) => setMessage(e.target.value)}
              placeholder="Escribí un mensaje para acompañar el enlace..."
            />
          </div>

          <div className="share-modal-footer">
            <button
              type="button"
              className="share-modal-cancel-btn"
              onClick={onClose}
            >
              Cancelar
            </button>
            <button type="submit" className="share-modal-submit-btn">
              Compartir
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};