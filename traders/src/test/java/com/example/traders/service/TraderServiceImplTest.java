
package com.example.traders.service;

import com.example.traders.Client.CompanyClient;

import com.example.traders.dtos.CompanyDto;
import com.example.traders.dtos.TraderDto;
import com.example.traders.entities.Trader;
import com.example.traders.repository.TraderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.modelmapper.ModelMapper;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TraderServiceImplTest {

    @Mock
    private TraderRepository traderRepository;

    @Mock
    CompanyClient companyClient;

    @Mock
    private ModelMapper modelMapper;

    @Mock
    private CompanyDto companyDto;

    @InjectMocks
    private TraderServiceImpl traderService;

    private TraderDto sampleDto;
    private Trader sampleEntity;

    @BeforeEach
    void setUp() {
        sampleDto = new TraderDto(1L, 101L, "John", "Doe", "john.doe@example.com", "+91 9876543210", LocalDateTime.now());
        sampleEntity = new Trader(1L, 101L, "John", "Doe", "john.doe@example.com", "+91 9876543210", LocalDateTime.now());
    }

    @Test
    void getAll_shouldReturnListOfTraderDto() {
        when(traderRepository.findAll()).thenReturn(List.of(sampleEntity));
        when(modelMapper.map(sampleEntity, TraderDto.class)).thenReturn(sampleDto);

        List<TraderDto> result = traderService.getAll();

        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getFirstName());
    }

    @Test
    void getById_shouldReturnTraderDto_whenExists() {
        when(traderRepository.findById(1)).thenReturn(Optional.of(sampleEntity));
        when(modelMapper.map(sampleEntity, TraderDto.class)).thenReturn(sampleDto);

        TraderDto result = traderService.getById(1L);

        assertEquals("Doe", result.getLastName());
    }

    @Test
    void addTrader_shouldReturnSavedTraderDto_whenValidCompany() {
        when(companyClient.getCompanyId(101L)).thenReturn(companyDto);
        when(modelMapper.map(sampleDto, Trader.class)).thenReturn(sampleEntity);
        when(traderRepository.save(sampleEntity)).thenReturn(sampleEntity);
        when(modelMapper.map(sampleEntity, TraderDto.class)).thenReturn(sampleDto);

        TraderDto result = traderService.addTrader(sampleDto);

        assertEquals("John", result.getFirstName());
    }

    @Test
    void updateTrader_shouldReturnUpdatedTraderDto_whenValid() {
        when(companyClient.getCompanyId(101L)).thenReturn(companyDto);
        when(traderRepository.existsById(1)).thenReturn(true);
        when(modelMapper.map(sampleDto, Trader.class)).thenReturn(sampleEntity);
        when(traderRepository.save(sampleEntity)).thenReturn(sampleEntity);
        when(modelMapper.map(sampleEntity, TraderDto.class)).thenReturn(sampleDto);

        TraderDto result = traderService.updateTrader(1L, sampleDto);

        assertEquals("Doe", result.getLastName());
    }

    @Test
    void deleteTrader_shouldReturnSuccessMessage_whenExists() {
        when(traderRepository.existsById(1)).thenReturn(true);

        String result = traderService.deleteTrader(1L);

        assertEquals("Trader with ID 1 deleted successfully", result);
        verify(traderRepository).deleteById(1);
    }
}
