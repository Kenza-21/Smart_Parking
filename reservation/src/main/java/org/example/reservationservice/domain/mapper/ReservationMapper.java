package org.example.reservationservice.domain.mapper;

import org.example.reservationservice.domain.dto.reservation.ReservationCreateUpdateDTO;
import org.example.reservationservice.domain.dto.reservation.ReservationReadDTO;
import org.example.reservationservice.domain.entities.Reservation;
import org.example.reservationservice.domain.entities.User;
import org.example.reservationservice.domain.entities.Vehicule;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {

    public ReservationReadDTO toReadDTO(Reservation reservation) {
        if (reservation == null) {
            return null;
        }

        return ReservationReadDTO.builder()
                .id(reservation.getId())
                .reservationId(reservation.getReservationId())
                .userId(reservation.getUser().getId())
                .userEmail(reservation.getUser().getEmail())
                .vehicleId(reservation.getVehicle().getId())
                .vehicleLicensePlate(reservation.getVehicle().getLicensePlate())
                .spotId(reservation.getSpotId())
                .startTime(reservation.getStartTime())
                .endTime(reservation.getEndTime())
                .status(reservation.getStatus())
                .createdAt(reservation.getCreatedAt())
                .updatedAt(reservation.getUpdatedAt())
                .build();
    }

    public Reservation toEntity(ReservationCreateUpdateDTO dto, User user, Vehicule vehicle) {
        if (dto == null || user == null || vehicle == null) {
            return null;
        }

        return Reservation.builder()
                .reservationId(dto.getReservationId())
                .user(user)
                .vehicle(vehicle)
                .spotId(dto.getSpotId())
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .status(dto.getStatus() != null ? dto.getStatus() : org.example.reservationservice.domain.enums.ReservationStatus.PENDING)
                .build();
    }

    public void updateEntityFromDTO(ReservationCreateUpdateDTO dto, Reservation reservation) {
        if (dto == null || reservation == null) {
            return;
        }

        reservation.setSpotId(dto.getSpotId());
        reservation.setStartTime(dto.getStartTime());
        reservation.setEndTime(dto.getEndTime());
        if (dto.getStatus() != null) {
            reservation.setStatus(dto.getStatus());
        }
    }
}