package com.example.traders.service;

import com.example.traders.Client.CompanyClient;
import com.example.traders.dtos.TraderDto;
import com.example.traders.entities.Trader;
import com.example.traders.exception.TraderNotFoundException;
import com.example.traders.repository.TraderRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TraderServiceImpl implements TraderService {

    private final TraderRepository traderRepository;

    private final CompanyClient companyClient;

    private final ModelMapper modelMapper;

    @Override
    public List<TraderDto> getAll() {
        var traders = traderRepository.findAll();
        return traders
                .stream()
                .map(trader -> modelMapper.map(trader, TraderDto.class))
                .toList();

    }

    @Override
    public TraderDto getById(long id) {
        Trader trader = traderRepository
                .findById((int) id)
                .orElseThrow(()-> new TraderNotFoundException("Trader with "+id+" not found"));

        return modelMapper.map(trader, TraderDto.class);
    }

    @Override
    public TraderDto addTrader(TraderDto traderDto) {
        validateCompanyId(traderDto.getTradingCompanyId());
        Trader trader = modelMapper.map(traderDto, Trader.class);
        Trader saved = traderRepository.save(trader);
        return modelMapper.map(saved, TraderDto.class);
    }

    @Override
    public TraderDto updateTrader(long id, TraderDto traderDto) {
        validateCompanyId(traderDto.getTradingCompanyId());
        if(!traderRepository.existsById((int) id)){
            throw new TraderNotFoundException("Trader with ID "+id+" not found");
        }
        Trader trader = modelMapper.map(traderDto, Trader.class);
        trader.setId(id);
        Trader saved = traderRepository.save(trader);
        return modelMapper.map(saved, TraderDto.class);
    }

    @Override
    public String deleteTrader(long id) {
        if(!traderRepository.existsById((int) id)){
            throw new TraderNotFoundException("Trader with ID "+id+" not found");
        }
        traderRepository.deleteById((int) id);
        return "Trader with ID "+id+" deleted successfully";
    }

    private void validateCompanyId(long companyId){
        try{
            companyClient.getCompanyId(companyId);
        } catch(Exception e){
            throw new TraderNotFoundException("Company id " + companyId + " not found or deleted.");
        }
    }
}
