package com.Geetha.digitalLibrary.service;

import com.Geetha.digitalLibrary.dto.UserDTO;
import com.Geetha.digitalLibrary.entity.User;
import com.Geetha.digitalLibrary.mapper.UserMapper;
import com.Geetha.digitalLibrary.repository.jpa.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // Get all users
    public List<UserDTO> getAll() {
        return userMapper.toDtoList(userRepository.findAll());
    }

    // Get user by ID
    public UserDTO getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id " + id));
        return userMapper.toDto(user);
    }

    // Add a new user
    public UserDTO addUser(UserDTO userDTO) {
        // Check if email already exists
        userRepository.findByEmail(userDTO.getEmail()).ifPresent(u -> {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists");
        });

        // Convert DTO → Entity, save, then return DTO
        User user = userMapper.toEntity(userDTO);
        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }

    // Update existing user
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id " + id));

        // Check for email change
        if (!existingUser.getEmail().equals(userDTO.getEmail())) {
            userRepository.findByEmail(userDTO.getEmail()).ifPresent(u -> {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists");
            });
            existingUser.setEmail(userDTO.getEmail());
        }

        // Update other fields
        existingUser.setFirstName(userDTO.getFirstName());
        existingUser.setLastName(userDTO.getLastName());
        existingUser.setDateOfBirth(userDTO.getDateOfBirth());
        existingUser.setSubscriptionType(userDTO.getSubscriptionType());

        // Save and return DTO
        User updatedUser = userRepository.save(existingUser);
        return userMapper.toDto(updatedUser);
    }

    // Delete a user
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id " + id);
        }
        userRepository.deleteById(id);
    }
}
