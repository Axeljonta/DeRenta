package com.EnRenta_Back.controller;
import com.EnRenta_Back.dto.CarResponseDTO;
import com.EnRenta_Back.service.IFavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users/{userId}/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final IFavoriteService favoriteService;

    @GetMapping
    public ResponseEntity<List<CarResponseDTO>> getFavorites(@PathVariable Long userId) {
        return ResponseEntity.ok(favoriteService.getFavoritesByUserId(userId));
    }

    @PostMapping("/{carId}/toggle")
    public ResponseEntity toggleFavorite(
            @PathVariable Long userId,
            @PathVariable Long carId
    ) {
        return ResponseEntity.ok(favoriteService.toggleFavorite(userId, carId));
    }

    @DeleteMapping("/{carId}")
    public ResponseEntity<Void> removeFavorite(
            @PathVariable Long userId,
            @PathVariable Long carId
    ) {
        favoriteService.removeFavorite(userId, carId);
        return ResponseEntity.noContent().build();
    }
}