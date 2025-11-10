package com.example.traders.controllers;

import com.example.traders.dtos.ResponseDto;
import com.example.traders.dtos.TraderDto;
import com.example.traders.service.TraderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/traders")
public class TraderController {

    @Autowired
    private TraderService traderService;


    @GetMapping
    public List<TraderDto> displayAll(){
        return traderService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TraderDto> getTrader(@PathVariable int id){
        return new ResponseEntity<>(traderService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TraderDto addTrader(@Valid @RequestBody TraderDto traderDto){
        return traderService.addTrader(traderDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TraderDto>
    updateTrader(@Valid @PathVariable int id,@RequestBody TraderDto traderDto){

        return new ResponseEntity<>(traderService.updateTrader(id,traderDto),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto> delete(@PathVariable int id){
        var result=traderService.deleteTrader(id);
        ResponseDto dto=new ResponseDto();
        dto.setMessage(result);
        return ResponseEntity.ok(dto);
    }



//    @GetMapping("/match-company/{id}")
//    public ResponseEntity<TraderMatchCompany> matchCompany(@PathVariable Long id) {
//        TraderMatchCompany response = traderCompanyService.validateCompanyId(id);
//        return ResponseEntity.ok(response);
//    }


//    @ExceptionHandler({CompanyNotFoundException.class})
//    public ResponseEntity<ResponseDto> handleCompanyNotFound(CompanyNotFoundException ex){
//        ResponseDto error=new ResponseDto(ex.getMessage());
//        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
}




