package com.EnRenta_Back.tests;

import com.EnRenta_Back.BaseTest;
import com.EnRenta_Back.POM.CarDetailPage;
import com.EnRenta_Back.POM.HomePage;
import org.junit.jupiter.api.Test;

import static com.EnRenta_Back.testdata.TestData.HOME_URL;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NavigationTest extends BaseTest {
    @Test
    public void navigationTest(){
        HomePage homePage = new HomePage(driver);
        CarDetailPage carDetailPage = new CarDetailPage(driver);

        //abre url del home
        homePage.navigateTo(HOME_URL);
        //selecciona primer carCard para ir al la pagina carDetail
        homePage.selectFirstCar();
        //chequeamos si viajo correctamente
        assertTrue(carDetailPage.isLoaded(),"La vista o url no cargo correctamente");






    }
}
