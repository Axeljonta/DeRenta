package com.EnRenta_Back.controller;

import com.EnRenta_Back.dto.CarRatingSummaryDTO;
import com.EnRenta_Back.dto.ReviewRequestDTO;
import com.EnRenta_Back.dto.ReviewResponseDTO;
import com.EnRenta_Back.service.IReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final IReviewService reviewService;

    @PostMapping
    public ResponseEntity<ReviewResponseDTO> createOrUpdateReview(
            @Valid @RequestBody ReviewRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reviewService.createOrUpdateReview(request));
    }

    @GetMapping("/car/{carId}")
    public ResponseEntity<CarRatingSummaryDTO> getReviewsByCar(@PathVariable Long carId) {
        return ResponseEntity.ok(reviewService.getReviewsByCar(carId));
    }
}