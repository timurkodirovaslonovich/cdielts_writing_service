package com.cdielts.writing.Dto;


import lombok.*;

@Data
@RequiredArgsConstructor
@Getter
@Setter
public class RegisterRequest {
    private String name;
    private String role;
    private String username;
    private String password;
}
