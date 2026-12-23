import { useNavigate } from "react-router-dom"; 
import { useState } from "react";
import { useCarById } from "../../../hooks/useCarById.js";
import { FaAngleDoubleLeft } from "react-icons/fa";
import ProductGallery from "../../../components/ProductGallery/ProductGallery.jsx";
import { UsagePolicies } from "./UsagePolicies/UsagePolicies.jsx";
import { CarFeaturesDetail } from "./CarFeaturesDetail/CarFeaturesDetail.jsx";
import { CarAvailability } from "./CarAvailability/CarAvailability.jsx"; 
import { FavoriteButton } from "../../../components/FavoriteButton/FavoriteButton.jsx";
import { ShareButton } from "../../../components/Share/ShareButton.jsx";
import { ShareModal } from "../../../components/Share/ShareModal.jsx";
import { CarReviews } from "../../../components/CarReviews/CarReviews.jsx";
import "./CarDetail.css";
const CarDetail = () => {

    const response = useCarById();
  const car = response?.car;
  const loading = response?.loading;
  const error = response?.error;
  const navigate = useNavigate();

  const user = JSON.parse(localStorage.getItem("user"));

  

  const [isShareOpen, setIsShareOpen] = useState(false);

  if (loading) {
    return (
      <section className="product-detail">
        <p className="product-status-message">Cargando galería...</p>
      </section>
    );
  }

  if (error || !car) {
    return (
      <section className="product-detail">
        <div className="product-error-box">
          <h2>No se pudo cargar el vehículo</h2>
          <p>
            {typeof error === "string"
              ? error
              : "El vehículo solicitado no existe o no está disponible en este momento."}
          </p>
          <button
            type="button"
            className="product-back-btn"
            onClick={() => navigate("/modelos")}
          >
            <FaAngleDoubleLeft /> Ver modelos disponibles
          </button>
        </div>
      </section>
    );
  }

    return ( 
    
        <section className="product-detail">
            <header className="product-header">
                <h1>{car.carName}</h1>
                <button onClick={() => navigate(-1)}><FaAngleDoubleLeft/></button>
            </header>
            <div className="product-body">
                <ProductGallery name={car.carName} images={car.images}  /> 
                <FavoriteButton car={car} className="product-fav-btn" />
                <ShareButton car={car} onOpenShare={() => setIsShareOpen(true)} className="detail-share-btn"
                />
            </div>  
            <div className="product-description">
                <p className="product-description-text">{car.carDescription}</p>
                {car.pricePerDay != null && (
                    <div className="product-price">
                    <span className="product-price-label">Precio por día</span>
                    <div className="product-price-amount">
                        <strong>
                        ${Number(car.pricePerDay).toLocaleString("es-AR")}
                        </strong>
                        <span>/ día</span>
                    </div>
                    </div>
                )}
            </div>
            <div>
                <CarFeaturesDetail features={car.features} />
            </div>
            <div>
                <UsagePolicies />
            </div>
            <div>
                <CarAvailability carId={car.id} />
            </div>
            <div>
                <CarReviews carId={car.id} user={user} />
            </div>
            {/* Share Modal */}
            <ShareModal
                car={car}
                isOpen={isShareOpen}
                onClose={() => setIsShareOpen(false)}
            />
            
            
        </section>
  );
}
export default CarDetail;