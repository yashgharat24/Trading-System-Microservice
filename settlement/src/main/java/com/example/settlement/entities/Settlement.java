package com.example.settlement.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="settlement")
public class Settlement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "trade_order_id")
    private long tradeOrderId;

    @CreationTimestamp
    @Column(nullable = false, updatable = false,name = "settlement_date")
    private LocalDateTime settlementDate;

    @Column(nullable = false, precision = 10, scale = 2, name = "amount")
    private BigDecimal amount;

    @Column(nullable = false,length = 50, name="status")
    private String status;

    @Column(nullable = false,length = 50, name="payment_reference")
    private String paymentReference;

}
