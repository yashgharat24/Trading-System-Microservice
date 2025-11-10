package com.example.settlement.service;


import com.example.settlement.Client.TradeOrderClient;
import com.example.settlement.dtos.SettlementDto;
import com.example.settlement.entities.Settlement;
import com.example.settlement.exception.SettlementNotFoundException;
import com.example.settlement.repository.SettlementRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;
class SettlementServiceImplTest {

    @Mock
    private SettlementRepository settlementRepository;


    @Mock
    private ModelMapper modelMapper;

    @Mock
    private TradeOrderClient tradeOrderClient;

    @InjectMocks
    private SettlementServiceImpl settlementService;

    private SettlementDto sampleDto;
    private Settlement sampleEntity;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        sampleDto = new SettlementDto();
        sampleDto.setId(1L);
        sampleDto.setTradeOrderId(100L);

        sampleEntity = new Settlement();
        sampleEntity.setId(1L);
    }

    @Test
    void testGetAll() {
        when(settlementRepository.findAll()).thenReturn(Arrays.asList(sampleEntity));
        when(modelMapper.map(sampleEntity, SettlementDto.class)).thenReturn(sampleDto);

        List<SettlementDto> result = settlementService.getAll();

        assertEquals(1, result.size());
        assertEquals(sampleDto.getId(), result.get(0).getId());
    }

    @Test
    void testGetById_Found() {
        when(settlementRepository.findById(1)).thenReturn(Optional.of(sampleEntity));
        when(modelMapper.map(sampleEntity, SettlementDto.class)).thenReturn(sampleDto);

        SettlementDto result = settlementService.getById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetById_NotFound() {
        when(settlementRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(SettlementNotFoundException.class, () -> settlementService.getById(1L));
    }

    @Test
    void testAddSettlement_ValidTradeOrder() {
        when(modelMapper.map(sampleDto, Settlement.class)).thenReturn(sampleEntity);
        when(settlementRepository.save(sampleEntity)).thenReturn(sampleEntity);
        when(modelMapper.map(sampleEntity, SettlementDto.class)).thenReturn(sampleDto);

        SettlementDto result = settlementService.addSettlement(sampleDto);

        assertNotNull(result);
        verify(tradeOrderClient).getTradeOrdersId(100L);
    }

    @Test
    void testAddSettlement_InvalidTradeOrder() {
        doThrow(new RuntimeException()).when(tradeOrderClient).getTradeOrdersId(100L);

        assertThrows(SettlementNotFoundException.class, () -> settlementService.addSettlement(sampleDto));
    }

    @Test
    void testUpdateSettlement_Found() {
        when(settlementRepository.existsById(1)).thenReturn(true);
        when(modelMapper.map(sampleDto, Settlement.class)).thenReturn(sampleEntity);
        when(settlementRepository.save(sampleEntity)).thenReturn(sampleEntity);
        when(modelMapper.map(sampleEntity, SettlementDto.class)).thenReturn(sampleDto);

        SettlementDto result = settlementService.updateSettlement(1L, sampleDto);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void testUpdateSettlement_NotFound() {
        when(settlementRepository.existsById(1)).thenReturn(false);

        assertThrows(SettlementNotFoundException.class, () -> settlementService.updateSettlement(1L, sampleDto));
    }

    @Test
    void testDeleteSettlement_Found() {
        when(settlementRepository.existsById(1)).thenReturn(true);

        String result = settlementService.deleteSettlement(1L);

        assertEquals("Settlement with ID 1 deleted successfully", result);
        verify(settlementRepository).deleteById(1);
    }

    @Test
    void testDeleteSettlement_NotFound() {
        when(settlementRepository.existsById(1)).thenReturn(false);

        assertThrows(SettlementNotFoundException.class, () -> settlementService.deleteSettlement(1L));
    }
}