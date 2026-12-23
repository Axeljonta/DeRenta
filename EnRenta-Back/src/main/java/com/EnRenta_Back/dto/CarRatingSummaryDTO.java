package com.EnRenta_Back.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.List;

@Getter
@AllArgsConstructor
public class CarRatingSummaryDTO {
    private Double averageRating;
    private Long totalReviews;
    private List<ReviewResponseDTO> reviews;
}