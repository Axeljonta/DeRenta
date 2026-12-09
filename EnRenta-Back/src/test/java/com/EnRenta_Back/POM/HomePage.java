package com.EnRenta_Back.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By firstCarCard =By.xpath(("//article[@class='car-card'][1]//a"));

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public void navigateTo(String baseUrl) {
        driver.get(baseUrl);
    }

    public void selectFirstCar() {
        WebElement car = wait.until(ExpectedConditions.elementToBeClickable(firstCarCard));
        car.click();
    }


}
