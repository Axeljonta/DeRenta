package com.EnRenta_Back.tests;

import com.EnRenta_Back.BaseTest;
import com.EnRenta_Back.POM.FavoritesPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FavoritesTest extends BaseTest {


    private String addedCarName;

    @Test
    public void addAndRemoveFavoriteTest() {
        loginAsTestUser();

        driver.get("http://localhost:5173/home");
        FavoritesPage favoritesPage = new FavoritesPage(driver);
        addedCarName = favoritesPage.addFirstCarToFavorites();

        driver.get("http://localhost:5173/favorites");
        assertTrue(favoritesPage.isCarInFavorites(addedCarName),
                "El vehículo '" + addedCarName + "' debería aparecer en Mis favoritos.");

        boolean removed = favoritesPage.removeCarFromFavorites(addedCarName);
        assertTrue(removed, "No se encontró el botón para eliminar '" + addedCarName + "'.");
        assertFalse(favoritesPage.isCarInFavorites(addedCarName),
                "El vehículo '" + addedCarName + "' no debería seguir en Mis favoritos.");

        addedCarName = null;
    }

    @AfterEach
    public void cleanUp() {

        if (addedCarName != null) {
            try {
                driver.get("http://localhost:5173/favorites");
                FavoritesPage favoritesPage = new FavoritesPage(driver);
                favoritesPage.removeCarFromFavorites(addedCarName);
            } catch (Exception e) {
                System.err.println("Limpieza de favorito omitida o fallida: " + e.getMessage());
            }
        }

        if (driver != null) {
            driver.quit();
        }
    }
}