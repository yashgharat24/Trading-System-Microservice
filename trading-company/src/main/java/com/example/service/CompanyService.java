package com.example.service;

import com.example.dtos.CompanyDto;

import java.util.List;

public interface CompanyService {
    List<CompanyDto> getAll();
    CompanyDto getById(long id);
    CompanyDto addCompany(CompanyDto companyDto);
    CompanyDto updateCompany(long id, CompanyDto companyDto);
    String deleteCompany(long id);

}
