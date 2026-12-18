import { Navigate } from 'react-router-dom';

export function ProtectedRoute({ user, requiredRole, children }) {
  // 1. Si no hay usuario logueado, redirige a login
  if (!user) {
    return <Navigate to="/login" replace />;
  }

  // 2. Si la ruta exige un rol (ej. ADMIN) y el usuario no lo tiene, va a Home
  if (requiredRole && user.role !== requiredRole) {
    return <Navigate to="/home" replace />;
  }

  return children;
}

export function PublicRoute({ user, children }) {
  if (user) {
    return <Navigate to={user.role === "ADMIN" ? "/admin" : "/home"} replace />;
  }
  return children;
}
