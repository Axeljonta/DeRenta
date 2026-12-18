import React, { useState } from "react";
import { userService } from "../../../services/userService";
import "./RegisterForm.css";

const EMAIL_REGEX = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

export const RegisterForm = () => {
  const [formData, setFormData] = useState({
    firstName: "",
    lastName: "",
    email: "",
    password: "",
  });

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [fieldErrors, setFieldErrors] = useState({});
  const [success, setSuccess] = useState(false);

  const [registeredEmail, setRegisteredEmail] = useState("");
  const [resendLoading, setResendLoading] = useState(false);
  const [resendMessage, setResendMessage] = useState(null);

  const validateForm = () => {
    const errors = {};
    const firstName = formData.firstName.trim();
    const lastName = formData.lastName.trim();
    const email = formData.email.trim();
    const password = formData.password;

    if (!firstName) {
      errors.firstName = "El nombre es obligatorio.";
    } else if (firstName.length < 2) {
      errors.firstName = "Debe tener al menos 2 caracteres.";
    }

    if (!lastName) {
      errors.lastName = "El apellido es obligatorio.";
    } else if (lastName.length < 2) {
      errors.lastName = "Debe tener al menos 2 caracteres.";
    }

    if (!email) {
      errors.email = "El email es obligatorio.";
    } else if (!EMAIL_REGEX.test(email)) {
      errors.email = "Ingresá un correo electrónico válido.";
    }

    if (!password) {
      errors.password = "La contraseña es obligatoria.";
    } else if (password.length < 6) {
      errors.password = "Debe tener al menos 6 caracteres.";
    }

    setFieldErrors(errors);
    return Object.keys(errors).length === 0;
  };

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));

    if (fieldErrors[name]) {
      setFieldErrors((prev) => ({ ...prev, [name]: "" }));
    }
    if (error) setError(null);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError(null);
    setSuccess(false);
    setResendMessage(null);

    if (!validateForm()) return;

    setLoading(true);
    try {
      const payload = {
        ...formData,
        firstName: formData.firstName.trim(),
        lastName: formData.lastName.trim(),
        email: formData.email.trim(),
      };
      await userService.registerUser(payload);
      setRegisteredEmail(payload.email);
      setSuccess(true);
      setFormData({ firstName: "", lastName: "", email: "", password: "" });
      setFieldErrors({});
    } catch (err) {
      console.error("Error al registrar usuario:", err);
      setError(
        typeof err === "string"
          ? err
          : err.message || "Error al registrar la cuenta"
      );
    } finally {
      setLoading(false);
    }
  };

  const handleResend = async () => {
    setResendLoading(true);
    setResendMessage(null);
    try {
      await userService.resendConfirmation(registeredEmail);
      setResendMessage("¡Correo reenviado con éxito!");
    } catch (err) {
      setResendMessage("No se pudo reenviar. Inténtalo de nuevo.");
    } finally {
      setResendLoading(false);
    }
  };

  return (
    <div className="rf-card">
      <h2 className="rf-title">Crear Cuenta</h2>

      {success ? (
        <div className="rf-success-box">
          <div className="rf-alert rf-alert-success rf-success-alert">
            ¡Usuario registrado con éxito! Te enviamos un correo de confirmación.
          </div>

          <button
            type="button"
            onClick={handleResend}
            className="rf-submit-btn rf-resend-btn"
            disabled={resendLoading}
          >
            {resendLoading ? "Enviando..." : "¿No llegó? Reenviar correo"}
          </button>

          {resendMessage && <p className="rf-resend-message">{resendMessage}</p>}
        </div>
      ) : (
        <>
          {error && <div className="rf-alert rf-alert-error">{error}</div>}

          <form onSubmit={handleSubmit} className="rf-form" noValidate>
            <div className="rf-field-group">
              <label htmlFor="firstName" className="rf-label">Nombre</label>
              <input
                id="firstName"
                type="text"
                name="firstName"
                className={`rf-input ${fieldErrors.firstName ? "rf-input-error" : ""}`}
                value={formData.firstName}
                onChange={handleChange}
              />
              {fieldErrors.firstName && (
                <span className="rf-field-error">{fieldErrors.firstName}</span>
              )}
            </div>

            <div className="rf-field-group">
              <label htmlFor="lastName" className="rf-label">Apellido</label>
              <input
                id="lastName"
                type="text"
                name="lastName"
                className={`rf-input ${fieldErrors.lastName ? "rf-input-error" : ""}`}
                value={formData.lastName}
                onChange={handleChange}
              />
              {fieldErrors.lastName && (
                <span className="rf-field-error">{fieldErrors.lastName}</span>
              )}
            </div>

            <div className="rf-field-group">
              <label htmlFor="email" className="rf-label">Email</label>
              <input
                id="email"
                type="email"
                name="email"
                className={`rf-input ${fieldErrors.email ? "rf-input-error" : ""}`}
                value={formData.email}
                onChange={handleChange}
              />
              {fieldErrors.email && (
                <span className="rf-field-error">{fieldErrors.email}</span>
              )}
            </div>

            <div className="rf-field-group">
              <label htmlFor="password" className="rf-label">Contraseña</label>
              <input
                id="password"
                type="password"
                name="password"
                className={`rf-input ${fieldErrors.password ? "rf-input-error" : ""}`}
                value={formData.password}
                onChange={handleChange}
              />
              {fieldErrors.password && (
                <span className="rf-field-error">{fieldErrors.password}</span>
              )}
            </div>

            <button type="submit" className="rf-submit-btn" disabled={loading}>
              {loading ? "Registrando..." : "Registrarse"}
            </button>
          </form>
        </>
      )}
    </div>
  );
};