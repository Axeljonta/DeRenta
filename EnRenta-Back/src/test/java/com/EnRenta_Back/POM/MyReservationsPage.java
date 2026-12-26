package com.EnRenta_Back.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MyReservationsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By reservationCards = By.cssSelector("article.ur-card");
    private final By cancelButtons = By.cssSelector("button.ur-btn-cancel");
    private final By cancelModal = By.cssSelector(".ur-modal");
    private final By confirmCancelButton = By.cssSelector("button.ur-btn-modal-confirm");

    public MyReservationsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean cancelFirstActiveReservationByDates(String startDateISO, String endDateISO) {

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(reservationCards),
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ur-empty"))
        ));

        List<WebElement> cards = driver.findElements(reservationCards);
        for (WebElement card : cards) {
            String text = card.getText();
            if (text.contains(startDateISO) && text.contains(endDateISO)) {
                List<WebElement> btns = card.findElements(cancelButtons);
                if (!btns.isEmpty()) {
                    wait.until(ExpectedConditions.elementToBeClickable(btns.get(0))).click();
                    wait.until(ExpectedConditions.visibilityOfElementLocated(cancelModal));
                    wait.until(ExpectedConditions.elementToBeClickable(confirmCancelButton)).click();
                    wait.until(ExpectedConditions.invisibilityOfElementLocated(cancelModal));
                    return true;
                }
            }
        }
        return false;
    }
}