package com.EnRenta_Back.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequestDTO {

    @NotBlank(message = "Falta añadir email.")
    @Email
    private String email;

    @NotBlank(message = "Falto añadir contraseña.")
    private String password;

}
