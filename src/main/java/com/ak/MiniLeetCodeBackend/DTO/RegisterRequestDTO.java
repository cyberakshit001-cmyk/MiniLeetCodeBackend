package com.ak.MiniLeetCodeBackend.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequestDTO {

    @NotBlank
    private String Username;

    @Email
    private String Email;

    @Size(min = 8)
    private String Password;
}
