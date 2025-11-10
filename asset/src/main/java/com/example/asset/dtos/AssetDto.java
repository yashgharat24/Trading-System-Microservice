package com.example.asset.dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AssetDto {
    private long id;

    @NotBlank(message = "name is required")
    @Size(max = 150, message = "name must be at most 150 characters")
    private String name;

    @NotBlank(message = "symbol is required")
    @Size(max = 20, message = "symbol must be at most 20 characters")
    private String symbol;

    @NotBlank(message = "type is required")
    @Size(max = 50, message = "type must be at most 50 characters")
    private String type;

    @NotNull(message = "currentPrice is required")
    @Digits(integer = 10, fraction = 2, message = "currentPrice must have up to 10 digits before the decimal and 2 after")
    @DecimalMin(value = "0.00", inclusive = true, message = "Price must be zero or positive")
    private BigDecimal currentPrice;

    @NotNull(message = "Listed date is required")
    @PastOrPresent(message = "Listed date cannot be in the future")
    private LocalDate listedSince;


}
