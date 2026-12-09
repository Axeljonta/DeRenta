package com.EnRenta_Back.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarImageResponseDTO {

    private Long id;
    private String imageUrl;
    private Boolean mainImage;
}
