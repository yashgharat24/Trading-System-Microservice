package com.example.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CompanyDto {


    private long id;


    @NotBlank(message = "Company name is required")
    @Size(max = 150, message = "Company name must be at most 150 characters")
    private String name;


    @NotBlank(message = "License number is required")
    @Size(max = 100, message = "License number must be at most 100 characters")
    @Pattern(regexp = "^[A-Z0-9-]+$", message = "License number must contain only uppercase letters, digits, and hyphens")
    private String licenseNumber;


    @NotBlank(message = "Contact email is required")
    @Size(max = 100, message = "Email must be at most 100 characters")
    private String contactEmail;


    @NotBlank(message = "Address is required")
    @Size(max = 250, message = "Address must be at most 250 characters")
    private String address;


    private LocalDateTime createdAt;


}
