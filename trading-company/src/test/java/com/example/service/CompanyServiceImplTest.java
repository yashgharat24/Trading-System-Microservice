
package com.example.service;

import com.example.dtos.CompanyDto;
import com.example.entities.Company;
import com.example.exception.CompanyNotFoundException;
import com.example.repository.CompanyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

//@ExtendWith(MockitoExtension.class)
@SpringBootTest
class CompanyServiceImplTest {

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private CompanyServiceImpl companyService;

    private CompanyDto sampleDto;
    private Company sampleEntity;

    @BeforeEach
    void setUp() {
        sampleDto = new CompanyDto(1, "Global Trade Corp", "TRD-56789", "info@globaltrade.com", "150 Market Street", LocalDateTime.now());
        sampleEntity = new Company(1L, "Global Trade Corp", "TRD-56789", "info@globaltrade.com", "150 Market Street", LocalDateTime.now());
    }

    @Test
    void getAll_shouldReturnListOfCompanyDto() {
        when(companyRepository.findAll()).thenReturn(List.of(sampleEntity));
        when(modelMapper.map(sampleEntity, CompanyDto.class)).thenReturn(sampleDto);

        List<CompanyDto> result = companyService.getAll();

        assertEquals(1, result.size());
        assertEquals("Global Trade Corp", result.get(0).getName());
    }

    @Test
    void getById_shouldReturnCompanyDto_whenFound() {
        when(companyRepository.findById(1)).thenReturn(Optional.of(sampleEntity));
        when(modelMapper.map(sampleEntity, CompanyDto.class)).thenReturn(sampleDto);

        CompanyDto result = companyService.getById(1L);

        assertEquals("Global Trade Corp", result.getName());
        assertEquals("TRD-56789", result.getLicenseNumber());
    }

    @Test
    void getById_shouldThrowException_whenNotFound() {
        when(companyRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(CompanyNotFoundException.class, () -> companyService.getById(1L));
    }

    @Test
    void addCompany_shouldReturnSavedCompanyDto() {
        when(modelMapper.map(sampleDto, Company.class)).thenReturn(sampleEntity);
        when(companyRepository.save(sampleEntity)).thenReturn(sampleEntity);
        when(modelMapper.map(sampleEntity, CompanyDto.class)).thenReturn(sampleDto);

        CompanyDto result = companyService.addCompany(sampleDto);

        assertEquals("Global Trade Corp", result.getName());
        assertEquals("TRD-56789", result.getLicenseNumber());
    }

    @Test
    void updateCompany_shouldReturnUpdatedCompanyDto_whenFound() {
        when(companyRepository.existsById(1)).thenReturn(true);
        when(modelMapper.map(sampleDto, Company.class)).thenReturn(sampleEntity);
        when(companyRepository.save(sampleEntity)).thenReturn(sampleEntity);
        when(modelMapper.map(sampleEntity, CompanyDto.class)).thenReturn(sampleDto);

        CompanyDto result = companyService.updateCompany(1L, sampleDto);

        assertEquals("Global Trade Corp", result.getName());
        assertEquals("TRD-56789", result.getLicenseNumber());
    }

    @Test
    void updateCompany_shouldThrowException_whenNotFound() {
        when(companyRepository.existsById(1)).thenReturn(false);

        assertThrows(CompanyNotFoundException.class, () -> companyService.updateCompany(1L, sampleDto));
    }

    @Test
    void deleteCompany_shouldReturnSuccessMessage_whenFound() {
        when(companyRepository.existsById(1)).thenReturn(true);

        String result = companyService.deleteCompany(1L);

        assertEquals("Company with ID 1 deleted successfully", result);
        verify(companyRepository).deleteById(1);
    }

    @Test
    void deleteCompany_shouldThrowException_whenNotFound() {
        when(companyRepository.existsById(1)).thenReturn(false);

        assertThrows(CompanyNotFoundException.class, () -> companyService.deleteCompany(1L));
    }
}
