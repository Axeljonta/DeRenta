package com.EnRenta_Back.tests;
import com.EnRenta_Back.BaseTest;
import com.EnRenta_Back.testdata.TestData;
import org.junit.Assert;
import org.junit.jupiter.api.Test;
import com.EnRenta_Back.POM.AdminSaveCarPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CategorizeCarTest extends BaseTest {

    @Test
    public void categorizeCarTest() {
        AdminSaveCarPage adminSaveCarPage = new AdminSaveCarPage(driver);

        driver.get(TestData.ADMIN_SAVE_CAR);

        adminSaveCarPage.fillCarForm(
                TestData.TEST_BRAND,
                TestData.TEST_DESCRIPTION,
                TestData.TEST_URL,
                TestData.CATEGORY
        );
        adminSaveCarPage.submitForm();

        Assert.assertTrue(adminSaveCarPage.isCarSavedOrDuplicateErrorDisplayed());
    }
}