package com.EnRenta_Back.service.implement;

import com.EnRenta_Back.dto.CarResponseDTO;
import com.EnRenta_Back.entity.Car;
import com.EnRenta_Back.entity.Favorite;
import com.EnRenta_Back.entity.User;
import com.EnRenta_Back.mapper.CarMapper;
import com.EnRenta_Back.repository.ICarRepository;
import com.EnRenta_Back.repository.IFavoriteRepository;
import com.EnRenta_Back.repository.IUserRepository;
import com.EnRenta_Back.service.IFavoriteService;
import com.EnRenta_Back.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements IFavoriteService {

    private final IFavoriteRepository favoriteRepository;
    private final IUserRepository userRepository;
    private final ICarRepository carRepository;
    private final CarMapper carMapper;

    @Override
    @Transactional(readOnly = true)
    public List<CarResponseDTO> getFavoritesByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }

        return favoriteRepository.findAllByUserIdWithCar(userId)
                .stream()
                .map(fav -> carMapper.toResponseDTO(fav.getCar()))
                .toList();
    }

    @Override
    @Transactional
    public Map<String, Object> toggleFavorite(Long userId, Long carId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " + carId));

        Optional<Favorite> existing = favoriteRepository.findByUserIdAndCarId(userId, carId);

        boolean isFavorite;
        if (existing.isPresent()) {
            favoriteRepository.delete(existing.get());
            isFavorite = false;
        } else {
            Favorite favorite = new Favorite();
            favorite.setUser(user);
            favorite.setCar(car);
            favoriteRepository.save(favorite);
            isFavorite = true;
        }

        return Map.of(
                "carId", carId,
                "isFavorite", isFavorite
        );
    }

    @Override
    @Transactional
    public void removeFavorite(Long userId, Long carId) {
        if (!favoriteRepository.existsByUserIdAndCarId(userId, carId)) {
            throw new ResourceNotFoundException("Favorite not found for user " + userId + " and car " + carId);
        }
        favoriteRepository.deleteByUserIdAndCarId(userId, carId);
    }
}