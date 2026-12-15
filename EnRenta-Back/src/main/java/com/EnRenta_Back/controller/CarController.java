package com.EnRenta_Back.controller;


import com.EnRenta_Back.dto.CarRequestDTO;
import com.EnRenta_Back.dto.CarResponseDTO;
import com.EnRenta_Back.dto.ReservationResponseDTO;
import com.EnRenta_Back.service.ICarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/cars")
@RequiredArgsConstructor
public class CarController {

    private final ICarService carService;

    // Endpoint GET random
    @GetMapping("/random")
    public ResponseEntity<List<CarResponseDTO>> findRandomCars() {
        return ResponseEntity.ok(carService.findRandomCars());
    }

    // Endpoint GET all
    @GetMapping("/modelos")
    public ResponseEntity<List<CarResponseDTO>> findAll() {
        return ResponseEntity.ok(carService.findAll());
    }

    // Endpoint GET name
    @GetMapping(params = "carName")
    public ResponseEntity<CarResponseDTO> findByCarName(@RequestParam String carName) {
        return carService.findByCarName(carName)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Endpoint GET por id
    @GetMapping("/{id}")
    public ResponseEntity<CarResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(carService.findById(id));
    }

    // Endpoint POST (Creación con validaciones @Valid)
    @PostMapping
    public ResponseEntity<CarResponseDTO> save(@Valid @RequestBody CarRequestDTO request) {
        CarResponseDTO saved = carService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Endpoint PUT (Actualización pasando ID explícito y payload validado)
    @PutMapping("/{id}")
    public ResponseEntity<CarResponseDTO> update(@PathVariable Long id, @Valid @RequestBody CarRequestDTO request) {
        CarResponseDTO updatedCar = carService.update(id, request);
        return ResponseEntity.ok(updatedCar);
    }

    // Endpoint DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        carService.delete(id);
        return ResponseEntity.noContent().build();
    }

    //Endpoint para busqueda
    @GetMapping("/suggestions")
    public ResponseEntity<List<String>> getSuggestions(@RequestParam(required = false) String query) {
        return ResponseEntity.ok(carService.getSuggestions(query));
    }

    @GetMapping("/search")
    public ResponseEntity<List<CarResponseDTO>> searchCars(@RequestParam(required = false) String query) {
        return ResponseEntity.ok(carService.searchCars(query));
    }

    @GetMapping("/{id}/occupied-dates")
    public ResponseEntity<List<ReservationResponseDTO>> getOccupiedDates(@PathVariable Long id) {
        return ResponseEntity.ok(carService.getOccupiedDateRanges(id));
    }

    @GetMapping("/search/available")
    public ResponseEntity<List<CarResponseDTO>> searchAvailableCars(
            @RequestParam(required = false) String query,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        return ResponseEntity.ok(carService.searchAvailableCars(query, startDate, endDate));
    }
}
