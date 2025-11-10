package com.example.trade_orders.repository;

import com.example.trade_orders.entities.TradeOrders;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TradeOrdersRepository extends JpaRepository<TradeOrders, Integer> {

    Optional<Object> findByTraderId(int traderId);

    Optional<Object> findByAssetId(int traderId);
}
