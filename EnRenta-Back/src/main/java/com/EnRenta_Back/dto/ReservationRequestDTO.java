package com.EnRenta_Back.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationRequestDTO {

    @NotNull(message = "El ID del vehículo es obligatorio")
    private Long carId;

    @NotNull(message = "El ID del usuario es obligatorio")
    private Long userId;

    @NotNull(message = "La fecha de retiro es obligatoria")
    @FutureOrPresent(message = "La fecha de retiro no puede ser en el pasado")
    private LocalDate startDate;

    @NotNull(message = "La fecha de devolución es obligatoria")
    private LocalDate endDate;
}