package org.example.reservationservice.domain.mapper;

import org.example.reservationservice.domain.dto.user.UserCreateUpdateDTO;
import org.example.reservationservice.domain.dto.user.UserReadDTO;
import org.example.reservationservice.domain.entities.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserReadDTO toReadDTO(User user) {
        if (user == null) {
            return null;
        }

        return UserReadDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .phone(user.getPhone())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }

    public User toEntity(UserCreateUpdateDTO dto) {
        if (dto == null) {
            return null;
        }

        return User.builder()
                .email(dto.getEmail())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .phone(dto.getPhone())
                .build();
    }

    public void updateEntityFromDTO(UserCreateUpdateDTO dto, User user) {
        if (dto == null || user == null) {
            return;
        }

        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setPhone(dto.getPhone());
    }
}