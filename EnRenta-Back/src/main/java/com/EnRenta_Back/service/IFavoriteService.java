package com.EnRenta_Back.service;
import com.EnRenta_Back.dto.CarResponseDTO;

import java.util.List;
import java.util.Map;

public interface IFavoriteService {

    List<CarResponseDTO> getFavoritesByUserId(Long userId);

    Map<String, Object> toggleFavorite(Long userId, Long carId);

    void removeFavorite(Long userId, Long carId);
}