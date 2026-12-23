package com.EnRenta_Back.service;

import com.EnRenta_Back.dto.ReservationRequestDTO;
import com.EnRenta_Back.dto.ReservationResponseDTO;
import com.EnRenta_Back.dto.UserReservationResponseDTO;

import java.util.List;

public interface IReservationService {

    ReservationResponseDTO createReservation(ReservationRequestDTO request);

    List<UserReservationResponseDTO> getReservationsByUser(Long userId);

    List<ReservationResponseDTO> getReservedDatesByCar(Long carId);

    void cancelReservation(Long reservationId, Long userId);
}
