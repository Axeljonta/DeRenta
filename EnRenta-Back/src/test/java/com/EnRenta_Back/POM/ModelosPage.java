package com.EnRenta_Back.POM;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ModelosPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By filterContainer = By.cssSelector(".category-filter-container");
    private final By categoryLabels = By.cssSelector(".categories-list .category-label");
    private final By filterCounters = By.cssSelector(".filter-counters");
    private final By clearFilterButton = By.cssSelector(".clear-filter-btn");
    private final By carItems = By.cssSelector(".modelos-container > div");

    public ModelosPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectCategory(String categoryName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(filterContainer));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(categoryLabels, 0));

        String target = categoryName.trim().toLowerCase();
        By labelLocator = By.xpath(
                "//div[contains(@class,'categories-list')]//label[contains(@class,'category-label')]" +
                        "[translate(normalize-space(.//span),'ABCDEFGHIJKLMNOPQRSTUVWXYZÁÉÍÓÚÜ','abcdefghijklmnopqrstuvwxyzáéíóúü')='" + target + "']"
        );

        WebElement label = wait.until(ExpectedConditions.presenceOfElementLocated(labelLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", label);
        wait.until(ExpectedConditions.elementToBeClickable(label)).click();
    }

    public boolean isCategorySelected(String categoryName) {
        String target = categoryName.trim().toLowerCase();
        By checkboxLocator = By.xpath(
                "//div[contains(@class,'categories-list')]//label[contains(@class,'category-label')]" +
                        "[translate(normalize-space(.//span),'ABCDEFGHIJKLMNOPQRSTUVWXYZÁÉÍÓÚÜ','abcdefghijklmnopqrstuvwxyzáéíóúü')='" + target + "']//input[@type='checkbox']"
        );
        return wait.until(ExpectedConditions.presenceOfElementLocated(checkboxLocator)).isSelected();
    }

    public String getCountersText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(filterCounters)).getText();
    }

    public void clearFilters() {
        WebElement clearBtn = wait.until(ExpectedConditions.elementToBeClickable(clearFilterButton));
        clearBtn.click();
    }

    public int getDisplayedCarsCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modelos-container")));
        List<WebElement> cars = driver.findElements(carItems);
        return cars.size();
    }
}