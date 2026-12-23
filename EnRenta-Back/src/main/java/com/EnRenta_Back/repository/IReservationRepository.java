package com.EnRenta_Back.repository;

import com.EnRenta_Back.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("SELECT r FROM Reservation r WHERE r.car.id = :carId " +
            "AND r.status <> 'CANCELLED' " +
            "AND r.endDate >= :fromDate " +
            "ORDER BY r.startDate ASC")
    List<Reservation> findActiveReservationsByCarId(
            @Param("carId") Long carId,
            @Param("fromDate") LocalDate fromDate
    );

    List<Reservation> findByUserIdOrderByStartDateDesc(Long userId);

    @Query("""
    SELECT COUNT(r) > 0 FROM Reservation r
    WHERE r.car.id = :carId
      AND r.status <> 'CANCELLED'
      AND r.startDate <= :endDate
      AND r.endDate >= :startDate
    """)
    boolean existsOverlappingReservation(
            @Param("carId") Long carId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );
    List<Reservation> findByCarIdAndStatusNot(Long carId, String status);
}