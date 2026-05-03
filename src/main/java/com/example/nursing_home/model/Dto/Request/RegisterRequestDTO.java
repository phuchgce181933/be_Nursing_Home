package com.example.nursing_home.model.Dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequestDTO {

    @NotBlank(message = "Full name không được để trống")
    private String fullName;

    @NotBlank(message = "Username không được để trống")
    private String username;

    @Email(message = "Email không hợp lệ")
    private String email;

    private String phoneNumber;

    @NotBlank(message = "Password không được để trống")
    private String password;

}
