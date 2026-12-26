package com.EnRenta_Back.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReservationPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cityInput = By.cssSelector("input[placeholder='Ej. Buenos Aires']");
    private final By notesTextarea = By.cssSelector("textarea[placeholder*='información adicional']");
    private final By dateInputs = By.cssSelector("input[type='date']");
    private final By submitButton = By.cssSelector("button.reservation-submit-btn");
    private final By dateError = By.cssSelector(".reservation-error");

    // Modal de confirmación (success / error)
    private final By modalConfirmButton = By.xpath("//button[contains(text(),'Volver al inicio') or contains(text(),'Intentar de nuevo')]");
    private final By successModalTitle = By.xpath("//*[contains(text(),'reserva') or contains(text(),'confirmada') or contains(text(),'éxito')]");

    public ReservationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillReservationForm(String city, String notes, String startDateISO, String endDateISO) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cityInput));

        WebElement cityEl = driver.findElement(cityInput);
        cityEl.clear();
        cityEl.sendKeys(city);

        WebElement notesEl = driver.findElement(notesTextarea);
        notesEl.clear();
        notesEl.sendKeys(notes);


        var dates = driver.findElements(dateInputs);
        setReactDateInput(dates.get(0), startDateISO);
        setReactDateInput(dates.get(1), endDateISO);
    }

    private void setReactDateInput(WebElement input, String isoDate) {

        String script =
                "const nativeSetter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;" +
                        "nativeSetter.call(arguments[0], arguments[1]);" +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));";
        ((JavascriptExecutor) driver).executeScript(script, input, isoDate);
    }

    public void submitReservation() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        btn.click();
    }

    public boolean isSuccessModalDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(modalConfirmButton));
            return driver.findElement(modalConfirmButton).getText().contains("Volver al inicio");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isDateErrorDisplayed() {
        return !driver.findElements(dateError).isEmpty();
    }
}