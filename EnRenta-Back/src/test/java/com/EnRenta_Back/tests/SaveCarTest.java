package com.EnRenta_Back.tests;

import com.EnRenta_Back.BaseTest;
import com.EnRenta_Back.POM.AdminSaveCarPage;
import com.EnRenta_Back.testdata.TestData;
import org.junit.jupiter.api.Test;

import static com.EnRenta_Back.testdata.TestData.*;
import static org.junit.Assert.assertTrue;

public class SaveCarTest extends BaseTest {

    @Test
    public void saveCarTest() {
        AdminSaveCarPage adminSaveCarPage = new AdminSaveCarPage(driver);

        driver.get(TestData.ADMIN_SAVE_CAR);

        adminSaveCarPage.fillCarForm(
                TestData.TEST_BRAND,
                TestData.TEST_DESCRIPTION,
                TestData.TEST_URL,
                TestData.CATEGORY
        );
        adminSaveCarPage.submitForm();

        assertTrue(adminSaveCarPage.isCarSavedOrDuplicateErrorDisplayed());
    }
}