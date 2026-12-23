import { FaWhatsapp } from "react-icons/fa";
import "./WhatsAppButton.css";

const WHATSAPP_NUMBER = import.meta.env.VITE_WHATSAPP_NUMBER || "5491112345678";
const DEFAULT_MESSAGE = "Hola! Quiero hacer una consulta sobre el alquiler de vehículos.";

export const WhatsAppButton = () => {
  const encodedMessage = encodeURIComponent(DEFAULT_MESSAGE);
  const whatsappUrl = `https://wa.me/${WHATSAPP_NUMBER}?text=${encodedMessage}`;

  return (
    <a
      href={whatsappUrl}
      target="_blank"
      rel="noopener noreferrer"
      className="whatsapp-float-btn"
      aria-label="Chatear por WhatsApp"
      title="¿Necesitás ayuda? Chateá con nosotros por WhatsApp"
    >
      <FaWhatsapp className="whatsapp-float-icon" />
    </a>
  );
};