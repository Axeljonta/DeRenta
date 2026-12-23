import { useState, useEffect } from 'react'
import { useNavigate } from 'react-router-dom'

import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";

import Navbar from './components/Navbar/Navbar'
import { Footer } from "./components/Footer/Footer.jsx"
import { userService } from "./services/userService.js";

import Home from "./pages/public/Home/Home.jsx";
import Modelos from "./pages/public/Modelos/Modelos.jsx";
import Sucursales from "./pages/public/Sucursales/Sucursales.jsx";
import FAQs from "./pages/public/FAQs/FAQs.jsx";
import Admin from "./pages/Admin/Admin.jsx";
import SaveCar from "./pages/Admin/SaveCar/SaveCar.jsx";
import CarDetail from "./pages/public/CarDetail/CarDetail.jsx";
import CarList from "./pages/Admin/CarList/CarList.jsx";
import AuthPage from "./pages/public/AuthPage/AuthPage.jsx";
import Categories from "./pages/Admin/Categories/Categories.jsx";
import { UserReservations } from "./pages/public/UserReservations/UserReservations.jsx";
import { Profile } from "./pages/public/UserProfile/UserProfile.jsx";
import { FavoritesPage } from "./pages/public/FavoritesPage/FavoritesPage.jsx";
import  UserList  from "./pages/Admin/UserList/UserList.jsx";
import { WhatsAppButton } from "./components/WhatsAppButton/WhatsAppButton";
import { PublicRoute , ProtectedRoute } from './components/ProtectedRoute/ProtectedRoute.jsx';
import FeatureAdmin from './pages/Admin/FeatureAdmin/FeatureAdmin.jsx';
import { FavoritesProvider } from './context/FavoritesContext.jsx';
import { ReservationPage } from './pages/public/ReservationPage/ReservationPage.jsx';
import NotFound from './pages/public/NotFound/NotFound.jsx';

function App() {

  // Inicializa leyendo localStorage al instante (evita redirección al recargar /profile)
  const [user, setUser] = useState(() => userService.getLoggedInUser());

  const navigate = useNavigate(); 

  useEffect(() => {
    const currentUser = userService.getLoggedInUser();
    if (currentUser) {
      setUser(currentUser);
    }
  }, []);

  const handleLoginSuccess = (userData) => {
    setUser(userData);

    if (userData.role === 'ADMIN') {
      navigate('/admin');
    } else {
      navigate('/home');
    }
  }

  const handleLogout = () => {
    localStorage.removeItem("user");
    setUser(null);
  }


  return(
    <>
      <FavoritesProvider user={user}>
      <Navbar user={user} onLogout={handleLogout}/>
      <main>
        <Routes>
            {/* Ruta por defecto */}
            <Route path="/" element={<Navigate to="/home" replace />}/>

            <Route path="/home" element={<Home />} />
            <Route path="/modelos" element={<Modelos />} />
            <Route path="/sucursales" element={<Sucursales />} />
            <Route path="/FAQs" element={<FAQs />} />
            <Route path="/cars/:id" element={<CarDetail/>} />

            {/* Rutas solo publicas Register-Login */}

            <Route 
              path="/register"   
              element={
                  <PublicRoute user={user}>
                    <AuthPage mode="register" />
                  </PublicRoute>
              }
            />

            <Route 
              path="/login" 
              element= {
                <PublicRoute user={user}>
                  <AuthPage mode="login" onLoginSuccess={handleLoginSuccess} />
                </PublicRoute>    
                }
            />
            
            
            {/* Ruta Protegida */}
            <Route 
              path="/profile"
              element={
                <ProtectedRoute user={user}>
                  <Profile user={user} />
                </ProtectedRoute>
              }
            />

            <Route
              path="/favorites"
              element={
                <ProtectedRoute user={user}>
                  <FavoritesPage />
                </ProtectedRoute>
              }
            />

            <Route
              path="/cars/:id/reserve"
              element={
                <ProtectedRoute user={user}>
                  <ReservationPage user={user} />
                </ProtectedRoute>
              }
            />

            <Route
              path="/mis-reservas"
              element={
                <ProtectedRoute user={user}>
                  <UserReservations />
                </ProtectedRoute>
              }
            />
            {/* Rutas admin */}
            <Route
              path="/admin"
              element={
                <ProtectedRoute user={user} requiredRole="ADMIN">
                  <Admin />
                </ProtectedRoute>
              }
            />
            <Route
              path="/admin/save-car"
              element={
                <ProtectedRoute user={user} requiredRole="ADMIN">
                  <SaveCar />
                </ProtectedRoute>
              }
            />
            <Route
              path="/admin/list-cars"
              element={
                <ProtectedRoute user={user} requiredRole="ADMIN">
                  <CarList />
                </ProtectedRoute>
              }
            />
            <Route
              path="/admin/users"
              element={
                <ProtectedRoute user={user} requiredRole="ADMIN">
                  <UserList />
                </ProtectedRoute>
              }
            />
            <Route
              path="/admin/features"
              element={
                <ProtectedRoute user={user} requiredRole="ADMIN">
                  <FeatureAdmin />
                </ProtectedRoute>
              }
            />
            <Route
              path="/admin/categories"
              element={
                <ProtectedRoute user={user} requiredRole="ADMIN">
                  <Categories />
                </ProtectedRoute>
              }
            />
            {/* Ruta 404 para cualquier URL inexistente */}
            <Route path="*" element={<NotFound />} />
          </Routes> 
      </main>
      <section className="homeFooter">
        <Footer />
      </section>
      <WhatsAppButton />
      </FavoritesProvider>
    </>
    
  )
}

export default App
