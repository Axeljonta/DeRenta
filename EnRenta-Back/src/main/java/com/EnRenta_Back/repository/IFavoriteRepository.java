package com.EnRenta_Back.repository;

import com.EnRenta_Back.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IFavoriteRepository extends JpaRepository<Favorite, Long> {

    @Query("SELECT f FROM Favorite f JOIN FETCH f.car WHERE f.user.id = :userId ORDER BY f.id DESC")
    List<Favorite> findAllByUserIdWithCar(@Param("userId") Long userId);

    Optional<Favorite> findByUserIdAndCarId(Long userId, Long carId);

    boolean existsByUserIdAndCarId(Long userId, Long carId);

    void deleteByUserIdAndCarId(Long userId, Long carId);
}