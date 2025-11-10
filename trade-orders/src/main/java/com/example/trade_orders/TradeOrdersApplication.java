package com.example.trade_orders;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.trade_orders.Client")
public class TradeOrdersApplication {

	public static void main(String[] args) {
		SpringApplication.run(TradeOrdersApplication.class, args);
	}

    @Bean
    ModelMapper modelMapper(){
        return new ModelMapper();
    }
}


