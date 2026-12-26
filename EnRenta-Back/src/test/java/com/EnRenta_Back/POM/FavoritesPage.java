package com.EnRenta_Back.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class FavoritesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Selectores de la tarjeta de auto (CarCard en el Home)
    private final By carCards = By.cssSelector("article.car-card");
    private final By carNameTitle = By.cssSelector(".car-card-title h5");
    private final By favoriteButton = By.cssSelector(".car-card-fav-btn");

    // Selectores de la vista de favoritos (/favorites)
    private final By favoriteWrappers = By.cssSelector(".favorites-card-wrapper");
    private final By emptyMessage = By.cssSelector(".favorites-empty");
    private final By removeFavoriteButton = By.cssSelector("button.favorites-remove-btn");

    public FavoritesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Agrega el primer auto visible en el Home a favoritos y retorna su nombre
    public String addFirstCarToFavorites() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(carCards));
        WebElement firstCard = driver.findElements(carCards).get(0);
        String carName = firstCard.findElement(carNameTitle).getText().trim();

        WebElement favBtn = firstCard.findElement(favoriteButton);
        wait.until(ExpectedConditions.elementToBeClickable(favBtn)).click();

        return carName;
    }

    // Verifica si un vehículo específico se encuentra listado en /favorites
    public boolean isCarInFavorites(String carName) {
        waitForFavoritesPageToLoad();
        try {
            List<WebElement> wrappers = driver.findElements(favoriteWrappers);
            for (WebElement wrapper : wrappers) {
                if (wrapper.getText().contains(carName)) {
                    return true;
                }
            }
            return false;
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            // Si React actualizó el DOM justo al leer la tarjeta, reintenta una vez
            return driver.findElements(favoriteWrappers).stream()
                    .anyMatch(w -> {
                        try {
                            return w.getText().contains(carName);
                        } catch (org.openqa.selenium.StaleElementReferenceException ex) {
                            return false;
                        }
                    });
        }
    }

    // Elimina un vehículo de favoritos haciendo clic en el botón toggle (.car-card-fav-btn) dentro del CarCard
    public boolean removeCarFromFavorites(String carName) {
        waitForFavoritesPageToLoad();
        List<WebElement> wrappers = driver.findElements(favoriteWrappers);
        for (WebElement wrapper : wrappers) {
            if (wrapper.getText().contains(carName)) {
                WebElement favBtn = wrapper.findElement(favoriteButton);

                // Desplaza la pantalla hasta el botón y dispara el clic vía JS para evitar bloqueos de React
                ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("arguments[0].scrollIntoView({block: 'center'});", favBtn);
                ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", favBtn);

                // Espera explícitamente hasta que ninguna tarjeta en el DOM contenga ese nombre
                wait.until(d -> d.findElements(favoriteWrappers).stream().noneMatch(w -> {
                    try {
                        return w.getText().contains(carName);
                    } catch (org.openqa.selenium.StaleElementReferenceException e) {
                        return false;
                    }
                }));
                return true;
            }
        }
        return false;
    }

    // Espera a que carguen las tarjetas de favoritos o el mensaje de lista vacía
    private void waitForFavoritesPageToLoad() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(favoriteWrappers),
                ExpectedConditions.visibilityOfElementLocated(emptyMessage)
        ));
    }
}