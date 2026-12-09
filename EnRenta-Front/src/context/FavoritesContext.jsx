import { createContext, useCallback, useContext, useEffect, useMemo, useState } from "react";
import { getUserFavorites, removeUserFavorite, toggleUserFavorite} from "../services/favoriteService";

const FavoritesContext = createContext(null);

export function FavoritesProvider({ user, children }) {
  const [favorites, setFavorites] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const userId = user?.id ?? null;

  const loadFavorites = useCallback(async () => {
    if (!userId) {
      setFavorites([]);
      setError(null);
      return;
    }

    setLoading(true);
    setError(null);
    try {
      const data = await getUserFavorites(userId);
      setFavorites(Array.isArray(data) ? data : []);
    } catch (err) {
      setError(err.message || "Error al obtener favoritos");
    } finally {
      setLoading(false);
    }
  }, [userId]);

  useEffect(() => {
    loadFavorites();
  }, [loadFavorites]);

  const favoriteIds = useMemo(() => {
    return new Set(favorites.map((car) => car.id));
  }, [favorites]);

  const isFavorite = useCallback((carId) => favoriteIds.has(carId), [favoriteIds]);

  const toggleFavorite = useCallback(
    async (car) => {
      if (!userId) {
        return { requiresAuth: true };
      }

      const carId = typeof car === "object" ? car.id : car;
      const alreadyFav = favoriteIds.has(carId);

      // Actualización optimista para respuesta inmediata en la UI
      setFavorites((prev) =>
        alreadyFav
          ? prev.filter((item) => item.id !== carId)
          : typeof car === "object"
          ? [car, ...prev]
          : prev
      );

      try {
        const result = await toggleUserFavorite(userId, carId);
        // Si se agregó y solo teníamos el id o queremos tener el objeto completo actualizado:
        if (result?.isFavorite && typeof car !== "object") {
          await loadFavorites();
        }
        return { requiresAuth: false, isFavorite: Boolean(result?.isFavorite) };
      } catch (err) {
        // Revertimos si el backend falló
        await loadFavorites();
        throw err;
      }
    },
    [userId, favoriteIds, loadFavorites]
  );

  const removeFavorite = useCallback(
    async (carId) => {
      if (!userId) {
        return { requiresAuth: true };
      }

      setFavorites((prev) => prev.filter((item) => item.id !== carId));
      try {
        await removeUserFavorite(userId, carId);
        return { requiresAuth: false };
      } catch (err) {
        await loadFavorites();
        throw err;
      }
    },
    [userId, loadFavorites]
  );

  const value = useMemo(
    () => ({
      favorites,
      favoriteIds,
      loading,
      error,
      isFavorite,
      toggleFavorite,
      removeFavorite,
      refreshFavorites: loadFavorites,
    }),
    [favorites, favoriteIds, loading, error, isFavorite, toggleFavorite, removeFavorite, loadFavorites]
  );

  return <FavoritesContext.Provider value={value}>{children}</FavoritesContext.Provider>;
}

export function useFavorites() {
  const ctx = useContext(FavoritesContext);
  if (!ctx) {
    throw new Error("useFavorites debe usarse dentro de un FavoritesProvider");
  }
  return ctx;
}