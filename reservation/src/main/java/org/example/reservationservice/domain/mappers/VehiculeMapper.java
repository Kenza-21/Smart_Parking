package org.example.reservationservice.domain.mappers;


import org.example.reservationservice.domain.dto.vehicule.VehiculeCreateUpdateDTO;
import org.example.reservationservice.domain.dto.vehicule.VehiculeReadDTO;
import org.example.reservationservice.domain.entities.User;
import org.example.reservationservice.domain.entities.Vehicule;
import org.mapstruct.*;

import java.util.Set;

@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING
)
public interface VehiculeMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeCreateUpdateDTO vehiculeCreateUpdateDTO);

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userEmail", source = "user.email")
    VehiculeReadDTO toReadDTO(Vehicule vehicule);

    Set<VehiculeReadDTO> toReadDTOSet(Set<Vehicule> vehicules);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule partialUpdate(VehiculeCreateUpdateDTO vehiculeCreateUpdateDTO, @MappingTarget Vehicule vehicule);

    // Méthode utilitaire pour mapper l'ID user vers l'entité User
    default User mapUserIdToUser(Long userId) {
        if (userId == null) {
            return null;
        }
        return User.builder().id(userId).build();
    }
}