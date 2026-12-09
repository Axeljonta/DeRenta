package com.EnRenta_Back.service.implement;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendRegistrationConfirmation(String toEmail, String username) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("¡Bienvenido a DeRenta - Registro exitoso!");
        message.setText(
                "Hola " + username + ",\n\n" +
                        "Te confirmamos que tu registro se ha completado con éxito.\n\n" +
                        "Tus datos registrados:\n" +
                        "- Usuario / Nombre: " + username + "\n" +
                        "- Correo electrónico: " + toEmail + "\n\n" +
                        "Ya puedes iniciar sesión en tu cuenta haciendo clic en el siguiente enlace:\n" +
                        "http://localhost:5173/login\n\n" +
                        "¡Gracias por unirte!"
        );
        mailSender.send(message);
    }

    public void resendRegistrationConfirmation(String toEmail, String username) {
        sendRegistrationConfirmation(toEmail, username);
    }
}
