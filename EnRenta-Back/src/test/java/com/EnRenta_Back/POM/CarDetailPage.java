package com.EnRenta_Back.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.EnRenta_Back.testdata.TestData.getDetailCarUrl;

public class CarDetailPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // XPath: Busca cualquier elemento que contenga la clase de tu galería de fotos
    private final By galleryContainer = By.xpath("//section[contains(@class, 'product-detail')]");


    public CarDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //Obtener id del car desde la url
    public String getCarIdFromUrl(){
        wait.until(ExpectedConditions.urlContains("/cars/"));
        String currentUrl = driver.getCurrentUrl();
        String id = currentUrl.substring(currentUrl.lastIndexOf("/")+1);
        return getDetailCarUrl(id);
    }



    public boolean isLoaded() {
        // Verifica que la URL haya cambiado a la ruta de detalle (por ejemplo /modelos/ o /cardetail)
        boolean isUrlCorrect = wait.until(ExpectedConditions.urlMatches(".*\\/cars\\/\\d+"));

        // Verifica que la galería o el contenido de la vista de detalle esté visible en pantalla
        boolean isGalleryVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(galleryContainer)).isDisplayed();

        return isUrlCorrect && isGalleryVisible;
    }
}
