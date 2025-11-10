package com.example.trade_orders.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "traders", url = "http://localhost:8092/api/traders")
public interface TraderClient {

        @GetMapping("/{id}")
        TraderDto getTradersId(@PathVariable long id);

    }


