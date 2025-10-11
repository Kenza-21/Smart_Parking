package org.example.reservationservice.domain.mappers;

import org.example.reservationservice.domain.dto.user.UserCreateUpdateDTO;
import org.example.reservationservice.domain.dto.user.UserReadDTO;
import org.example.reservationservice.domain.entities.User;
import org.mapstruct.*;

import java.util.Set;

@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING
)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "vehicles", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    User toEntity(UserCreateUpdateDTO userCreateUpdateDTO);

    UserReadDTO toReadDTO(User user);

    Set<UserReadDTO> toReadDTOSet(Set<User> users);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "vehicles", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    User partialUpdate(UserCreateUpdateDTO userCreateUpdateDTO, @MappingTarget User user);
}