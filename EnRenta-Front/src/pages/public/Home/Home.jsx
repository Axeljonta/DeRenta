import { HomeRecommendations } from "./components/HomeRecommendations/HomeRecommendations.jsx";
import { HomeCategorias } from "./components/HomeCategorias/HomeCategorias.jsx";
import { HomeBuscador } from "./components/HomeBuscador/HomeBuscador.jsx";
import { useState } from "react";
import { Link } from "react-router-dom";
import { carService } from "../../../services/carService.js";

import "./Home.css";

function Home() {
const [searchResults, setSearchResults] = useState([]);
  const [hasSearched, setHasSearched] = useState(false);
  const [loadingSearch, setLoadingSearch] = useState(false);

  const handleSearch = async ({ query }) => {
    setLoadingSearch(true);
    setHasSearched(true);
    try {
      const results = await carService.searchCars(query);
      setSearchResults(Array.isArray(results) ? results : []);
    } catch (error) {
      console.error("Error al buscar vehículos:", error);
      setSearchResults([]);
    } finally {
      setLoadingSearch(false);
    }
  };

  const handleClearSearch = () => {
    setHasSearched(false);
    setSearchResults([]);
  };

  return (
    <div className="home">
      <section className="homeBuscador">
        <HomeBuscador
          onSearch={handleSearch}
          onClear={handleClearSearch}
          hasSearched={hasSearched}
        />
      </section>

      {hasSearched && (
        <section className="homeResultados">
          <h3>RESULTADOS DE BÚSQUEDA ({searchResults.length})</h3>
          {loadingSearch ? (
            <p>Buscando vehículos...</p>
          ) : searchResults.length === 0 ? (
            <p>No se encontraron vehículos para tu búsqueda.</p>
          ) : (
            <div className="resultados-grid">
              {searchResults.map((car) => (
                <div key={car.id} className="resultado-card">
                  {car.mainImageUrl && (
                    <img src={car.mainImageUrl} alt={car.carName} />
                  )}
                  <h4>{car.carName}</h4>
                  {car.category?.name && <span>{car.category.name}</span>}
                  <Link to={`/cars/${car.id}`}>Ver detalle</Link>
                </div>
              ))}
            </div>
          )}
        </section>
      )}
      <section className="homeCategorias">
          <h3>CATEGORÍAS</h3> 
          <HomeCategorias />
      </section>
      <section className="homeRecomendaciones">
          <h3>RECOMENDACIONES PARA VOS</h3>
          <HomeRecommendations />
      </section>
      
    </div>
  );
}

export default Home;