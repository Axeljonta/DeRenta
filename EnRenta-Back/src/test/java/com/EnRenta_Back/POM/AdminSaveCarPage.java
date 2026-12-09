package com.EnRenta_Back.POM;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminSaveCarPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By errorMessage = By.cssSelector("p.error-message");
    private final By brandInput = By.name("carName");
    private final By descriptionInput = By.name("carDescription");
    private final By categorySelect = By.id("categoryId");
    private final By imgUrlInput = By.name("image-0");
    private final By submitButtonInput = By.xpath("//button[contains(text(),'Agregar producto')]");

    public AdminSaveCarPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillCarForm(String brand, String description, String imgUrl, String category) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(brandInput)).sendKeys(brand);
        driver.findElement(descriptionInput).sendKeys(description);
        driver.findElement(imgUrlInput).sendKeys(imgUrl);

        WebElement selectElement = wait.until(ExpectedConditions.visibilityOfElementLocated(categorySelect));
        Select selectCategory = new Select(selectElement);
        selectCategory.selectByVisibleText(category);
    }

    public void submitForm() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButtonInput)).click();
    }

    public boolean isSuccessMessageDisplayed() {
        wait.until(ExpectedConditions.alertIsPresent());

        Alert alert = driver.switchTo().alert();

        String alertText = alert.getText();
        alert.accept();
        return alertText.equals("Auto agregado con éxito");
    }

    public boolean isCarSavedOrDuplicateErrorDisplayed() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            shortWait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            alert.accept();
            return alertText.equals("Auto agregado con éxito");
        } catch (Exception ignored) {
            // Si no apareció alert, revisamos el mensaje de error en el formulario
        }

        try {
            WebElement errorEl = shortWait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
            return errorEl.getText().contains("Ya existe un auto registrado con ese nombre");
        } catch (Exception e) {
            return false;
        }
    }
}