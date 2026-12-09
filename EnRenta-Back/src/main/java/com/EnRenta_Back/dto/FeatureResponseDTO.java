package com.EnRenta_Back.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeatureResponseDTO {
    private Long id;
    private String featureName;
    private String featureIcon;
}
