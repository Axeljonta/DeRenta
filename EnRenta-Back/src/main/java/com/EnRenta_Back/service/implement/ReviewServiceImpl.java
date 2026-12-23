package com.EnRenta_Back.service.implement;

import com.EnRenta_Back.dto.CarRatingSummaryDTO;
import com.EnRenta_Back.dto.ReviewRequestDTO;
import com.EnRenta_Back.dto.ReviewResponseDTO;
import com.EnRenta_Back.entity.Car;
import com.EnRenta_Back.entity.Review;
import com.EnRenta_Back.entity.User;
import com.EnRenta_Back.repository.ICarRepository;
import com.EnRenta_Back.repository.IReviewRepository;
import com.EnRenta_Back.repository.IUserRepository;
import com.EnRenta_Back.service.IReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements IReviewService {

    private final IReviewRepository reviewRepository;
    private final ICarRepository carRepository;
    private final IUserRepository userRepository;

    @Override
    public ReviewResponseDTO createOrUpdateReview(ReviewRequestDTO request) {
        Car car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado."));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado."));

        if (user.getRole() != null && !"USER".equalsIgnoreCase(user.getRole().name())) {
            throw new RuntimeException("Solo los usuarios pueden dejar reseñas.");
        }

        Review review = reviewRepository
                .findByCarIdAndUserId(car.getId(), user.getId())
                .orElseGet(() -> Review.builder()
                        .car(car)
                        .user(user)
                        .build());

        review.setRating(request.getRating());
        review.setComment(request.getComment());

        Review saved = reviewRepository.save(review);

        return mapToDTO(saved);
    }

    @Override
    public CarRatingSummaryDTO getReviewsByCar(Long carId) {
        List<ReviewResponseDTO> reviews = reviewRepository
                .findByCarIdOrderByCreatedAtDesc(carId)
                .stream()
                .map(this::mapToDTO)
                .toList();

        Double average = reviewRepository.findAverageRatingByCarId(carId);
        double roundedAvg = average != null ? Math.round(average * 10.0) / 10.0 : 0.0;
        long total = reviewRepository.countByCarId(carId);

        return new CarRatingSummaryDTO(roundedAvg, total, reviews);
    }

    private ReviewResponseDTO mapToDTO(Review r) {
        String userName = (r.getUser().getFirstName() != null && !r.getUser().getFirstName().isBlank())
                ? r.getUser().getFirstName()
                : r.getUser().getEmail();

        return new ReviewResponseDTO(
                r.getId(),
                r.getCar().getId(),
                r.getUser().getId(),
                userName,
                r.getRating(),
                r.getComment(),
                r.getCreatedAt()
        );
    }
}