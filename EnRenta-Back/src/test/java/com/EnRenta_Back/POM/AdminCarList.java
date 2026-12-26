package com.EnRenta_Back.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AdminCarList {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By tableRows = By.cssSelector("tr.admin-list-table-row");
    private final By deleteDialog = By.cssSelector(".car-list-delete-dialog");
    private final By confirmDeleteButton = By.cssSelector(".car-list-delete-actions .btn-danger");

    public AdminCarList(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isCarInList(String carName) {
        List<WebElement> rows = driver.findElements(tableRows);
        return rows.stream().anyMatch(row -> row.getText().contains(carName));
    }

    public boolean deleteCarByName(String carName) {
        // Espera a que la tabla cargue
        wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));

        By rowDeleteBtn = By.xpath(
                "//tr[contains(@class,'admin-list-table-row')][.//td[normalize-space()='" + carName + "']]//button[contains(@class,'btn-danger')]"
        );

        List<WebElement> buttons = driver.findElements(rowDeleteBtn);
        if (buttons.isEmpty()) {
            return false; // El auto no estaba en la tabla
        }

        // 1. Clic en "Eliminar" de la fila correspondiente
        wait.until(ExpectedConditions.elementToBeClickable(buttons.get(0))).click();

        // 2. Esperar el modal de confirmación y confirmar
        wait.until(ExpectedConditions.visibilityOfElementLocated(deleteDialog));
        wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton)).click();

        // 3. Esperar a que el modal se cierre y la fila desaparezca
        wait.until(ExpectedConditions.invisibilityOfElementLocated(deleteDialog));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(rowDeleteBtn));
        return true;
    }
}