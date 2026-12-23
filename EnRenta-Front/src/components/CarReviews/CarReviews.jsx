import { useCallback, useEffect, useState } from "react";
import { FaStar } from "react-icons/fa";
import { reviewService } from "../../services/reviewService"; // ajustá la ruta según tu carpeta
import "./CarReviews.css";

export const CarReviews = ({ carId, user }) => {
  const [summary, setSummary] = useState({
    averageRating: 0,
    totalReviews: 0,
    reviews: [],
  });
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  // Estado del formulario
  const [rating, setRating] = useState(0);
  const [hoverRating, setHoverRating] = useState(0);
  const [comment, setComment] = useState("");
  const [submitting, setSubmitting] = useState(false);
  const [feedback, setFeedback] = useState({ type: "", message: "" });

  const isUserRole = user?.role === "USER";

  const fetchReviews = useCallback(async () => {
    if (!carId) return;
    setLoading(true);
    setError("");
    try {
      const data = await reviewService.getByCar(carId);
      setSummary({
        averageRating: data?.averageRating ?? 0,
        totalReviews: data?.totalReviews ?? 0,
        reviews: Array.isArray(data?.reviews) ? data.reviews : [],
      });
    } catch (err) {
      console.error("Error al cargar reseñas:", err);
      setError("No se pudieron cargar las valoraciones en este momento.");
    } finally {
      setLoading(false);
    }
  }, [carId]);

  useEffect(() => {
    fetchReviews();
  }, [fetchReviews]);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (rating < 1 || rating > 5) {
      setFeedback({
        type: "error",
        message: "Seleccioná una puntuación de 1 a 5 estrellas.",
      });
      return;
    }

    setSubmitting(true);
    setFeedback({ type: "", message: "" });

    try {
      await reviewService.createOrUpdate({
        carId,
        userId: user.id,
        rating,
        comment: comment.trim(),
      });

      setFeedback({
        type: "success",
        message: "¡Gracias por tu valoración!",
      });
      setRating(0);
      setComment("");
      await fetchReviews();
    } catch (err) {
      console.error("Error al guardar reseña:", err);
      setFeedback({
        type: "error",
        message:
          err.response?.data?.message ||
          err.response?.data ||
          "No se pudo guardar tu reseña.",
      });
    } finally {
      setSubmitting(false);
    }
  };

  const renderStars = (value) => (
    <div className="review-stars-static" aria-label={`${value} de 5 estrellas`}>
      {[1, 2, 3, 4, 5].map((star) => (
        <FaStar
          key={star}
          className={star <= Math.round(value) ? "star-filled" : "star-empty"}
        />
      ))}
    </div>
  );

  const formatDate = (isoDate) => {
    if (!isoDate) return "";
    return new Date(isoDate).toLocaleDateString("es-AR", {
      day: "2-digit",
      month: "short",
      year: "numeric",
    });
  };

  return (
    <section className="car-reviews-section">
      <div className="car-reviews-header">
        <h3>Valoraciones y reseñas</h3>
        <div className="car-reviews-summary">
          <span className="summary-score">
            {summary.averageRating.toFixed(1)}
          </span>
          {renderStars(summary.averageRating)}
          <span className="summary-count">
            ({summary.totalReviews}{" "}
            {summary.totalReviews === 1 ? "reseña" : "reseñas"})
          </span>
        </div>
      </div>

      {/* Formulario solo visible para usuarios con rol USER */}
      {isUserRole ? (
        <form className="car-review-form" onSubmit={handleSubmit}>
          <h4>Dejá tu puntuación</h4>

          <div className="review-stars-input">
            {[1, 2, 3, 4, 5].map((star) => (
              <button
                key={star}
                type="button"
                className="star-btn"
                onClick={() => setRating(star)}
                onMouseEnter={() => setHoverRating(star)}
                onMouseLeave={() => setHoverRating(0)}
                aria-label={`Calificar con ${star} estrellas`}
              >
                <FaStar
                  className={
                    star <= (hoverRating || rating)
                      ? "star-filled"
                      : "star-empty"
                  }
                />
              </button>
            ))}
            {rating > 0 && <span className="rating-label">{rating}/5</span>}
          </div>

          <textarea
            rows="3"
            placeholder="Contanos tu experiencia con este vehículo (opcional)..."
            value={comment}
            onChange={(e) => setComment(e.target.value)}
            maxLength={1000}
          />

          {feedback.message && (
            <p className={`review-feedback ${feedback.type}`}>
              {feedback.message}
            </p>
          )}

          <button
            type="submit"
            className="review-submit-btn"
            disabled={submitting || rating === 0}
          >
            {submitting ? "Guardando..." : "Publicar reseña"}
          </button>
        </form>
      ) : !user ? (
        <p className="review-auth-hint">
          Iniciá sesión como usuario para dejar una puntuación y comentario.
        </p>
      ) : null}

      {/* Listado de reseñas */}
      {loading ? (
        <p className="reviews-status">Cargando valoraciones...</p>
      ) : error ? (
        <p className="review-feedback error">{error}</p>
      ) : summary.reviews.length === 0 ? (
        <p className="reviews-status">
          Todavía no hay reseñas para este vehículo.
        </p>
      ) : (
        <div className="reviews-list">
          {summary.reviews.map((review) => (
            <article key={review.id} className="review-card">
              <div className="review-card-top">
                <div>
                  <strong>{review.userName}</strong>
                  <span className="review-date">
                    {formatDate(review.createdAt)}
                  </span>
                </div>
                {renderStars(review.rating)}
              </div>
              {review.comment && (
                <p className="review-comment">{review.comment}</p>
              )}
            </article>
          ))}
        </div>
      )}
    </section>
  );
};