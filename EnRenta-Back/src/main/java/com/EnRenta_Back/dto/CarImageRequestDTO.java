package com.EnRenta_Back.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CarImageRequestDTO {
    @NotBlank(message = "La URL de la imagen no puede estar vacía")
    private String imageUrl;
    private Boolean mainImage;
}
