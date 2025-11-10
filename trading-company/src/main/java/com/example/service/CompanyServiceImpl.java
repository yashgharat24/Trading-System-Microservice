package com.example.service;

import com.example.dtos.CompanyDto;
import com.example.entities.Company;
import com.example.exception.CompanyNotFoundException;
import com.example.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    private final ModelMapper modelMapper;


    @Override
    public List<CompanyDto> getAll() {
        var companys = companyRepository.findAll();
        return companys
                .stream()
                .map(company -> modelMapper.map(company, CompanyDto.class))
                .toList();

    }


    @Override
    public CompanyDto getById(long id) {
        Company company = companyRepository
                .findById((int) id)
                .orElseThrow(()-> new CompanyNotFoundException("Company with "+id+" not found"));

        return modelMapper.map(company, CompanyDto.class);
    }

    @Override
    public CompanyDto addCompany(CompanyDto companyDto) {
        Company company = modelMapper.map(companyDto, Company.class);
        Company saved = companyRepository.save(company);
        return modelMapper.map(saved, CompanyDto.class);
    }

    @Override
    public CompanyDto updateCompany(long id, CompanyDto companyDto) {

        if(!companyRepository.existsById((int) id)){
            throw new CompanyNotFoundException("Company with ID "+id+" not found");
        }
        Company company = modelMapper.map(companyDto, Company.class);
        company.setId(id);
        Company saved = companyRepository.save(company);
        return modelMapper.map(saved, CompanyDto.class);
    }

    @Override
    public String deleteCompany(long id) {
        if(!companyRepository.existsById((int) id)){
            throw new CompanyNotFoundException("Company with ID "+id+" not found");
        }
        companyRepository.deleteById((int) id);
        return "Company with ID "+id+" deleted successfully";

    }
}

