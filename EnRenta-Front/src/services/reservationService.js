// service/reservationService.js
import axios from "axios";

const BASE_URL = import.meta.env.VITE_API_URL || "http://localhost:8080";
const API_URL = `${BASE_URL}/reservations`;

const getAuthConfig = () => {
  const user = JSON.parse(localStorage.getItem("user"));
  const token = user?.token;
  return {
    headers: {
      "Content-Type": "application/json",
      ...(token && { Authorization: `Bearer ${token}` }),
    },
  };
};

export const reservationService = {
  // POST: crear una reserva
  createReservation: async (payload) => {
    try {
      const response = await axios.post(API_URL, payload, getAuthConfig());
      return response.data;
    } catch (error) {
      console.error("Error creating reservation:", error);
      throw new Error(
        error.response?.data?.message ||
          error.response?.data ||
          "No se pudo confirmar la reserva."
      );
    }
  },

  // GET: obtener reservas por usuario
  getUserReservations: async (userId) => {
    try {
      const response = await axios.get(
        `${API_URL}/user/${userId}`,
        getAuthConfig()
      );
      return response.data;
    } catch (error) {
      console.error("Error fetching user reservations:", error);
      throw new Error(
        error.response?.data?.message ||
          error.response?.data ||
          "No se pudieron cargar tus reservas."
      );
    }
  },
  
  // PUT: cancelar una reserva
  cancelReservation: async (reservationId, userId) => {
    try {
      const response = await axios.put(
        `${API_URL}/${reservationId}/cancel`,
        null,
        {
          ...getAuthConfig(),
          params: { userId },
        }
      );
      return response.data;
    } catch (error) {
      console.error("Error canceling reservation:", error);
      throw new Error(
        error.response?.data?.message ||
          error.response?.data ||
          "No se pudo cancelar la reserva."
      );
    }
  },
  // GET: obtener fechas ocupadas de un vehículo
  getReservedDatesByCar: async (carId) => {
    try {
      const response = await axios.get(
        `${API_URL}/car/${carId}`,
        getAuthConfig()
      );
      return response.data;
    } catch (error) {
      console.error("Error fetching reserved dates:", error);
      throw new Error(
        error.response?.data?.message ||
          error.response?.data ||
          "No se pudieron cargar las fechas ocupadas."
      );
    }
  },
};

