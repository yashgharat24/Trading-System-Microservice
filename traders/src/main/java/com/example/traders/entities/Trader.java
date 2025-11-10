package com.example.traders.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="trader")
public class Trader {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "trading_company_id")
    private long tradingCompanyId;
    @Column(nullable = false,length = 100, name="first_name")
    private String firstName;
    @Column(nullable = false,length = 100, name="last_name")
    private String lastName;
    @Column(nullable = false,length = 100)
    private String email;
    @Column(nullable = false,length = 20)
    private String phone;
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;


}
