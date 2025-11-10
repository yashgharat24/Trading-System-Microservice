package com.example.trade_orders.entities;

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
@Table(name="trade_orders")
public class TradeOrders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "trader_id")
    private long traderId;

    @Column(name = "asset_id")
    private long assetId;

    @Column(nullable = false,length = 50, name="order_type")
    private String orderType;

    @Column(nullable = false, precision = 12, scale = 2, name = "quantity")
    private BigDecimal quantity;

    @Column(nullable = false, precision = 10, scale = 2, name = "price")
    private BigDecimal price;

    @Column(nullable = false,length = 50)
    private String status;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

}

