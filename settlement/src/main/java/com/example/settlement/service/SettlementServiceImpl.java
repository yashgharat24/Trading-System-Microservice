package com.example.settlement.service;

import com.example.settlement.Client.TradeOrderClient;
import com.example.settlement.dtos.SettlementDto;
import com.example.settlement.entities.Settlement;
import com.example.settlement.exception.SettlementNotFoundException;
import com.example.settlement.repository.SettlementRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SettlementServiceImpl implements SettlementService {

    private final SettlementRepository settlementRepository;

    private final TradeOrderClient tradeOrderClient;

    private final ModelMapper modelMapper;

    @Override
    public List<SettlementDto> getAll() {
        var settlement = settlementRepository.findAll();
        return settlement
                .stream()
                .map(settlement1 -> modelMapper.map(settlement1, SettlementDto.class))
                .toList();
    }

    @Override
    public SettlementDto getById(long id) {
        Settlement settlement = settlementRepository
                .findById((int) id)
                .orElseThrow(()-> new SettlementNotFoundException("Settlement with "+id+" not found"));

        return modelMapper.map(settlement, SettlementDto.class);
    }

    @Override
    public SettlementDto addSettlement(SettlementDto settlementDto) {
        validateTradeOrdersId(settlementDto.getTradeOrderId());
        Settlement settlement = modelMapper.map(settlementDto, Settlement.class);
        Settlement saved = settlementRepository.save(settlement);
        return modelMapper.map(saved, SettlementDto.class);

    }


    @Override
    public SettlementDto updateSettlement(long id, SettlementDto settlementDto) {
        validateTradeOrdersId(settlementDto.getTradeOrderId());

        if(!settlementRepository.existsById((int) id)){
            throw new SettlementNotFoundException("Settlement with ID "+id+" not found");
        }
        Settlement settlement = modelMapper.map(settlementDto, Settlement.class);
        settlement.setId(id);
        Settlement saved = settlementRepository.save(settlement);
        return modelMapper.map(saved, SettlementDto.class);


    }

    @Override
    public String deleteSettlement(long id) {

        if(!settlementRepository.existsById((int) id)){
            throw new SettlementNotFoundException("Settlement with ID "+id+" not found");
        }
        settlementRepository.deleteById((int) id);
        return "Settlement with ID "+id+" deleted successfully";

    }

    private void validateTradeOrdersId(long tradeOrdersId){
        try{
            tradeOrderClient.getTradeOrdersId(tradeOrdersId);
        } catch(Exception e){
            throw new SettlementNotFoundException("TradeOrder id " + tradeOrdersId + " not found or deleted.");
        }
    }


}
