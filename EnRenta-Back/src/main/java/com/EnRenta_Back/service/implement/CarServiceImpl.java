package com.EnRenta_Back.service.implement;

import com.EnRenta_Back.dto.CarImageRequestDTO;
import com.EnRenta_Back.dto.CarRequestDTO;
import com.EnRenta_Back.dto.CarResponseDTO;
import com.EnRenta_Back.dto.ReservationResponseDTO;
import com.EnRenta_Back.entity.Car;
import com.EnRenta_Back.entity.CarImages;
import com.EnRenta_Back.entity.Category;
import com.EnRenta_Back.entity.Feature;
import com.EnRenta_Back.mapper.CarMapper;
import com.EnRenta_Back.repository.ICarRepository;
import com.EnRenta_Back.repository.ICategoryRepository;
import com.EnRenta_Back.repository.IFeatureRepository;
import com.EnRenta_Back.repository.IReservationRepository;
import com.EnRenta_Back.service.ICarService;
import com.EnRenta_Back.exception.ResourceNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements ICarService {

    private final ICarRepository carRepository;
    private final IFeatureRepository featureRepository;
    private final ICategoryRepository categoryRepository;
    private final CarMapper carMapper;
    private final IReservationRepository reservationRepository;

    @Override
    @Transactional(readOnly = true)
    public CarResponseDTO findById(Long id) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " + id));

        return carMapper.toResponseDTO(car);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CarResponseDTO> findByCarName(String carName) {
        return carRepository.findByCarName(carName)
                .map(carMapper::toResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CarResponseDTO> findRandomCars() {
        List<Car> cars = carRepository.findRandomCars();
        return cars.stream()
                .map(carMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CarResponseDTO> findAll() {
        List<Car> cars = carRepository.findAll();
        return cars.stream()
                .map(carMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional
    public CarResponseDTO save(CarRequestDTO carDTO) {
        // 1. Convertimos DTO Request -> Entity
        Car car = carMapper.toEntity(carDTO);

        // verifica que no haya nombre duplicado
        if (carRepository.findByCarName(carDTO.getCarName()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un vehículo con ese nombre.");
        }

        // 2. Buscar y asignar la categoría a partir del ID recibido en el DTO
        if (carDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(carDTO.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + carDTO.getCategoryId()));
            car.setCategory(category);
        } else {
            car.setCategory(null);
        }

        // 3. Establecer la relación bidireccional con las imágenes
        if (car.getCarImages() != null) {
            car.getCarImages().forEach(image -> image.setCar(car));
        }

        // 4. Buscar y asignar las características a partir de los IDs recibidos
        if (carDTO.getFeatureIds() != null && !carDTO.getFeatureIds().isEmpty()) {
            List<Feature> features = featureRepository.findAllById(carDTO.getFeatureIds());
            car.setFeatures(features);
        } else {
            car.setFeatures(new ArrayList<>());
        }

        // 5. Guardamos en la base de datos
        Car savedCar = carRepository.save(car);

        // 6. Devolvemos el DTO Response con los datos guardados
        return carMapper.toResponseDTO(savedCar);
    }

    @Override
    @Transactional
    public CarResponseDTO update(Long id, CarRequestDTO carDTO) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " + id));

        car.setCarName(carDTO.getCarName());
        car.setCarDescription(carDTO.getCarDescription());
        car.setPricePerDay(carDTO.getPricePerDay());

        if (carDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(carDTO.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + carDTO.getCategoryId()));
            car.setCategory(category);
        } else {
            car.setCategory(null);
        }

        // Actualización de la lista de imágenes
        if (carDTO.getImages() != null) {
            car.getCarImages().clear();
            for (CarImageRequestDTO imgDTO : carDTO.getImages()) {
                CarImages image = new CarImages();
                image.setImageUrl(imgDTO.getImageUrl());
                image.setMainImage(imgDTO.getMainImage());
                image.setCar(car);
                car.getCarImages().add(image);
            }
        }

        // Actualización de la lista de características (features)
        if (carDTO.getFeatureIds() != null) {
            List<Feature> features = featureRepository.findAllById(carDTO.getFeatureIds());
            car.setFeatures(features);
        }

        Car updatedCar = carRepository.save(car);

        return carMapper.toResponseDTO(updatedCar);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!carRepository.existsById(id)) {
            throw new ResourceNotFoundException("Car not found with id: " + id);
        }
        carRepository.deleteById(id);
    }

    @Override
    public List<CarResponseDTO> searchCars(String query) {
        String cleanQuery = (query != null) ? query.trim() : null;
        List<Car> cars = carRepository.searchByNameOrCategory(cleanQuery);
        return carMapper.toResponseDTOList(cars);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CarResponseDTO> searchAvailableCars(String query, LocalDate startDate, LocalDate endDate) {
        String cleanQuery = (query != null) ? query.trim() : null;
        List<Car> cars = carRepository.searchAvailableCars(cleanQuery, startDate, endDate);
        return carMapper.toResponseDTOList(cars);
    }

    @Override
    public List<String> getSuggestions(String query) {
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return carRepository.findNameSuggestions(query.trim())
                .stream()
                .limit(8)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> getOccupiedDateRanges(Long carId) {
        if (!carRepository.existsById(carId)) {
            throw new ResourceNotFoundException("Car not found with id: " + carId);
        }

        return reservationRepository.findActiveReservationsByCarId(carId, LocalDate.now())
                .stream()
                .map(r -> new ReservationResponseDTO(r.getStartDate(), r.getEndDate()))
                .toList();
    }
}
