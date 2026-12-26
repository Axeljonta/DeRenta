package com.EnRenta_Back.tests;

import com.EnRenta_Back.BaseTest;
import com.EnRenta_Back.POM.MyReservationsPage;
import com.EnRenta_Back.POM.ReservationPage;
import com.EnRenta_Back.testdata.TestData;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReservationTest extends BaseTest {


    private final String startDate = LocalDate.now().plusDays(20).toString();
    private final String endDate = LocalDate.now().plusDays(23).toString();

    @Test
    public void createAndCancelReservationTest() {
        loginAsTestUser();

        driver.get("http://localhost:5173/cars/10/reserve");

        ReservationPage reservationPage = new ReservationPage(driver);
        reservationPage.fillReservationForm(
                "Buenos Aires",
                "Reserva automatizada con Selenium",
                startDate,
                endDate
        );

        assertFalse(reservationPage.isDateErrorDisplayed());
        reservationPage.submitReservation();

        assertTrue(reservationPage.isSuccessModalDisplayed());
    }

    @AfterEach
    public void cleanUp() {
        try {
            driver.get("http://localhost:5173/mis-reservas");
            MyReservationsPage myReservationsPage = new MyReservationsPage(driver);
            boolean cancelled = myReservationsPage.cancelFirstActiveReservationByDates(startDate, endDate);
            System.out.println("Reserva cancelada en limpieza: " + cancelled);
        } catch (Exception e) {
            System.err.println("Limpieza de reserva omitida o fallida: " + e.getMessage());
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}