package com.EnRenta_Back.service;

import com.EnRenta_Back.dto.CarRequestDTO;
import com.EnRenta_Back.dto.CarResponseDTO;
import com.EnRenta_Back.dto.ReservationResponseDTO;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ICarService {

    // Métodos de Lectura
    CarResponseDTO findById(Long id);
    Optional<CarResponseDTO> findByCarName(String carName);
    List<CarResponseDTO> findAll();
    List<CarResponseDTO> findRandomCars();

    // Métodos de Escritura
    CarResponseDTO save(CarRequestDTO carDTO);
    CarResponseDTO update(Long id, CarRequestDTO carDTO); // 💡 Recomendado pasar el ID explícito

    // Métodos de Eliminación
    void delete(Long id);

    //Metodos de busqueda
    List<CarResponseDTO> searchCars(String query);
    List<String> getSuggestions(String query);
    List<CarResponseDTO> searchAvailableCars(String query, LocalDate startDate, LocalDate endDate);

    //Metodos de fechas
    List<ReservationResponseDTO> getOccupiedDateRanges(Long carId);
}
