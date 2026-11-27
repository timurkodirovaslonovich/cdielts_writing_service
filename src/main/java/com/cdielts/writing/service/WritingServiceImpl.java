
package com.cdielts.writing.service;

import com.cdielts.writing.Dto.WritingRequestDto;
import com.cdielts.writing.Dto.WritingResponseDto;
import com.cdielts.writing.entity.User;
import com.cdielts.writing.entity.Writing;
import com.cdielts.writing.repository.UserRepository;
import com.cdielts.writing.repository.WritingRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WritingServiceImpl implements WritingService {

    private final WritingRepository writingRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public WritingResponseDto getWritingById(UUID uuid) {

        Writing writing = writingRepository.findById(uuid)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Writing with id " + uuid + " not found"
                        )
                );

        return toDto(writing);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WritingResponseDto> getAllWritings() {

        return writingRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public WritingResponseDto addWriting(
            WritingRequestDto writing
    ) {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        // Get authenticated admin's username
        String username = authentication.getName();

        // Find admin in the database
        User admin = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Authenticated user not found"
                        )
                );

        // Create new writing and assign its creator
        Writing newWriting = new Writing(
                writing.getPassage1(),
                writing.getPassage2(),
                admin
        );

        Writing savedWriting = writingRepository.save(newWriting);

        return toDto(savedWriting);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteWritingById(UUID uuid) {

        Writing writing = writingRepository.findById(uuid)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Writing with id " + uuid + " not found"
                        )
                );

        writingRepository.delete(writing);

        return ResponseEntity.ok(
                "DELETED writing with id " + uuid
        );
    }

    @Override
    public WritingResponseDto toDto(Writing writing) {

        return new WritingResponseDto(
                writing.getUuid(),
                writing.getText1(),
                writing.getText2()
        );
    }
}
