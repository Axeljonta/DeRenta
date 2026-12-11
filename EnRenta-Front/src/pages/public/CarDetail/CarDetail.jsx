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
import "./CarDetail.css";
const CarDetail = () => {

    const response = useCarById();
    const car = response?.car;
    const navigate = useNavigate();

    const [isShareOpen, setIsShareOpen] = useState(false);
    

    if (!car || response.loading) { 
        return <p>Cargando galería...</p>; 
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