package com.EnRenta_Back.tests;

import com.EnRenta_Back.BaseTest;
import com.EnRenta_Back.POM.AdminCarList;
import com.EnRenta_Back.POM.AdminSaveCarPage;
import com.EnRenta_Back.testdata.TestData;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static com.EnRenta_Back.testdata.TestData.*;
import static org.junit.Assert.assertTrue;

public class SaveCarTest extends BaseTest {

    @Test
    public void saveCarTest() {
        loginAsAdmin();

        AdminSaveCarPage adminSaveCarPage = new AdminSaveCarPage(driver);
        driver.get(TestData.ADMIN_SAVE_CAR);

        adminSaveCarPage.fillCarForm(
                TestData.TEST_BRAND,
                TestData.TEST_DESCRIPTION,
                TestData.TEST_URL,
                TestData.CATEGORY,
                TestData.TEST_PRICE_PER_DAY
        );
        adminSaveCarPage.submitForm();

        assertTrue(adminSaveCarPage.isCarSavedOrDuplicateErrorDisplayed());
    }

    @AfterEach
    public void cleanUp() {
        try {
            driver.get(TestData.ADMIN_CAR_LIST); // la misma URL real que usaste en CategorizeCarTest
            AdminCarList adminCarList = new AdminCarList(driver);
            adminCarList.deleteCarByName(TestData.TEST_BRAND);
        } catch (Exception e) {
            System.err.println("Limpieza de auto omitida o fallida: " + e.getMessage());
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}