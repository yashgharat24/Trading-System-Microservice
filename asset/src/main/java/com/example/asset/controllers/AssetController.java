package com.example.asset.controllers;

import com.example.asset.dtos.AssetDto;
import com.example.asset.dtos.ResponseDto;
import com.example.asset.service.AssetService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
public class AssetController {

    @Autowired
    private AssetService assetService;

    @GetMapping
    public List<AssetDto> displayAll(){
        return assetService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssetDto> getAsset(@PathVariable int id){
        return new ResponseEntity<>(assetService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AssetDto addAsset(@Valid @RequestBody AssetDto assetDto){
        return assetService.addAsset(assetDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AssetDto>
    updateAsset(@Valid @PathVariable int id,@RequestBody AssetDto assetDto){

        return new ResponseEntity<>(assetService.updateAsset(id,assetDto),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto> delete(@PathVariable int id){
        var result=assetService.deleteAsset(id);
        ResponseDto dto=new ResponseDto();
        dto.setMessage(result);
        return ResponseEntity.ok(dto);
    }



}
