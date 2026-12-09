package com.EnRenta_Back.dto;

import com.EnRenta_Back.entity.Category;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class CarRequestDTO {
    @NotBlank(message = "El nombre del auto es obligatorio")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    private String carName;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 500, message = "La descripción no puede superar los 500 caracteres")
    private String carDescription;

    @NotNull(message = "La categoría es obligatoria")
    private Long categoryId;

    @Valid
    private List<CarImageRequestDTO> images;

    private List<Long> featureIds;
}
