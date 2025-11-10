package com.example.traders.service;

import com.example.traders.dtos.TraderDto;

import java.util.List;

public interface TraderService {

        List<TraderDto> getAll();
        TraderDto getById(long id);
        TraderDto addTrader(TraderDto traderDto);
        TraderDto updateTrader(long id, TraderDto traderDto);
        String deleteTrader(long id);



    }


