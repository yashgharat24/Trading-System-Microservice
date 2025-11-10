package com.example.settlement.controllers;

import com.example.settlement.dtos.ResponseDto;
import com.example.settlement.dtos.SettlementDto;
import com.example.settlement.service.SettlementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/settlements")
public class SettlementController {


    @Autowired
    private SettlementService settlementService;
    @GetMapping
    public List<SettlementDto> displayAll(){
        return settlementService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SettlementDto> getSettlement(@PathVariable int id){
        return new ResponseEntity<>(settlementService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SettlementDto addSettlement(@Valid @RequestBody SettlementDto settlementDto){
        return settlementService.addSettlement(settlementDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SettlementDto>
    updateSettlement(@Valid @PathVariable int id,@RequestBody SettlementDto settlementDto){

        return new ResponseEntity<>(settlementService.updateSettlement(id,settlementDto),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto> delete(@PathVariable int id){
        var result=settlementService.deleteSettlement(id);
        ResponseDto dto=new ResponseDto();
        dto.setMessage(result);
        return ResponseEntity.ok(dto);
    }


}
