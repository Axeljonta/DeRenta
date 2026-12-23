package com.EnRenta_Back.controller;

import com.EnRenta_Back.dto.ReservationRequestDTO;
import com.EnRenta_Back.dto.ReservationResponseDTO;
import com.EnRenta_Back.dto.UserReservationResponseDTO;
import com.EnRenta_Back.service.IReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @PostMapping
    public ResponseEntity<ReservationResponseDTO> createReservation(
            @Valid @RequestBody ReservationRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reservationService.createReservation(request));
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserReservationResponseDTO>> getReservationsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(reservationService.getReservationsByUser(userId));
    }

    @GetMapping("/car/{carId}")
    public ResponseEntity<List<ReservationResponseDTO>> getReservedDatesByCar(@PathVariable Long carId) {
        return ResponseEntity.ok(reservationService.getReservedDatesByCar(carId));
    }

    @PutMapping("/{reservationId}/cancel")
    public ResponseEntity<String> cancelReservation(
            @PathVariable Long reservationId,
            @RequestParam Long userId) {
        reservationService.cancelReservation(reservationId, userId);
        return ResponseEntity.ok("Reserva cancelada correctamente.");
    }
}