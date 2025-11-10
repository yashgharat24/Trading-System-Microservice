package com.example.asset.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="asset")
public class Asset {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false,length = 150)
    private String name;

    @Column(nullable = false,length = 20)
    private String symbol;

    @Column(nullable = false,length = 50)
    private String type;

    @Column(nullable = false, precision = 10, scale = 2, name = "current_price")
    private BigDecimal currentPrice;

    @Column(nullable = false, name = "listed_since")
    @NotNull(message = "Listed date is required")
    @PastOrPresent(message = "Listed date cannot be in the future")
    private LocalDate listedSince;



}
