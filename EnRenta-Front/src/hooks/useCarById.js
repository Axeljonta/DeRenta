import { useParams } from "react-router-dom";
import { useState, useEffect } from "react";
import { carService } from "../services/carService";

export const useCarById = () => {
  const { id } = useParams();

  const [car, setCar] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    if (!id) {
      setLoading(false);
      setCar(null);
      setError(null);
      return;
    }

    const fetchCar = async () => {
      try {
        setLoading(true);
        setError(null);
        setCar(null);
        const data = await carService.getCarById(id);
        setCar(data);
      } catch (err) {
        console.error("Error fetching car data:", err);
        setError(err);
      } finally {
        setLoading(false);
      }
    };

    fetchCar();
  }, [id]);

  return { car, loading, error };
};