package com.EnRenta_Back.tests;
import com.EnRenta_Back.BaseTest;
import com.EnRenta_Back.POM.LoginPage;
import com.EnRenta_Back.testdata.TestData;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {



    @Test
    public void loginTest() {
        LoginPage loginPage = new LoginPage(driver);

        driver.get(TestData.LOGIN_URL);
        loginPage.login(TestData.TEST_USER_EMAIL, TestData.TEST_USER_PASSWORD);

        assertTrue(loginPage.isLoggedIn("login"));
        assertFalse(loginPage.isErrorMessageDisplayed());

    }
}