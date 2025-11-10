package com.example.trade_orders.service;

import com.example.trade_orders.dtos.TradeOrdersDto;

import java.util.List;

public interface TradeOrdersService {
    List<TradeOrdersDto> getAll();
    TradeOrdersDto getById(long id);
    TradeOrdersDto addTradeOrders(TradeOrdersDto tradeOrdersDto);
    TradeOrdersDto updateTradeOrders(long id, TradeOrdersDto tradeOrdersDto);
    String deleteTradeOrders(long id);
}
