package com.EnRenta_Back.service;


import com.EnRenta_Back.dto.CarRatingSummaryDTO;
import com.EnRenta_Back.dto.ReviewRequestDTO;
import com.EnRenta_Back.dto.ReviewResponseDTO;

public interface IReviewService {
    ReviewResponseDTO createOrUpdateReview(ReviewRequestDTO request);
    CarRatingSummaryDTO getReviewsByCar(Long carId);
}