package com.EnRenta_Back.configuration;
import com.EnRenta_Back.entity.*;
import com.EnRenta_Back.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final IUserRepository userRepository;
    private final ICategoryRepository categoryRepository;
    private final IFeatureRepository featureRepository;
    private final ICarRepository carRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        loadAdmin();
        loadFeatures();
        loadCategories();
        loadCars();
    }

    private void loadAdmin() {
        String adminEmail = "admin@rentacar.com";
        if (!userRepository.existsByEmail(adminEmail)) {
            User admin = new User();
            admin.setFirstName("Admin");
            admin.setLastName("Sistema");
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode("Admin1234!"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);
            System.out.println("Usuario ADMIN creado: " + adminEmail + " / Admin1234!");
        }
    }

    private void loadFeatures() {
        if (featureRepository.count() > 0) return;

        featureRepository.saveAll(List.of(
                createFeature("Wi-Fi", "FaWifi"),
                createFeature("Aire", "FaSnowflake"),
                createFeature("Caja automática", "FaGears"),
                createFeature("GPS", "FaMapLocationDot"),
                createFeature("Bluetooth", "FaBluetoothB"),
                createFeature("Cámara de retroceso", "FaVideo"),
                createFeature("Sensores de estacionamiento", "FaTowerBroadcast"),
                createFeature("Control de crucero", "FaGaugeHigh"),
                createFeature("Airbags", "FaShieldHalved"),
                createFeature("Frenos ABS", "FaCarBurst"),
                createFeature("Puerto USB", "FaUsb"),
                createFeature("Asiento para bebé", "FaBabyCarriage"),
                createFeature("Baúl amplio", "FaSuitcase"),
                createFeature("Apto mascotas", "FaPaw")
        ));
    }

    private Feature createFeature(String name, String icon) {
        Feature f = new Feature();
        f.setFeatureName(name);
        f.setFeatureIcon(icon);
        return f;
    }

    private void loadCategories() {
        if (categoryRepository.count() > 0) return;

        Category deportivo = createCategory(
                "DEPORTIVO",
                "Modelos de alto rendimiento, respuesta ágil y diseño enfocado en la conducción dinámica.",
                "https://images.unsplash.com/photo-1544636331-e26879cd4d9b?auto=format&fit=crop&w=800&q=80"
        );
        Category economico = createCategory(
                "ECONOMICO",
                "Vehículos compactos y ágiles, ideales para el uso diario en ciudad y bajo consumo.",
                "https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?auto=format&fit=crop&w=800&q=80"
        );
        Category calle = createCategory(
                "CALLE",
                "Autos versátiles y cómodos para trayectos cotidianos, viajes cortos y uso urbano.",
                "https://images.unsplash.com/photo-1503376780353-7e6692767b70?auto=format&fit=crop&w=800&q=80"
        );
        Category premium = createCategory(
                "PREMIUM",
                "Vehículos de gama alta con mayor confort, terminaciones superiores y equipamiento avanzado.",
                "https://images.unsplash.com/photo-1555215695-3004980ad54e?auto=format&fit=crop&w=800&q=80"
        );

        categoryRepository.saveAll(List.of(deportivo, economico, calle, premium));
    }

    private Category createCategory(String name, String description, String imageUrl) {
        Category c = new Category();
        c.setName(name);
        c.setDescription(description);
        c.setImageUrl(imageUrl);
        return c;
    }

    private void loadCars() {
        if (carRepository.count() > 0) return;

        List<Category> categories = categoryRepository.findAll();
        List<Feature> features = featureRepository.findAll();

        Category deportivo = findCat(categories, "DEPORTIVO");
        Category economico = findCat(categories, "ECONOMICO");
        Category calle = findCat(categories, "CALLE");
        Category premium = findCat(categories, "PREMIUM");

        Feature wifi = findFeat(features, "Wi-Fi");
        Feature aire = findFeat(features, "Aire");
        Feature automatica = findFeat(features, "Caja automática");
        Feature gps = findFeat(features, "GPS");
        Feature bluetooth = findFeat(features, "Bluetooth");
        Feature camara = findFeat(features, "Cámara de retroceso");
        Feature sensores = findFeat(features, "Sensores de estacionamiento");
        Feature crucero = findFeat(features, "Control de crucero");
        Feature airbags = findFeat(features, "Airbags");
        Feature abs = findFeat(features, "Frenos ABS");
        Feature usb = findFeat(features, "Puerto USB");
        Feature bebe = findFeat(features, "Asiento para bebé");
        Feature baul = findFeat(features, "Baúl amplio");
        Feature mascotas = findFeat(features, "Apto mascotas");

        List<Car> cars = List.of(
                createCar(
                        "Toyota Corolla",
                        "El Toyota Corolla se destaca por su confiabilidad, eficiencia y confort, siendo uno de los sedanes más elegidos del mundo. Ofrece un diseño elegante, excelente consumo de combustible y un interior amplio con tecnología pensada para brindar una experiencia de manejo cómoda y segura tanto en ciudad como en ruta.",
                        new BigDecimal("95000.00"),
                        deportivo,
                        List.of(wifi, aire, automatica, gps, bluetooth, camara, sensores, crucero, airbags, abs, usb, baul),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTA2NDAxL0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3NzQ2NjgwMDgxMS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTA2NDAxL0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc3NDY2ODAzMDM3LmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTA2NDAxL0VYVEVSSU9SLWNvcGlsb3RTaWRlLTE3Nzc0NjY4MzE0NzAuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTA2NDAxL0VYVEVSSU9SLWJhY2tTaWRlUGlsb3QtMTc3NzQ2Njg0MDEzNC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTA2NDAxL0VYVEVSSU9SLWJhY2stMTc3NzQ2Njg0NDU1Ni5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTA2NDAxL0VYVEVSSU9SLWJhY2tTaWRlQ29waWxvdC0xNzc3NDY2ODQ4NDc4LmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false)
                        )
                ),
                createCar(
                        "Peugeot 301",
                        "El Peugeot 301 ofrece una combinación ideal entre elegancia, espacio y eficiencia. Su diseño moderno y su amplio interior brindan comodidad para todos los pasajeros, mientras que su excelente rendimiento y suavidad de manejo lo convierten en una opción práctica y confiable tanto para la ciudad como para viajes largos.",
                        new BigDecimal("65000.00"),
                        calle,
                        List.of(wifi, aire, bluetooth, airbags, abs, usb, baul, bebe),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzI2L0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3Njc2ODk1ODI1My5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzI2L0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc2NzY4OTYxNTc4LmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzI2L0VYVEVSSU9SLWZyb250LTE3NzY3Njg5NjcxOTAuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzI2L0VYVEVSSU9SLWZyb250U2lkZUNvcGlsb3QtMTc3Njc2ODk3MTA0MC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzI2L0VYVEVSSU9SLWNvcGlsb3RTaWRlLTE3NzY3Njg5ODE3OTQuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io/eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzI2L0VYVEVSSU9SLWJhY2tTaWRlUGlsb3QtMTc3Njc2ODk5MTE4MC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjoxMzYyLCJoZWlnaHQiOjYzMH19fQ==", false),
                                img("https://images.prd.kavak.io/eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzI2L0VYVEVSSU9SLWJhY2stMTc3Njc2OTA3NTMyMS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjoxMzYyLCJoZWlnaHQiOjYzMH19fQ==", false)
                        )
                ),
                createCar(
                        "Ford Ranger 2.0",
                        "La Ford Ranger 2.0 combina potencia, tecnología y robustez en una pickup preparada para cualquier desafío. Su motor eficiente ofrece un excelente rendimiento tanto en ciudad como en terrenos exigentes, mientras que su interior moderno y confortable brinda una experiencia de conducción segura, práctica y versátil para el trabajo o el uso diario.",
                        new BigDecimal("120000.00"),
                        premium,
                        List.of(aire, automatica, gps, bluetooth, camara, sensores, crucero, airbags, abs, usb, baul, mascotas),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzA1L0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3NjYyMjgzMjQ3NS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzA1L0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc2NjIyODM2MDkwLmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzA1L0VYVEVSSU9SLWZyb250LTE3NzY2MjI4Mzg5MDguanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzA1L0VYVEVSSU9SLWZyb250U2lkZUNvcGlsb3QtMTc3NjYyMjg0MjUxOC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzA1L0VYVEVSSU9SLWNvcGlsb3RTaWRlLTE3NzY2MjI4NDcxNTcuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzA1L0VYVEVSSU9SLWJhY2tTaWRlUGlsb3QtMTc3NjYyMjg1MDU3My5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzNzA1L0VYVEVSSU9SLWJhY2stMTc3NjYyMjg1NTg2MC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false)
                        )
                ),
                createCar(
                        "Fiat Palio",
                        "El Fiat Palio es un vehículo compacto reconocido por su practicidad, bajo consumo y confiabilidad. Ideal para la ciudad, ofrece un manejo ágil, interior cómodo y un mantenimiento accesible, convirtiéndose en una excelente opción para quienes buscan economía y funcionalidad en el día a día.",
                        new BigDecimal("55000.00"),
                        economico,
                        List.of(aire, airbags, abs, usb, mascotas),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzMDE3L0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3Njg3NjI5NDU1Ny5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzMDE3L0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc2ODc2NDU5NzM4LmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzMDE3L0VYVEVSSU9SLWZyb250LTE3NzY4NzY0NjIyODIuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzMDE3L0VYVEVSSU9SLWZyb250U2lkZUNvcGlsb3QtMTc3Njg3NjQ2NTQ5NS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzMDE3L0VYVEVSSU9SLWNvcGlsb3RTaWRlLTE3NzY4NzY0Njg2MzkuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzMDE3L0VYVEVSSU9SLWJhY2tTaWRlUGlsb3QtMTc3Njg3NjQ3MjQyNi5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAzMDE3L0VYVEVSSU9SLWJhY2stMTc3Njg3NjQ3NjIyMy5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false)
                        )
                ),
                createCar(
                        "Jeep Renegade 1.8",
                        "La Jeep Renegade 1.8 combina el espíritu aventurero de la marca con el confort y la tecnología de un SUV moderno. Su diseño robusto, posición de manejo elevada y amplio espacio interior brindan una experiencia cómoda y segura tanto para la ciudad como para escapadas fuera del camino.",
                        new BigDecimal("115000.00"),
                        premium,
                        List.of(wifi, aire, automatica, gps, bluetooth, camara, sensores, crucero, airbags, abs, usb, bebe, mascotas),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1Nzg2L0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc0MDE4MTcxNjk1LmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1Nzg2L0VYVEVSSU9SLWZyb250LTE3NzQwMTgxNzQxMjYuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1Nzg2L0VYVEVSSU9SLWZyb250U2lkZUNvcGlsb3QtMTc3NDAxODE3NzU0Ni5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1Nzg2L0VYVEVSSU9SLWNvcGlsb3RTaWRlLTE3NzQwMTgxODQ2NzUuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1Nzg2L0VYVEVSSU9SLWJhY2tTaWRlUGlsb3QtMTc3NDAxODE5MjQ2Mi5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1Nzg2L0VYVEVSSU9SLWJhY2stMTc3NDAxODE5NjAyOC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1Nzg2L0VYVEVSSU9SLWJhY2tTaWRlQ29waWxvdC0xNzc0MDE4MjAwMjg2LmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false)
                        )
                ),
                createCar(
                        "Chevrolet Onix 1.0",
                        "El Chevrolet Onix 1.0 se destaca por su diseño moderno, eficiencia y excelente desempeño urbano. Su bajo consumo de combustible, tecnología integrada y cómodo interior lo convierten en una opción ideal para quienes buscan practicidad, conectividad y confort en el uso diario.",
                        new BigDecimal("62000.00"),
                        calle,
                        List.of(aire, bluetooth, sensores, airbags, abs, usb),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1NDY1L0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3NjI1NjMyMDIwNi5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1NDY1L0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc2MjU2MzI0MjUyLmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1NDY1L0VYVEVSSU9SLWZyb250LTE3NzYyNTYzMzEyNzcuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1NDY1L0VYVEVSSU9SLWZyb250U2lkZUNvcGlsb3QtMTc3NjI1NjM1NzczNy5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1NDY1L0lOVEVSSU9SLWZyb250Qm9hcmQtMTc3NjI1NjQ0MTg5OS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1NDY1L0lOVEVSSU9SLWNvbnNvbGUtMTc3NjI1NjQ0NDg5MS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk1NDY1L0lOVEVSSU9SLWZseWVyLTE3NzYyNTY0NzU3ODAuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false)
                        )
                ),
                createCar(
                        "Chevrolet Tracker 1.2",
                        "La Chevrolet Tracker 1.2 combina diseño moderno, tecnología y eficiencia en un SUV versátil y confortable. Su motor turbo ofrece un excelente equilibrio entre rendimiento y consumo, mientras que su amplio interior y equipamiento tecnológico brindan una experiencia de manejo segura y cómoda tanto en ciudad como en ruta.",
                        new BigDecimal("98000.00"),
                        calle,
                        List.of(wifi, aire, automatica, bluetooth, camara, sensores, crucero, airbags, abs, usb, baul, bebe),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk2MzQyL0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3NDM1MDA1NzY2OC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk2MzQyL0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc0MzUwMDYxMDcxLmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk2MzQyL0VYVEVSSU9SLWZyb250LTE3NzQzNTAyMjI0NzUuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk2MzQyL0VYVEVSSU9SLWNvcGlsb3RTaWRlLTE3NzQzNTAwOTM0NTQuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk2MzQyL0VYVEVSSU9SLWJhY2tTaWRlUGlsb3QtMTc3NDM1MDA5OTU1OS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk2MzQyL0VYVEVSSU9SLWJhY2stMTc3NDM1MDE0MzcwNy5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk2MzQyL0lOVEVSSU9SLWxldmVyLTE3NzQzNTAyNjQ5MjUuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false)
                        )
                ),
                createCar(
                        "Fiat Pulse 1.0 T200",
                        "El Fiat Pulse 1.0 T200 combina diseño moderno, tecnología y rendimiento en un SUV compacto pensado para la ciudad y la ruta. Su motor turbo ofrece una conducción ágil y eficiente, mientras que su interior confortable, conectividad avanzada y estilo deportivo brindan una experiencia práctica, segura y dinámica para el uso diario.",
                        new BigDecimal("92000.00"),
                        premium,
                        List.of(aire, automatica, gps, bluetooth, camara, sensores, airbags, abs, usb),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg5L0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3NjI3NzgwODkxOC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg5L0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc2Mjc3ODEzMzAwLmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg5L0VYVEVSSU9SLWZyb250LTE3NzYyNzc4MTY3MjEuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg5L0VYVEVSSU9SLWZyb250U2lkZUNvcGlsb3QtMTc3NjI3NzgyMTE0NS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg5L0lOVEVSSU9SLWZyb250Qm9hcmQtMTc3NjI3Nzg1ODA1Mi5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg5L0lOVEVSSU9SLWNvbnNvbGUtMTc3NjI3Nzg2MDg3OS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg5L0lOVEVSSU9SLWZseWVyLTE3NzYyNzc4NjUzOTMuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false)
                        )
                ),
                createCar(
                        "Volkswagen Gol Trend 1.6",
                        "El Volkswagen Gol Trend 1.6 es un hatchback confiable, práctico y eficiente, ideal para el uso diario. Su motor ofrece un buen equilibrio entre rendimiento y consumo, mientras que su interior cómodo y funcional brinda una experiencia de manejo ágil y confortable tanto en ciudad como en ruta.",
                        new BigDecimal("58000.00"),
                        economico,
                        List.of(aire, bluetooth, airbags, abs, usb, mascotas),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg1L0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3NjI2NDc4OTk4NC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg1L0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc2MjY0ODE3NTg1LmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg1L0VYVEVSSU9SLWZyb250LTE3NzYyNjQ4MjE2MDEuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg1L0VYVEVSSU9SLWZyb250U2lkZUNvcGlsb3QtMTc3NjI2NDgyNTQwNC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg1L0VYVEVSSU9SLWNvcGlsb3RTaWRlLTE3NzYyNjQ4NDA3NTEuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg1L0lOVEVSSU9SLWZyb250Qm9hcmQtMTc3NjI2NDg2OTk3MS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAyMTg1L0lOVEVSSU9SLWNvbnNvbGUtMTc3NjI2NDg3NDIzNy5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false)
                        )
                ),
                createCar(
                        "Chevrolet Cruze Ii 1.4",
                        "El Chevrolet Cruze II 1.4 se destaca por su diseño elegante, tecnología avanzada y excelente rendimiento. Su motor turbo brinda una conducción dinámica y eficiente, mientras que su interior amplio y confortable ofrece materiales de calidad, conectividad moderna y una experiencia de manejo cómoda tanto para la ciudad como para viajes largos.",
                        new BigDecimal("88000.00"),
                        deportivo,
                        List.of(wifi, aire, automatica, gps, bluetooth, camara, sensores, crucero, airbags, abs, usb, baul),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAxMzU0L0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3NTk5OTY2ODI0My5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAxMzU0L0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc1OTk5NjcxMzcxLmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAxMzU0L0VYVEVSSU9SLWZyb250LTE3NzU5OTk2NzUxNzYuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAxMzU0L0VYVEVSSU9SLWZyb250U2lkZUNvcGlsb3QtMTc3NTk5OTY3ODgwMi5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAxMzU0L0VYVEVSSU9SLWNvcGlsb3RTaWRlLTE3NzU5OTk2ODM2NjMuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAxMzU0L0VYVEVSSU9SLWJhY2tTaWRlUGlsb3QtMTc3NTk5OTY4ODIzNS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAxMzU0L0VYVEVSSU9SLWJhY2stMTc3NTk5OTY5NjM3NS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false)
                        )
                ),
                createCar(
                        "Volkswagen T-cross 1.0",
                        "La Volkswagen T-Cross 1.0 combina diseño moderno, tecnología y eficiencia en un SUV compacto ideal para la ciudad y la ruta. Su motor turbo ofrece un excelente equilibrio entre rendimiento y consumo, mientras que su interior amplio, confortable y equipado brinda una experiencia de manejo segura, práctica y cómoda para todos los ocupantes.",
                        new BigDecimal("96000.00"),
                        calle,
                        List.of(aire, automatica, gps, bluetooth, camara, sensores, crucero, airbags, abs, usb, baul, bebe),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAwNTc1L0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3NTY1NTg0MDI2OS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAwNTc1L0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc1NjU1ODQzNDk2LmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAwNTc1L0VYVEVSSU9SLWZyb250LTE3NzU2NTU4NDY4MzYuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAwNTc1L0VYVEVSSU9SLWZyb250U2lkZUNvcGlsb3QtMTc3NTY1NTkzODY4Ny5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAwNTc1L0VYVEVSSU9SLWNvcGlsb3RTaWRlLTE3NzU2NTU5NDI0ODIuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAwNTc1L0VYVEVSSU9SLWJhY2tTaWRlUGlsb3QtMTc3NTY1NTk0ODc1Ni5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNTAwNTc1L0VYVEVSSU9SLWJhY2stMTc3NTY1NTk1OTc4NC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false)
                        )
                ),
                createCar(
                        "Nissan March 1.6",
                        "El Nissan March 1.6 ofrece un manejo ágil, excelente rendimiento y gran practicidad para el uso diario. Su tamaño compacto facilita la conducción en ciudad, mientras que su motor eficiente y su interior cómodo lo convierten en una opción ideal para quienes buscan economía, confiabilidad y confort.",
                        new BigDecimal("56000.00"),
                        economico,
                        List.of(aire, bluetooth, airbags, abs, usb, mascotas),
                        List.of(
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk3MDM5L0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc3NTgyODY4OTM0OC5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", true),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk3MDM5L0VYVEVSSU9SLWZyb250U2lkZVBpbG90TmVhci0xNzc1ODI4NjkyNzc5LmpwZWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjkwMCwiaGVpZ2h0Ijo1MjV9fX0=", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk3MDM5L0VYVEVSSU9SLWZyb250LTE3NzU4Mjg2OTQ3NjguanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk3MDM5L0VYVEVSSU9SLWZyb250U2lkZUNvcGlsb3QtMTc3NTgyODY5NzE3NS5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk3MDM5L0VYVEVSSU9SLWNvcGlsb3RTaWRlLTE3NzU4Mjg3MDA0NjAuanBlZyIsImVkaXRzIjp7InJlc2l6ZSI6eyJ3aWR0aCI6OTAwLCJoZWlnaHQiOjUyNX19fQ==", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk3MDM5L0VYVEVSSU9SLWJhY2tTaWRlUGlsb3QtMTc3NTgyODcwNDE5Ni5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false),
                                img("https://images.prd.kavak.io//eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDk3MDM5L0VYVEVSSU9SLWJhY2stMTc3NTgyODcwODEyNi5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo5MDAsImhlaWdodCI6NTI1fX19", false)
                        )
                )
        );

        carRepository.saveAll(cars);
    }


    private Category findCat(List<Category> list, String name) {
        return list.stream().filter(c -> c.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    private Feature findFeat(List<Feature> list, String name) {
        return list.stream().filter(f -> f.getFeatureName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    private CarImages img(String url, boolean main) {
        CarImages ci = new CarImages();
        ci.setImageUrl(url);
        ci.setMainImage(main);
        return ci;
    }

    private Car createCar(String name, String description, BigDecimal price, Category category, List<Feature> features, List<CarImages> images) {
        Car car = new Car();
        car.setCarName(name);
        car.setCarDescription(description);
        car.setPricePerDay(price);
        car.setCategory(category);
        car.setFeatures(features);
        images.forEach(i -> i.setCar(car));
        car.setCarImages(images);
        return car;
    }
}