package com.example.settlement.service;

import com.example.settlement.dtos.SettlementDto;

import java.util.List;

public interface SettlementService {

    List<SettlementDto> getAll();
    SettlementDto getById(long id);
    SettlementDto addSettlement(SettlementDto settlementDto);
    SettlementDto updateSettlement(long id, SettlementDto settlementDto);
    String deleteSettlement(long id);
}
