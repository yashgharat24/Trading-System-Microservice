package com.example.settlement.dtos;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SettlementDto {

    private long id;

    private long tradeOrderId;

    private LocalDateTime settlementDate;

    @NotNull(message = "amount is required")
    @Digits(integer = 10, fraction = 2, message = "amount must have up to 10 digits before the decimal and 2 after")
    @DecimalMin(value = "0.00", inclusive = true, message = "amount must be zero or positive")
    private BigDecimal amount;

    @NotBlank(message = "status is required")
    @Size(max = 50, message = "status must be at most 50 characters")
    private String status;

    @NotBlank(message = "paymentReference is required")
    @Size(max = 100, message = "paymentReference must be at most 100 characters")
    private String paymentReference;

}
