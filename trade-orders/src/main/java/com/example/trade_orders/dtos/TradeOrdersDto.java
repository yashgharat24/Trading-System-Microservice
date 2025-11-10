package com.example.trade_orders.dtos;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TradeOrdersDto {

    private long id;

    private long traderId;

    private long assetId;

    @NotBlank(message = "TradeOrders orderType is required")
    @Size(max = 100, message = "TradeOrders orderType must be at most 100 characters")
    private String orderType;

    @NotNull(message = "Quantity is required")
    @Digits(integer = 10, fraction = 2, message = "Quantity must have up to 10 digits before the decimal and 2 after")
    @DecimalMin(value = "0.01", inclusive = true, message = "Quantity must be greater than zero")
    private BigDecimal quantity;

    @NotNull(message = "Price is required")
    @Digits(integer = 8, fraction = 2, message = "Price must have up to 8 digits before the decimal and 2 after")
    @DecimalMin(value = "0.00", inclusive = true, message = "Price must be zero or positive")
    private BigDecimal price;


    @NotBlank(message = "TradeOrders status is required")
    @Size(max = 100, message = "TradeOrders status must be at most 100 characters")
    private String status;

    private LocalDateTime createdAt;


}
