import { useEffect, useState } from "react";
import { categoryService } from "../../../services/categoryService";
import "./Categories.css";

const initialForm = {
  name: "",
  description: "",
  imageUrl: "",
};

const isValidUrl = (value) => {
  try {
    const parsed = new URL(value);
    return parsed.protocol === "http:" || parsed.protocol === "https:";
  } catch {
    return false;
  }
};

const Categories = () => {
  const [categories, setCategories] = useState([]);
  const [form, setForm] = useState(initialForm);
  const [editingCategory, setEditingCategory] = useState(null);
  const [loading, setLoading] = useState(false);
  const [fieldErrors, setFieldErrors] = useState({});
  const [error, setError] = useState(null);
  const [successMessage, setSuccessMessage] = useState(null);

  const loadCategories = async () => {
    try {
      const data = await categoryService.getAllCategories();
      setCategories(Array.isArray(data) ? data : []);
      setError(null);
    } catch (err) {
      console.error("Error al cargar categorías:", err);
      setError("Error al cargar las categorías.");
    }
  };

  useEffect(() => {
    loadCategories();
  }, []);

  const validateForm = () => {
    const errors = {};
    const name = form.name.trim();
    const imageUrl = form.imageUrl.trim();

    if (!name) {
      errors.name = "El título es obligatorio.";
    } else if (name.length < 2) {
      errors.name = "Debe tener al menos 2 caracteres.";
    }

    if (imageUrl && !isValidUrl(imageUrl)) {
      errors.imageUrl = "Ingresá una URL válida (http:// o https://).";
    }

    setFieldErrors(errors);
    return Object.keys(errors).length === 0;
  };

  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm((prev) => ({
      ...prev,
      [name]: value,
    }));

    if (fieldErrors[name]) {
      setFieldErrors((prev) => ({ ...prev, [name]: "" }));
    }
    if (error) setError(null);
    if (successMessage) setSuccessMessage(null);
  };

  const handleEditClick = (category) => {
    setEditingCategory(category);
    setForm({
      name: category.name || "",
      description: category.description || "",
      imageUrl: category.imageUrl || "",
    });
    setFieldErrors({});
    setError(null);
    setSuccessMessage(null);
  };

  const handleCancelEdit = () => {
    setEditingCategory(null);
    setForm(initialForm);
    setFieldErrors({});
  };

  const handleDeleteClick = async (category) => {
    const confirmed = window.confirm(
      `¿Seguro que querés eliminar la categoría "${category.name}"?`
    );
    if (!confirmed) return;

    setError(null);
    setSuccessMessage(null);

    try {
      setLoading(true);
      await categoryService.deleteCategory(category.id);
      setCategories((prev) => prev.filter((item) => item.id !== category.id));

      if (editingCategory?.id === category.id) {
        handleCancelEdit();
      }

      setSuccessMessage("Categoría eliminada correctamente.");
    } catch (err) {
      console.error("Error al eliminar categoría:", err);
      setError(
        typeof err === "string"
          ? err
          : "Error al eliminar la categoría (verificá si tiene autos asociados)."
      );
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError(null);
    setSuccessMessage(null);

    if (!validateForm()) return;

    const payload = {
      name: form.name.trim(),
      description: form.description.trim() || null,
      imageUrl: form.imageUrl.trim() || null,
    };

    try {
      setLoading(true);

      if (editingCategory) {
        const updated = await categoryService.updateCategory(
          editingCategory.id,
          payload
        );
        const updatedItem = updated?.id
          ? updated
          : { ...editingCategory, ...payload };

        setCategories((prev) =>
          prev.map((item) =>
            item.id === editingCategory.id ? updatedItem : item
          )
        );
        handleCancelEdit();
        setSuccessMessage("Categoría actualizada correctamente.");
      } else {
        const created = await categoryService.createCategory(payload);
        if (created?.id) {
          setCategories((prev) => [...prev, created]);
        } else {
          await loadCategories();
        }
        setForm(initialForm);
        setFieldErrors({});
        setSuccessMessage("Categoría creada correctamente.");
      }
    } catch (err) {
      console.error("Error al guardar categoría:", err);
      setError(
        typeof err === "string" ? err : "Error al guardar la categoría."
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div>
      <div className="admin-list-container isVisible">
        <div className="admin-list-header">
          <h2>{editingCategory ? "Editar Categoría" : "Agregar Categoría"}</h2>
        </div>

        <div className="admin-list-content">
          {error && (
            <p className="category-message category-message-error">{error}</p>
          )}
          {successMessage && (
            <p className="category-message category-message-success">
              {successMessage}
            </p>
          )}

          <form onSubmit={handleSubmit} className="admin-list-form" noValidate>
            <div>
              <label htmlFor="name">Título</label>
              <input
                id="name"
                name="name"
                type="text"
                className={fieldErrors.name ? "category-input-error" : ""}
                value={form.name}
                onChange={handleChange}
                placeholder="Ej: DEPORTIVO"
              />
              {fieldErrors.name && (
                <span className="category-field-error">{fieldErrors.name}</span>
              )}
            </div>

            <div>
              <label htmlFor="description">Descripción</label>
              <input
                id="description"
                name="description"
                type="text"
                value={form.description}
                onChange={handleChange}
                placeholder="Descripción de la categoría"
              />
            </div>

            <div>
              <label htmlFor="imageUrl">Imagen representativa</label>
              <input
                id="imageUrl"
                name="imageUrl"
                type="text"
                className={fieldErrors.imageUrl ? "category-input-error" : ""}
                value={form.imageUrl}
                onChange={handleChange}
                placeholder="https://example.com/imagen.jpg"
              />
              {fieldErrors.imageUrl && (
                <span className="category-field-error">
                  {fieldErrors.imageUrl}
                </span>
              )}
            </div>

            <div className="admin-list-form-actions">
              <button
                type="submit"
                className="btn btn-primary"
                disabled={loading}
              >
                {loading
                  ? "Guardando..."
                  : editingCategory
                  ? "Guardar cambios"
                  : "Agregar categoría"}
              </button>

              {editingCategory && (
                <button
                  type="button"
                  className="btn btn-secondary"
                  onClick={handleCancelEdit}
                  disabled={loading}
                >
                  Cancelar
                </button>
              )}
            </div>
          </form>

          <table className="admin-list-table">
            <thead className="admin-list-table-header">
              <tr>
                <th>Id</th>
                <th>Título</th>
                <th>Descripción</th>
                <th>Imagen</th>
                <th>Acciones</th>
              </tr>
            </thead>
            <tbody className="admin-list-table-body">
              {categories.map((category) => (
                <tr key={category.id} className="admin-list-table-row">
                  <td>{category.id}</td>
                  <td>{category.name}</td>
                  <td
                    className="col-description"
                    title={category.description || "Sin descripción"}
                  >
                    {category.description || "Sin descripción"}
                  </td>
                  <td>
                    {category.imageUrl ? (
                      <img
                        src={category.imageUrl}
                        alt={category.name}
                        className="admin-table-img"
                      />
                    ) : (
                      "Sin imagen"
                    )}
                  </td>
                  <td>
                    <button
                      type="button"
                      className="btn btn-primary"
                      onClick={() => handleEditClick(category)}
                      disabled={loading}
                    >
                      Editar
                    </button>
                    <button
                      type="button"
                      className="btn btn-danger"
                      onClick={() => handleDeleteClick(category)}
                      disabled={loading}
                    >
                      Eliminar
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      <div className="mobile-message">
        <p>Esta función no está disponible en modo móvil.</p>
      </div>
    </div>
  );
};

export default Categories;