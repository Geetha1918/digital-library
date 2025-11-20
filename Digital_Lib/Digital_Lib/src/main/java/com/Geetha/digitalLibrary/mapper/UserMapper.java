package com.Geetha.digitalLibrary.mapper;

import com.Geetha.digitalLibrary.dto.UserDTO;
import com.Geetha.digitalLibrary.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    // Convert Entity → DTO
    public UserDTO toDto(User user) {
        if (user == null) return null;

        return UserDTO.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .dateOfBirth(user.getDateOfBirth())
                .subscriptionType(user.getSubscriptionType())
                .build();
    }

    // Convert DTO → Entity
    public User toEntity(UserDTO dto) {
        if (dto == null) return null;

        return User.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .dateOfBirth(dto.getDateOfBirth())
                .subscriptionType(dto.getSubscriptionType())
                .build();
    }

    // Convert List<User> → List<UserDTO>
    public List<UserDTO> toDtoList(List<User> users) {
        return users.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
