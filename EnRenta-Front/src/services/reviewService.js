import axios from "axios";

const BASE_URL = import.meta.env.VITE_API_URL || "http://localhost:8080";
const API_URL = `${BASE_URL}/reviews`;

export const reviewService = {
  // Obtener resumen (promedio, total y lista) de reseñas por vehículo
  getByCar: async (carId) => {
    const response = await axios.get(`${API_URL}/car/${carId}`);
    return response.data;
  },

  // Crear o actualizar una reseña
  createOrUpdate: async (reviewData) => {
    const response = await axios.post(API_URL, reviewData);
    return response.data;
  },
};