import React, { useState, useEffect } from 'react';
import { featureService } from '../../../services/featureService.js';
import * as FaIcons from 'react-icons/fa6';
import "./FeatureAdmin.css";

const FeatureAdmin = () => {
  const [features, setFeatures] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [formError, setFormError] = useState('');
  const [fieldErrors, setFieldErrors] = useState({});

  const [editingId, setEditingId] = useState(null);
  const [newFeature, setNewFeature] = useState({
    featureName: '',
    featureIcon: ''
  });

  useEffect(() => {
    loadFeatures();
  }, []);

  const loadFeatures = async () => {
    try {
      setLoading(true);
      const data = await featureService.getAll();
      setFeatures(data);
      setError(null);
    } catch (err) {
      setError('Error al cargar las características.');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const validateForm = () => {
    const errors = {};
    const name = newFeature.featureName.trim();
    const icon = newFeature.featureIcon.trim();

    if (!name) {
      errors.featureName = 'El nombre es obligatorio.';
    } else if (name.length < 2) {
      errors.featureName = 'Debe tener al menos 2 caracteres.';
    }

    if (!icon) {
      errors.featureIcon = 'El ícono es obligatorio.';
    } else if (!FaIcons[icon]) {
      errors.featureIcon = 'Ícono no encontrado en react-icons/fa6 (ej: FaWifi, FaSnowflake).';
    }

    setFieldErrors(errors);
    return Object.keys(errors).length === 0;
  };

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setNewFeature((prev) => ({
      ...prev,
      [name]: value
    }));

    if (fieldErrors[name]) {
      setFieldErrors((prev) => ({ ...prev, [name]: '' }));
    }
    if (formError) setFormError('');
  };

  const handleEdit = (item) => {
    setEditingId(item.id);
    setNewFeature({
      featureName: item.featureName,
      featureIcon: item.featureIcon
    });
    setFieldErrors({});
    setFormError('');
  };

  const handleCancelEdit = () => {
    setEditingId(null);
    setNewFeature({ featureName: '', featureIcon: '' });
    setFieldErrors({});
    setFormError('');
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setFormError('');

    if (!validateForm()) return;

    const payload = {
      featureName: newFeature.featureName.trim(),
      featureIcon: newFeature.featureIcon.trim()
    };

    try {
      if (editingId) {
        await featureService.update(editingId, payload);
      } else {
        await featureService.create(payload);
      }
      handleCancelEdit();
      loadFeatures();
    } catch (err) {
      const serverMsg =
        typeof err.response?.data === 'string'
          ? err.response.data
          : err.response?.data?.message || 'Error al guardar la característica.';
      setFormError(serverMsg);
      console.error(err);
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm('¿Seguro que querés eliminar esta característica?')) return;

    try {
      await featureService.delete(id);
      if (editingId === id) handleCancelEdit();
      setError(null);
      loadFeatures();
    } catch (err) {
      setError('No se pudo eliminar la característica.');
      console.error(err);
    }
  };

  const renderIcon = (iconName) => {
    const IconComponent = FaIcons[iconName];
    return IconComponent
      ? <IconComponent className="feature-icon-preview" />
      : <FaIcons.FaCircleQuestion className="feature-icon-preview" />;
  };

  return (
    <div className="feature-admin-container isVisible">
      <div className="feature-admin-header">
        <h2>Gestión de Características de Vehículos</h2>
      </div>

      <div className="feature-admin-content">
        <form onSubmit={handleSubmit} className="feature-admin-form" noValidate>
          <div className="feature-form-group">
            <input
              type="text"
              name="featureName"
              className={`feature-form-input ${fieldErrors.featureName ? 'feature-form-input-error' : ''}`}
              placeholder="Nombre (ej. Aire Acondicionado)"
              value={newFeature.featureName}
              onChange={handleInputChange}
            />
            {fieldErrors.featureName && (
              <span className="feature-field-error">{fieldErrors.featureName}</span>
            )}
          </div>

          <div className="feature-form-group">
            <input
              type="text"
              name="featureIcon"
              className={`feature-form-input ${fieldErrors.featureIcon ? 'feature-form-input-error' : ''}`}
              placeholder="react-icons/fa6 (ej: FaSnowflake, FaWifi, FaCar, FaLock)."
              value={newFeature.featureIcon}
              onChange={handleInputChange}
            />
            {fieldErrors.featureIcon && (
              <span className="feature-field-error">{fieldErrors.featureIcon}</span>
            )}
          </div>

          <button type="submit" className="btn btn-primary">
            {editingId ? 'Guardar cambios' : 'Agregar'}
          </button>

          {editingId && (
            <button
              type="button"
              className="btn btn-secondary"
              onClick={handleCancelEdit}
            >
              Cancelar
            </button>
          )}
        </form>

        {formError && <p className="feature-message feature-message-error">{formError}</p>}
        {loading && <p className="feature-message">Cargando características...</p>}
        {error && <p className="feature-message feature-message-error">{error}</p>}

        {!loading && (
          <table className="feature-admin-table">
            <thead className="feature-admin-table-header">
              <tr>
                <th>Id</th>
                <th>Nombre</th>
                <th>Ícono</th>
                <th>Acciones</th>
              </tr>
            </thead>
            <tbody className="feature-admin-table-body">
              {features.map((item) => (
                <tr key={item.id} className="feature-admin-table-row">
                  <td>{item.id}</td>
                  <td>{item.featureName}</td>
                  <td>
                    <span className="feature-icon-wrapper">
                      {renderIcon(item.featureIcon)}
                    </span>
                  </td>
                  <td className="feature-actions-cell">
                    <button
                      type="button"
                      onClick={() => handleEdit(item)}
                      className="btn btn-secondary"
                      title="Editar"
                      aria-label={`Editar ${item.featureName}`}
                    >
                      <FaIcons.FaPencil />
                    </button>
                    <button
                      type="button"
                      onClick={() => handleDelete(item.id)}
                      className="btn btn-danger"
                      title="Eliminar"
                      aria-label={`Eliminar ${item.featureName}`}
                    >
                      <FaIcons.FaTrash />
                    </button>
                  </td>
                </tr>
              ))}
              {features.length === 0 && (
                <tr>
                  <td colSpan="4" className="feature-empty-row">
                    No hay características cargadas aún.
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
};

export default FeatureAdmin;