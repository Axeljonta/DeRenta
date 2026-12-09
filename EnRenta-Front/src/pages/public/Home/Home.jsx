import { HomeRecommendations } from "./components/HomeRecommendations/HomeRecommendations.jsx";
import { HomeCategorias } from "./components/HomeCategorias/HomeCategorias.jsx";
import { HomeBuscador } from "./components/HomeBuscador/HomeBuscador.jsx";
import { useState } from "react";

import "./Home.css";

function Home() {
  return (
    <div className="home">
      <section className="homeBuscador">
        <HomeBuscador />
      </section>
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