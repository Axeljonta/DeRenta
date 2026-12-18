import { useState } from "react";
import { userService } from "../../../services/userService";
import "./LoginForm.css";

const EMAIL_REGEX = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

export const LoginForm = ({ onLoginSuccess }) => {
  const [credentials, setCredentials] = useState({
    email: "",
    password: "",
  });

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [fieldErrors, setFieldErrors] = useState({});

  const validateForm = () => {
    const errors = {};
    const email = credentials.email.trim();

    if (!email) {
      errors.email = "El email es obligatorio.";
    } else if (!EMAIL_REGEX.test(email)) {
      errors.email = "Ingresá un correo electrónico válido.";
    }

    if (!credentials.password.trim()) {
      errors.password = "La contraseña es obligatoria.";
    }

    setFieldErrors(errors);
    return Object.keys(errors).length === 0;
  };

  const handleChange = (e) => {
    const { name, value } = e.target;
    setCredentials((prev) => ({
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

    if (!validateForm()) return;

    setLoading(true);
    try {
      const payload = {
        ...credentials,
        email: credentials.email.trim(),
      };
      const data = await userService.loginUser(payload);
      if (onLoginSuccess) {
        onLoginSuccess(data);
      }
    } catch (err) {
      console.error("Error de autenticación:", err);
      setError(
        typeof err === "string"
          ? err
          : "Correo electrónico o contraseña incorrectos. Por favor, verifica tus datos."
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="lf-card">
      <h2 className="lf-title">Iniciar Sesión</h2>

      {error && <div className="lf-alert lf-alert-error">{error}</div>}

      <form onSubmit={handleSubmit} className="lf-form" noValidate>
        <div className="lf-field-group">
          <label htmlFor="email" className="lf-label">Email</label>
          <input
            id="email"
            type="email"
            name="email"
            className={`lf-input ${fieldErrors.email ? "lf-input-error" : ""}`}
            value={credentials.email}
            onChange={handleChange}
          />
          {fieldErrors.email && (
            <span className="lf-field-error">{fieldErrors.email}</span>
          )}
        </div>

        <div className="lf-field-group">
          <label htmlFor="password" className="lf-label">Contraseña</label>
          <input
            id="password"
            type="password"
            name="password"
            className={`lf-input ${fieldErrors.password ? "lf-input-error" : ""}`}
            value={credentials.password}
            onChange={handleChange}
          />
          {fieldErrors.password && (
            <span className="lf-field-error">{fieldErrors.password}</span>
          )}
        </div>

        <button type="submit" className="lf-submit-btn" disabled={loading}>
          {loading ? "Ingresando..." : "Ingresar"}
        </button>
      </form>
    </div>
  );
};