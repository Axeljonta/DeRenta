package com.EnRenta_Back.repository;

import com.EnRenta_Back.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ICarRepository extends JpaRepository<Car,Long> {

    Optional<Car> findByCarName(String carName);

    @Query(value = "SELECT * FROM cars ORDER BY RAND() LIMIT 6", nativeQuery = true)
    List<Car> findRandomCars();

    @Query("SELECT c FROM Car c LEFT JOIN c.category cat WHERE " +
            "(:query IS NULL OR :query = '' OR " +
            "LOWER(c.carName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(cat.name) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<Car> searchByNameOrCategory(@Param("query") String query);

    @Query("SELECT DISTINCT c.carName FROM Car c WHERE " +
            "LOWER(c.carName) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<String> findNameSuggestions(@Param("query") String query);

    @Query("SELECT DISTINCT c FROM Car c LEFT JOIN c.category cat WHERE " +
            "(:query IS NULL OR :query = '' OR " +
            "LOWER(c.carName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(cat.name) LIKE LOWER(CONCAT('%', :query, '%'))) AND " +
            "NOT EXISTS (" +
            "   SELECT r FROM Reservation r WHERE r.car = c " +
            "   AND r.status <> 'CANCELLED' " +
            "   AND r.startDate <= :endDate AND r.endDate >= :startDate" +
            ")")
    List<Car> searchAvailableCars(
            @Param("query") String query,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

}


