package com.example.settlement.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "trade-orders", url = "http://localhost:8093/api/tradeOrders")
public interface TradeOrderClient {

        @GetMapping("/{id}")
        TradeOrderDto getTradeOrdersId(@PathVariable long id);

    }
