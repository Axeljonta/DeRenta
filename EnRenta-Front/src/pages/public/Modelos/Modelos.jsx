import { useAllCars } from "../../../hooks/useAllCars.js";
import { CarCard } from "../../../components/CarCard/CarCard.jsx";
import { useState } from "react";
import { Pagination } from "../../../components/Pagination/Pagination.jsx";
import "./Modelos.css";
import { CategoryFilter } from "./components/CategoryFilter.jsx";
import { useSearchParams } from "react-router-dom";

function Modelos() {
  const { cars, loading, error } = useAllCars();

  const [currentPage, setCurrentPage] = useState(1);
  const [carsQuantity] = useState(6);

  const [searchParams] = useSearchParams();
  const categoryParam = searchParams.get("category");
  const parsedCategoryId = categoryParam !== null ? Number(categoryParam) : null;
  const initialCategoryId =
    parsedCategoryId !== null && !Number.isNaN(parsedCategoryId)
      ? parsedCategoryId
      : null;

  const [selectedCategories, setSelectedCategories] = useState(
    initialCategoryId !== null ? [initialCategoryId] : []
  );

  const availableCategories = cars
    ? Array.from(
        new Map(
          cars
            .map((car) => car.category)
            .filter((cat) => cat && cat.id != null)
            .map((cat) => [cat.id, cat])
        ).values()
      )
    : [];

  const handleCategoryChange = (categoryId) => {
    setSelectedCategories((prev) => {
      if (prev.includes(categoryId)) {
        return prev.filter((id) => id !== categoryId);
      } else {
        return [...prev, categoryId];
      }
    });
    setCurrentPage(1);
  };

  const handleClearFilters = () => {
    setSelectedCategories([]);
    setCurrentPage(1);
  };

  const filteredCars = cars
    ? cars.filter((car) => {
        if (selectedCategories.length === 0) return true;
        return (
          car.category?.id != null &&
          selectedCategories.includes(car.category.id)
        );
      })
    : [];

  const totalItems = filteredCars.length;
  const totalPages = Math.ceil(totalItems / carsQuantity);

  const indexOfLastCar = currentPage * carsQuantity;
  const indexOfFirstCar = indexOfLastCar - carsQuantity;
  const currentCars = filteredCars.slice(indexOfFirstCar, indexOfLastCar);

  const handlePageChange = (newPage) => {
    if (newPage >= 1 && newPage <= totalPages) {
      setCurrentPage(newPage);
      window.scrollTo({ top: 0, behavior: "smooth" });
    }
  };

  if (loading) {
    return (
      <div className="modelos">
        <p className="modelos-status-message">Cargando autos...</p>
      </div>
    );
  }

  if (error) {
    return (
      <div className="modelos">
        <div className="modelos-error-box">
          <h2>Error al cargar los vehículos</h2>
          <p>
            {typeof error === "string"
              ? error
              : "No se pudo conectar con el servidor. Verificá tu conexión e intentá nuevamente."}
          </p>
        </div>
      </div>
    );
  }

  return (
    <div className="modelos">
      <div>
        <h1>Nuestros modelos disponibles</h1>
      </div>

      <CategoryFilter
        categories={availableCategories}
        selectedCategories={selectedCategories}
        onCategoryChange={handleCategoryChange}
        onClearFilters={handleClearFilters}
        totalFiltered={totalItems}
        totalOriginal={cars ? cars.length : 0}
        initialCategoryId={initialCategoryId}
      />

      <div className="modelos-container">
        {currentCars.length > 0 ? (
          currentCars.map((car) => <CarCard key={car.id} car={car} />)
        ) : (
          <p className="modelos-empty-message">
            {!cars || cars.length === 0
              ? "No hay vehículos disponibles en este momento."
              : "No se encontraron vehículos con las categorías seleccionadas."}
          </p>
        )}
      </div>

      {totalPages > 1 && (
        <div className="pagination-component">
          <Pagination
            currentPage={currentPage}
            setCurrentPage={handlePageChange}
            totalPages={totalPages}
          />
        </div>
      )}
    </div>
  );
}

export default Modelos;