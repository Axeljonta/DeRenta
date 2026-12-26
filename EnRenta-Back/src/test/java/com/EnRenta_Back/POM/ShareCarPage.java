package com.EnRenta_Back.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ShareCarPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Botón para abrir el modal de compartir en CarDetail
    private final By shareButton = By.cssSelector("button.share-btn");

    // Selectores dentro de ShareModal
    private final By modal = By.cssSelector(".share-modal");
    private final By modalTitle = By.id("share-modal-title");
    private final By shareUrlText = By.cssSelector(".share-modal-url");
    private final By copyButton = By.cssSelector("button.share-modal-copy-btn");
    private final By networkButtons = By.cssSelector("button.share-network-btn");
    private final By messageTextarea = By.id("share-custom-message");
    private final By cancelButton = By.cssSelector("button.share-modal-cancel-btn");
    private final By closeButton = By.cssSelector("button.share-modal-close");

    public ShareCarPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Abre el modal de compartir haciendo clic en el botón de CarDetail
    public void openShareModal() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(shareButton));
        btn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(modal));
    }

    // Verifica si el modal está visible en pantalla
    public boolean isModalOpen() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(modalTitle)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Obtiene la URL mostrada en la vista previa del modal
    public String getShareUrl() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(shareUrlText)).getText().trim();
    }

    // Selecciona una red social por su etiqueta (Facebook, X / Twitter, Instagram)
    public void selectNetwork(String networkLabel) {
        List<WebElement> buttons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(networkButtons));
        for (WebElement btn : buttons) {
            if (btn.getText().contains(networkLabel)) {
                btn.click();
                return;
            }
        }
        throw new IllegalArgumentException("Red social no encontrada: " + networkLabel);
    }

    // Verifica si una red social tiene la clase is-selected
    public boolean isNetworkSelected(String networkLabel) {
        List<WebElement> buttons = driver.findElements(networkButtons);
        for (WebElement btn : buttons) {
            if (btn.getText().contains(networkLabel)) {
                String classes = btn.getAttribute("class");
                return classes != null && classes.contains("is-selected");
            }
        }
        return false;
    }

    // Escribe un mensaje personalizado en el textarea del modal
    public void setCustomMessage(String message) {
        WebElement textarea = wait.until(ExpectedConditions.visibilityOfElementLocated(messageTextarea));
        textarea.clear();
        textarea.sendKeys(message);
    }

    // Obtiene el mensaje actual escrito en el textarea
    public String getCustomMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(messageTextarea)).getAttribute("value");
    }

    // Hace clic en el botón "Copiar" y devuelve el texto actualizado del botón
    public String clickCopyButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(copyButton));
        btn.click();
        wait.until(d -> d.findElement(copyButton).getText().contains("Copiado"));
        return driver.findElement(copyButton).getText().trim();
    }

    // Cierra el modal usando el botón "Cancelar"
    public void closeModalWithCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modal));
    }

    // Cierra el modal usando la X superior
    public void closeModalWithX() {
        wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modal));
    }
}