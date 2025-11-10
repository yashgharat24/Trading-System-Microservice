package com.example.trade_orders.exception;

public class TradeOrdersNotFoundException extends RuntimeException {
    public TradeOrdersNotFoundException(String message) {
        super(message);
    }
}
