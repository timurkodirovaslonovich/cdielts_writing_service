package com.cdielts.writing.service;


import com.cdielts.writing.Dto.RegisterRequest;
import com.cdielts.writing.Dto.UserRequestDto;
import com.cdielts.writing.Dto.UserResponseDto;
import com.cdielts.writing.entity.Role;
import com.cdielts.writing.entity.User;
import com.cdielts.writing.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponseDto getUserById(UUID id) {
        return userRepository.findById(id).map(this::toDto).orElseThrow(() ->
            new NoSuchElementException("User with id " + id + " not found")csdf
        );
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public UserResponseDto createUser(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException(request.getUsername() + " already exists");
        } else {
            User user = new User(
                    request.getName(),
                    request.getUsername(),
                    Role.valueOf(request.getRole().toUpperCase()),
                    request.getPassword()
            );
            userRepository.save(user);
            return toDto(user);
        }
    }


    @Override
    public UserResponseDto toDto(User user) {
        return new  UserResponseDto(
                user.getUuid(),
                user.getName(),
                user.getusername(),
                user.getUserRole()
        );
    }
}
