package com.EnRenta_Back.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserReservationResponseDTO {
    private Long id;
    private Long carId;
    private String carName;
    private String carImage;
    private String categoryName;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal pricePerDay;
    private String status;


}