
package com.cdielts.writing.service;

import com.cdielts.writing.Dto.RegisterRequest;
import com.cdielts.writing.Dto.UserResponseDto;
import com.cdielts.writing.entity.Role;
import com.cdielts.writing.entity.User;
import com.cdielts.writing.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDto getUserById(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"
                        )
                );

        return toDto(user);
    }

    @Override
    @Transactional(readOnly = true)
    //@PreAuthorize("hasRole('ADMIN')")
    public List<UserResponseDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    @Transactional
    public UserResponseDto createUser(
            RegisterRequest request
    ) {

        if (userRepository.existsByUsername(
                request.getUsername()
        )) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exists"
            );
        }

        User user = new User(
                request.getName(),
                request.getUsername(),
                Role.STUDENT,
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        User savedUser = userRepository.save(user);

        return toDto(savedUser);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteUser(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"
                        )
                );

        userRepository.delete(user);

        return ResponseEntity.ok(
                "User deleted successfully"
        );
    }

    @Override
    public UserResponseDto toDto(User user) {

        return new UserResponseDto(
                user.getUuid(),
                user.getName(),
                user.getUsername(),
                user.getUserRole()
        );
    }
}
