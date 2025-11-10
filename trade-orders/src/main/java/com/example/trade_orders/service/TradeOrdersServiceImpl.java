package com.example.trade_orders.service;

import com.example.trade_orders.Client.AssetClient;
import com.example.trade_orders.Client.TraderClient;
import com.example.trade_orders.dtos.TradeOrdersDto;
import com.example.trade_orders.entities.TradeOrders;
import com.example.trade_orders.exception.TradeOrdersNotFoundException;
import com.example.trade_orders.repository.TradeOrdersRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TradeOrdersServiceImpl implements TradeOrdersService {

    private final TradeOrdersRepository tradeOrdersRepository;

    private final ModelMapper modelMapper;

    private final TraderClient traderClient;
    private final AssetClient assetClient;


    @Override
    public List<TradeOrdersDto> getAll() {

        var tradeOrders = tradeOrdersRepository.findAll();
        return tradeOrders
                .stream()
                .map(tradeOrder -> modelMapper.map(tradeOrder, TradeOrdersDto.class))
                .toList();
    }

    @Override
    public TradeOrdersDto getById(long id) {
        TradeOrders tradeOrders = tradeOrdersRepository
                .findById((int) id)
                .orElseThrow(()-> new TradeOrdersNotFoundException("TradeOrders with "+id+" not found"));

        return modelMapper.map(tradeOrders, TradeOrdersDto.class);
    }


    @Override
    public TradeOrdersDto addTradeOrders(TradeOrdersDto tradeOrdersDto) {
        validateTraderId(tradeOrdersDto.getTraderId());
        validateAssetId(tradeOrdersDto.getAssetId());

        TradeOrders tradeOrders = modelMapper.map(tradeOrdersDto, TradeOrders.class);
        TradeOrders saved = tradeOrdersRepository.save(tradeOrders);
        return modelMapper.map(saved, TradeOrdersDto.class);
    }


    @Override
    public TradeOrdersDto updateTradeOrders(long id, TradeOrdersDto tradeOrdersDto) {
        validateTraderId(tradeOrdersDto.getTraderId());
        validateAssetId(tradeOrdersDto.getAssetId());
        if(!tradeOrdersRepository.existsById((int) id)){
            throw new TradeOrdersNotFoundException("TradeOrders with ID "+id+" not found");
        }
        TradeOrders tradeOrders = modelMapper.map(tradeOrdersDto, TradeOrders.class);
        tradeOrders.setId(id);
        TradeOrders saved = tradeOrdersRepository.save(tradeOrders);
        return modelMapper.map(saved, TradeOrdersDto.class);
    }

    @Override
    public String deleteTradeOrders(long id) {

        if(!tradeOrdersRepository.existsById((int) id)){
            throw new TradeOrdersNotFoundException("Trader with ID "+id+" not found");
        }
        tradeOrdersRepository.deleteById((int) id);
        return "Trader with ID "+id+" deleted successfully";
    }


    private void validateTraderId(long traderId) {
        try {
            traderClient.getTradersId(traderId);
        } catch (Exception e) {
            throw new TradeOrdersNotFoundException("Trader id " + traderId + " not exist.");
        }
    }


    private void validateAssetId(long assetId) {
        try {
            assetClient.getAssetsId(assetId);
        } catch (Exception e) {
            throw new TradeOrdersNotFoundException("Asset id " + assetId + " not found.");
        }
    }

}
