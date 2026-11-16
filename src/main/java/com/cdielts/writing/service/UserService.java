package com.cdielts.writing.service;

import com.cdielts.writing.Dto.RegisterRequest;
import com.cdielts.writing.Dto.UserRequestDto;
import com.cdielts.writing.Dto.UserResponseDto;
import com.cdielts.writing.entity.User;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponseDto getUserById(UUID id);
    List<UserResponseDto> getAllUsers();
    UserResponseDto createUser(RegisterRequest request);

    ResponseEntity<String> deleteUser(UUID id);

    UserResponseDto toDto(User user);
}
