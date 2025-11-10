package com.example.controllers;

import com.example.dtos.CompanyDto;
import com.example.dtos.ResponseDto;
import com.example.exception.CompanyNotFoundException;
import com.example.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @GetMapping
    public List<CompanyDto> displayAll(){
        return companyService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyDto> getCompany(@PathVariable int id){
        return new ResponseEntity<>(companyService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompanyDto addCompany(@Valid @RequestBody CompanyDto companyDto){
        return companyService.addCompany(companyDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyDto>
    updateCompany(@Valid @PathVariable int id,@RequestBody CompanyDto companyDto){

        return new ResponseEntity<>(companyService.updateCompany(id,companyDto),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto> delete(@PathVariable int id){
        var result=companyService.deleteCompany(id);
        ResponseDto dto=new ResponseDto();
        dto.setMessage(result);
        return ResponseEntity.ok(dto);
    }



//    @ExceptionHandler({CompanyNotFoundException.class})
//    public ResponseEntity<ResponseDto> handleCompanyNotFound(CompanyNotFoundException ex){
//        ResponseDto error=new ResponseDto(ex.getMessage());
//        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }




