package com.example.trade_orders.controllers;

import com.example.trade_orders.dtos.ResponseDto;
import com.example.trade_orders.dtos.TradeOrdersDto;
import com.example.trade_orders.service.TradeOrdersService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tradeOrders")
public class TradeOrdersController {

    @Autowired
    private TradeOrdersService tradeOrdersService;

    @GetMapping
    public List<TradeOrdersDto> displayAll(){ return tradeOrdersService.getAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<TradeOrdersDto> getTradeOrders(@PathVariable int id){
        return new ResponseEntity<>(tradeOrdersService.getById(id), HttpStatus.OK);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TradeOrdersDto addTradeOrders(@Valid @RequestBody TradeOrdersDto tradeOrdersDto){
        TradeOrdersDto tradeOrdersDto1 =  tradeOrdersService.addTradeOrders(tradeOrdersDto);
        return tradeOrdersDto1;
    }

    @PutMapping("/{id}")
    public ResponseEntity<TradeOrdersDto>
    updateTradeOrders(@Valid @PathVariable int id,@RequestBody TradeOrdersDto tradeOrdersDto){

        return new ResponseEntity<>(tradeOrdersService.updateTradeOrders(id,tradeOrdersDto),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto> delete(@PathVariable int id){
        var result=tradeOrdersService.deleteTradeOrders(id);
        ResponseDto dto=new ResponseDto();
        dto.setMessage(result);
        return ResponseEntity.ok(dto);
    }
}
