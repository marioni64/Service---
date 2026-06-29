package org.example.grusanin.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginRequestDto {

    private Long id;
    private String name;
    private String email;
}
