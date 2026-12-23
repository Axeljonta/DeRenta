package com.EnRenta_Back.service.implement;

import com.EnRenta_Back.dto.ReservationRequestDTO;
import com.EnRenta_Back.dto.ReservationResponseDTO;
import com.EnRenta_Back.entity.Car;
import com.EnRenta_Back.entity.Reservation;
import com.EnRenta_Back.entity.User;
import com.EnRenta_Back.repository.ICarRepository;
import com.EnRenta_Back.repository.IReservationRepository;
import com.EnRenta_Back.repository.IUserRepository;
import com.EnRenta_Back.service.IReservationService;
import com.EnRenta_Back.dto.UserReservationResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final ICarRepository carRepository;
    private final IUserRepository userRepository;
    private final EmailService emailService;

    @Override
    public ReservationResponseDTO createReservation(ReservationRequestDTO request) {
        Car car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new RuntimeException("La fecha de devolución no puede ser anterior a la de retiro");
        }

        Reservation reservation = new Reservation();
        reservation.setCar(car);
        reservation.setUser(user);
        reservation.setStartDate(request.getStartDate());
        reservation.setEndDate(request.getEndDate());

        Reservation saved = reservationRepository.save(reservation);

        long days = ChronoUnit.DAYS.between(saved.getStartDate(), saved.getEndDate());
        if (days <= 0) days = 1; // mínimo 1 día
        String totalPrice = (car.getPricePerDay() != null)
                ? car.getPricePerDay().multiply(BigDecimal.valueOf(days)).toPlainString()
                : "A confirmar";

        if (reservationRepository.existsOverlappingReservation(
                car.getId(), request.getStartDate(), request.getEndDate())) {
            throw new RuntimeException("El vehículo no está disponible en las fechas seleccionadas.");
        }

        try {
            String userName = (user.getFirstName() != null && !user.getFirstName().isBlank())
                    ? user.getFirstName()
                    : user.getEmail();

            emailService.sendReservationConfirmation(
                    user.getEmail(),
                    userName,
                    car.getCarName(),
                    saved.getStartDate().toString(),
                    saved.getEndDate().toString(),
                    "A coordinar", // si luego agregás city a Reservation/Request, pasás request.getCity()
                    totalPrice,
                    "WhatsApp / Soporte DeRenta: +54 9 11 1234-5678 | Email: soporte@derenta.com"
            );
        } catch (Exception e) {
            System.err.println("Error al enviar el correo de confirmación de reserva: " + e.getMessage());
        }

        return new ReservationResponseDTO(saved.getStartDate(), saved.getEndDate());
    }

    @Override
    public List<UserReservationResponseDTO> getReservationsByUser(Long userId) {
        return reservationRepository.findByUserIdOrderByStartDateDesc(userId)
                .stream()
                .map(res -> {
                    Car car = res.getCar();
                    String mainImage = (car.getCarImages() != null && !car.getCarImages().isEmpty())
                            ? car.getCarImages().get(0).getImageUrl()
                            : null;
                    String categoryName = car.getCategory() != null ? car.getCategory().getName() : null;

                    return new UserReservationResponseDTO(
                            res.getId(),
                            car.getId(),
                            car.getCarName(),
                            mainImage,
                            categoryName,
                            res.getStartDate(),
                            res.getEndDate(),
                            car.getPricePerDay(),
                            res.getStatus()
                    );
                })
                .toList();
    }

    @Override
    public List<ReservationResponseDTO> getReservedDatesByCar(Long carId) {
        return reservationRepository.findActiveReservationsByCarId(carId, LocalDate.now())
                .stream()
                .map(res -> new ReservationResponseDTO(res.getStartDate(), res.getEndDate()))
                .toList();
    }

    @Override
    public void cancelReservation(Long reservationId, Long userId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada."));

        if (!reservation.getUser().getId().equals(userId)) {
            throw new RuntimeException("No tenés permiso para cancelar esta reserva.");
        }

        if ("CANCELLED".equalsIgnoreCase(reservation.getStatus())) {
            throw new RuntimeException("La reserva ya se encuentra cancelada.");
        }

        reservation.setStatus("CANCELLED"); // si usás un Enum: ReservationStatus.CANCELLED
        reservationRepository.save(reservation);
    }

}