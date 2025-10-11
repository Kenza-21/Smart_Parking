package org.example.reservationservice.domain.mapper;

import org.example.reservationservice.domain.dto.vehicule.VehiculeCreateUpdateDTO;
import org.example.reservationservice.domain.dto.vehicule.VehiculeReadDTO;
import org.example.reservationservice.domain.entities.User;
import org.example.reservationservice.domain.entities.Vehicule;
import org.springframework.stereotype.Component;

@Component
public class VehiculeMapper {

    public VehiculeReadDTO toReadDTO(Vehicule vehicule) {
        if (vehicule == null) {
            return null;
        }

        return VehiculeReadDTO.builder()
                .id(vehicule.getId())
                .userId(vehicule.getUser().getId())
                .userEmail(vehicule.getUser().getEmail())
                .licensePlate(vehicule.getLicensePlate())
                .make(vehicule.getMake())
                .model(vehicule.getModel())
                .createdAt(vehicule.getCreatedAt())
                .build();
    }

    public Vehicule toEntity(VehiculeCreateUpdateDTO dto, User user) {
        if (dto == null || user == null) {
            return null;
        }

        return Vehicule.builder()
                .user(user)
                .licensePlate(dto.getLicensePlate())
                .make(dto.getMake())
                .model(dto.getModel())
                .build();
    }

    public void updateEntityFromDTO(VehiculeCreateUpdateDTO dto, Vehicule vehicule) {
        if (dto == null || vehicule == null) {
            return;
        }

        vehicule.setMake(dto.getMake());
        vehicule.setModel(dto.getModel());
    }
}