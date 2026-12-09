package com.EnRenta_Back.tests;

import com.EnRenta_Back.BaseTest;
import com.EnRenta_Back.POM.ModelosPage;
import com.EnRenta_Back.testdata.TestData;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertTrue;

public class FilterByCategoryTest extends BaseTest {

    @Test
    public void filterByCategoryTest() {
        ModelosPage modelosPage = new ModelosPage(driver);

        driver.get(TestData.MODELOS_URL);
        modelosPage.selectCategory(TestData.CATEGORY);

        assertTrue(modelosPage.isCategorySelected(TestData.CATEGORY));
        assertTrue(modelosPage.getCountersText().contains("Mostrando"));
        assertTrue(modelosPage.getDisplayedCarsCount() >= 0);
    }
}