package com.EnRenta_Back.POM;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CategoriesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Selectores del formulario de categoría
    private final By nameInput = By.id("name");
    private final By descriptionInput = By.id("description");
    private final By imageUrlInput = By.id("imageUrl");
    private final By submitButton = By.cssSelector("form.admin-list-form button[type='submit']");

    // Selectores de mensajes y tabla
    private final By successMessage = By.cssSelector(".category-message-success");
    private final By tableRows = By.cssSelector("tbody.admin-list-table-body tr.admin-list-table-row");
    private final By deleteButton = By.cssSelector("button.btn-danger");

    public CategoriesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Completa y envía el formulario para agregar una nueva categoría
    public void createCategory(String name, String description, String imageUrl) {
        WebElement nameEl = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        nameEl.clear();
        nameEl.sendKeys(name);

        WebElement descEl = driver.findElement(descriptionInput);
        descEl.clear();
        descEl.sendKeys(description);

        WebElement imgEl = driver.findElement(imageUrlInput);
        imgEl.clear();
        imgEl.sendKeys(imageUrl);

        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        submitBtn.click();

        // Espera a que aparezca el mensaje de éxito o la fila en la tabla
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(successMessage),
                d -> isCategoryInTable(name)
        ));
    }

    // Verifica si la categoría con el nombre indicado existe en la tabla
    public boolean isCategoryInTable(String name) {
        try {
            List<WebElement> rows = driver.findElements(tableRows);
            for (WebElement row : rows) {
                if (row.getText().contains(name)) {
                    return true;
                }
            }
            return false;
        } catch (StaleElementReferenceException e) {
            return driver.findElements(tableRows).stream().anyMatch(r -> {
                try {
                    return r.getText().contains(name);
                } catch (StaleElementReferenceException ex) {
                    return false;
                }
            });
        }
    }

    // Elimina la categoría por nombre y espera a que desaparezca de la tabla
    public boolean deleteCategory(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));
        List<WebElement> rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            if (row.getText().contains(name)) {
                WebElement btnDelete = row.findElement(deleteButton);

                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].scrollIntoView({block: 'center'});", btnDelete);
                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", btnDelete);

                // Acepta el window.confirm del navegador si existe
                try {
                    Alert alert = new WebDriverWait(driver, Duration.ofSeconds(2))
                            .until(ExpectedConditions.alertIsPresent());
                    alert.accept();
                } catch (Exception ignored) {
                    // Si no usa alert nativo, continúa con la espera en el DOM
                }

                // Espera explícitamente hasta que la fila desaparezca de la tabla
                wait.until(d -> d.findElements(tableRows).stream().noneMatch(r -> {
                    try {
                        return r.getText().contains(name);
                    } catch (StaleElementReferenceException e) {
                        return false;
                    }
                }));
                return true;
            }
        }
        return false;
    }
}