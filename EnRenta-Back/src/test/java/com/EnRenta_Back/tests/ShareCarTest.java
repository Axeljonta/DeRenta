package com.EnRenta_Back.tests;

import com.EnRenta_Back.BaseTest;
import com.EnRenta_Back.POM.ShareCarPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ShareCarTest extends BaseTest {

    @Test
    public void shareCarModalFlowTest() {
        String carDetailUrl = "http://localhost:5173/cars/4";
        driver.get(carDetailUrl);

        ShareCarPage sharePage = new ShareCarPage(driver);

        // Abre el modal y verifica que esté visible con la URL correcta
        sharePage.openShareModal();
        assertTrue(sharePage.isModalOpen(), "El modal de compartir debería estar abierto.");
        assertEquals(carDetailUrl, sharePage.getShareUrl(), "La URL a compartir no coincide.");

        // Selecciona otra red social y verifica el estado activo
        sharePage.selectNetwork("X / Twitter");
        assertTrue(sharePage.isNetworkSelected("X / Twitter"),
                "La red social 'X / Twitter' debería quedar seleccionada.");

        // Edita el mensaje personalizado y verifica el valor
        String customMessage = "Probando compartir vehículo desde Selenium";
        sharePage.setCustomMessage(customMessage);
        assertEquals(customMessage, sharePage.getCustomMessage(),
                "El mensaje personalizado no se actualizó correctamente.");

        // Hace clic en Copiar y verifica la confirmación visual
        String copyText = sharePage.clickCopyButton();
        assertTrue(copyText.contains("Copiado"), "El botón debería cambiar su texto a 'Copiado'.");

        // Cierra el modal con el botón Cancelar
        sharePage.closeModalWithCancel();
    }
}