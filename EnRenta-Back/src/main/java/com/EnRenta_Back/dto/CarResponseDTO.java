package com.EnRenta_Back.dto;

import com.EnRenta_Back.entity.Category;
import com.EnRenta_Back.entity.Feature;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarResponseDTO {
    private Long id;
    private String carName;
    private String carDescription;
    private List<CarImageResponseDTO> images;
    private String mainImageUrl;
    private BigDecimal pricePerDay;
    private CategoryResponseDTO category;
    private List<FeatureResponseDTO > features;
}
