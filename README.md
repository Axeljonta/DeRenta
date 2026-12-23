# 🚗 Plataforma Web de Alquiler de Vehículos

Aplicación web interactiva para la gestión y reserva de vehículos de alquiler, desarrollada con una arquitectura desacoplada entre un frontend en **React** y un backend en **Spring Boot**.

---

## 📌 Visión General del Proyecto

El sistema está diseñado para dar soporte a dos tipos de usuarios principales:

* 👤 **Clientes:** Explorar la flota de vehículos disponible, visualizar galerías detalladas de fotos, consultar precios, filtrar por categorías y realizar reservas de alquiler.
* 🛠️ **Administradores:** Gestionar el inventario de la flota (altas, bajas y modificaciones de vehículos), administrar galerías de imágenes y supervisar el estado de las reservas.

---

## 🛠️ Stack Tecnológico

* **Frontend:** React, React Router, Custom Hooks, Axios, CSS3 (Modules & Flexbox/Grid).
* **Backend:** Java (Spring Boot), Spring Data JPA / Hibernate, RESTful API.
* **Base de Datos:** Relacional (MySQL / PostgreSQL).

## 🎨 Identidad Visual y Diseño

### Paleta de Colores
![Paleta de Colores](./Docs/PaletaColores.png)

### Logotipos de la Marca
![Logo de EnRenta original](./Docs/LogoNegro.png)
![Logo de EnRenta gris](./Docs/LogoGrisUniforme.png)


## ⚙️ Frontend (React + Vite)
Copiá `.env.example` como `.env` y completá los valores:

```env
VITE_API_URL=http://localhost:8080
VITE_WHATSAPP_NUMBER=5491100000000
```
---
## ⚙️ Variables de Entorno

### Backend (Spring Boot)
Definí estas variables de entorno en tu IDE o sistema antes de levantar el servidor:

```env
DB_URL=jdbc:mysql://localhost:3306/derenta
DB_USERNAME=root
DB_PASSWORD=tu_password_mysql
JWT_SECRET=tu_clave_secreta_jwt_larga_y_segura
MAIL_USERNAME=tu_correo@gmail.com
MAIL_PASSWORD=tu_app_password
```
---

