import axios from "axios";

const BASE_URL = import.meta.env.VITE_API_URL || "http://localhost:8080";
const API_URL = `${BASE_URL}/users`;

const config = {
  headers: {
    "Content-Type": "application/json",
  },
};

export async function getUserFavorites(userId) {
  const response = await axios.get(`${API_URL}/${userId}/favorites`, config);
  return response.data;
}

export async function toggleUserFavorite(userId, carId) {
  const response = await axios.post(
    `${API_URL}/${userId}/favorites/${carId}/toggle`,
    {},
    config
  );
  return response.data;
}

export async function removeUserFavorite(userId, carId) {
  await axios.delete(`${API_URL}/${userId}/favorites/${carId}`, config);
}