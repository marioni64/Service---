package org.example.grusanin.DTO;

import lombok.Data;

@Data
public class ReplacePasswordDto {

    private String oldPassword;
    private String newPassword;
    private String twoFactorPassword;
}
