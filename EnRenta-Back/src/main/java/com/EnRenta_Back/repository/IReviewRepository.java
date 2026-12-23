package com.EnRenta_Back.repository;

import com.EnRenta_Back.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface IReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByCarIdOrderByCreatedAtDesc(Long carId);

    Optional<Review> findByCarIdAndUserId(Long carId, Long userId);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.car.id = :carId")
    Double findAverageRatingByCarId(@Param("carId") Long carId);

    long countByCarId(Long carId);
}