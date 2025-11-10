package com.example.trade_orders.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "asset", url = "http://localhost:8094/api/assets")
public interface AssetClient {

        @GetMapping("/{id}")
        TraderDto getAssetsId(@PathVariable long id);

    }


