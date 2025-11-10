package com.example.traders.dtos;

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
public class TraderDto {

    private long id;

    private long tradingCompanyId;

    @NotBlank(message = "Trader firstname is required")
    @Size(max = 100, message = "Trader firstname must be at most 100 characters")
    private String firstName;

    @NotBlank(message = "Trader lastname is required")
    @Size(max = 100, message = "Trader lastname must be at most 100 characters")
    private String lastName;


    @NotBlank(message = "Contact email is required")
    @Size(max = 100, message = "Email must be at most 100 characters")
    private String email;


    @NotBlank(message = "Phone number is required")
    @Size(max = 20, message = "Phone number must be at most 20 characters")
    @Pattern(regexp = "^[0-9+\\-() ]+$", message = "Phone number contains invalid characters")
    private String phone;


    private LocalDateTime createdAt;


}

