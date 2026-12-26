package com.EnRenta_Back.tests;

import com.EnRenta_Back.BaseTest;
import com.EnRenta_Back.POM.CategoriesPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CategoriesTest extends BaseTest {

    // Nombre único para evitar colisiones con datos previos en la base de datos
    private String createdCategoryName = "TEST_CAT_" + System.currentTimeMillis();

    @Test
    public void createAndDeleteCategoryTest() {
        // Inicia sesión como administrador para acceder a /admin/categories
        loginAsAdmin();

        driver.get("http://localhost:5173/admin/categories");
        CategoriesPage categoriesPage = new CategoriesPage(driver);

        // Crea la nueva categoría y verifica que aparezca en la tabla
        categoriesPage.createCategory(
                createdCategoryName,
                "Categoría temporal para prueba automatizada",
                "https://example.com/imagen-test.jpg"
        );
        assertTrue(categoriesPage.isCategoryInTable(createdCategoryName),
                "La categoría '" + createdCategoryName + "' debería aparecer en la tabla.");

        // Elimina la categoría y verifica que ya no figure en la tabla
        boolean deleted = categoriesPage.deleteCategory(createdCategoryName);
        assertTrue(deleted, "No se pudo eliminar la categoría '" + createdCategoryName + "'.");
        assertFalse(categoriesPage.isCategoryInTable(createdCategoryName),
                "La categoría '" + createdCategoryName + "' no debería seguir en la tabla.");

        // Limpia la referencia porque ya se eliminó correctamente
        createdCategoryName = null;
    }

    @AfterEach
    public void cleanUp() {
        // Respaldo: elimina la categoría si el test falló antes de borrarla
        if (createdCategoryName != null) {
            try {
                driver.get("http://localhost:5173/admin/categories");
                CategoriesPage categoriesPage = new CategoriesPage(driver);
                categoriesPage.deleteCategory(createdCategoryName);
            } catch (Exception e) {
                System.err.println("Limpieza de categoría omitida o fallida: " + e.getMessage());
            }
        }
        // Cierra el navegador (omitir si BaseTest ya realiza el quit)
        if (driver != null) {
            driver.quit();
        }
    }
}