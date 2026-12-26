package com.EnRenta_Back;

import com.EnRenta_Back.testdata.TestData;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void loginAs(String email, String password) {
        driver.get(TestData.LOGIN_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button.lf-submit-btn")).click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
    }
    protected void loginAsTestUser() {
        loginAs(TestData.TEST_USER_EMAIL, TestData.TEST_USER_PASSWORD);
    }

    protected void loginAsAdmin() {
        loginAs(TestData.TEST_ADMIN_EMAIL, TestData.TEST_ADMIN_PASSWORD);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
