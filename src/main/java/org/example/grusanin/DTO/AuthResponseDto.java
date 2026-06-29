package org.example.grusanin.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDto {

    private String token;
    private Long id;
    private String email;
    private String name;
    private LoginRequestDto user;
}
