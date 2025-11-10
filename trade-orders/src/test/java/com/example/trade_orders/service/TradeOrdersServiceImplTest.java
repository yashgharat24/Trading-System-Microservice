package com.example.trade_orders.service;

import com.example.trade_orders.Client.AssetClient;
import com.example.trade_orders.Client.TraderClient;
import com.example.trade_orders.Client.TraderDto;
import com.example.trade_orders.dtos.TradeOrdersDto;
import com.example.trade_orders.entities.TradeOrders;
import com.example.trade_orders.exception.TradeOrdersNotFoundException;
import com.example.trade_orders.repository.TradeOrdersRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TradeOrdersServiceImplTest {

    @Mock
    private TradeOrdersRepository tradeOrdersRepository;

    @Mock
    private ModelMapper modelMapper; // Mock the mapper to control mapping

    @Mock
    private TraderClient traderClient;

    @Mock
    private AssetClient assetClient;

    @InjectMocks
    private TradeOrdersServiceImpl tradeOrdersService;


    private TradeOrders tradeOrder1;
    private TradeOrdersDto tradeOrderDto1;
    private TradeOrdersDto tradeOrderDtoNew;

    @BeforeEach
    void setUp() {

        tradeOrder1 = new TradeOrders();
        tradeOrder1.setId(1L);
        tradeOrder1.setTraderId(101L);
        tradeOrder1.setAssetId(201L);


        tradeOrderDto1 = new TradeOrdersDto();
        tradeOrderDto1.setId(1L);
        tradeOrderDto1.setTraderId(101L);
        tradeOrderDto1.setAssetId(201L);


        tradeOrderDtoNew = new TradeOrdersDto();
        tradeOrderDtoNew.setTraderId(102L);
        tradeOrderDtoNew.setAssetId(202L);

    }


    // --- READ OPERATIONS ---

    @Test
    void getAll_shouldReturnListOfTradeOrdersDto() {

        List<TradeOrders> tradeOrdersList = List.of(tradeOrder1);
        List<TradeOrdersDto> expectedDtoList = List.of(tradeOrderDto1);

        when(tradeOrdersRepository.findAll()).thenReturn(tradeOrdersList);
        when(modelMapper.map(tradeOrder1, TradeOrdersDto.class)).thenReturn(tradeOrderDto1);


        List<TradeOrdersDto> result = tradeOrdersService.getAll();

        assertThat(result).isEqualTo(expectedDtoList);
        verify(tradeOrdersRepository).findAll();
        verify(modelMapper, times(1)).map(any(TradeOrders.class), eq(TradeOrdersDto.class));
    }

    @Test
    void getById_shouldReturnTradeOrdersDto_whenFound() {

        long id = 1L;
        when(tradeOrdersRepository.findById((int) id)).thenReturn(Optional.of(tradeOrder1));
        when(modelMapper.map(tradeOrder1, TradeOrdersDto.class)).thenReturn(tradeOrderDto1);

        TradeOrdersDto result = tradeOrdersService.getById(id);

        assertThat(result).isEqualTo(tradeOrderDto1);
        verify(tradeOrdersRepository).findById((int) id);
    }

    @Test
    void getById_shouldThrowException_whenNotFound() {

        long id = 99L;
        when(tradeOrdersRepository.findById((int) id)).thenReturn(Optional.empty());

        assertThrows(TradeOrdersNotFoundException.class, () -> tradeOrdersService.getById(id));
        verify(tradeOrdersRepository).findById((int) id);
        verifyNoInteractions(modelMapper);
    }


    // --- CREATE OPERATION ---

    @Test
    void addTradeOrders_shouldReturnSavedTradeOrdersDto_whenValid() {

        TraderDto mockTrader = mock(TraderDto.class);
        TraderDto mockAsset = mock(TraderDto.class);

        when(traderClient.getTradersId(tradeOrderDtoNew.getTraderId())).thenReturn(mockTrader);
        when(assetClient.getAssetsId(tradeOrderDtoNew.getAssetId())).thenReturn(mockAsset);

        TradeOrders tradeOrderToSave = new TradeOrders();
        TradeOrders savedTradeOrder = new TradeOrders();
        savedTradeOrder.setId(2L);
        TradeOrdersDto expectedDto = new TradeOrdersDto();
        expectedDto.setId(2L);

        when(modelMapper.map(tradeOrderDtoNew, TradeOrders.class)).thenReturn(tradeOrderToSave);
        when(tradeOrdersRepository.save(any(TradeOrders.class))).thenReturn(savedTradeOrder);
        when(modelMapper.map(savedTradeOrder, TradeOrdersDto.class)).thenReturn(expectedDto);

        TradeOrdersDto result = tradeOrdersService.addTradeOrders(tradeOrderDtoNew);

        assertThat(result).isEqualTo(expectedDto);
        verify(traderClient).getTradersId(tradeOrderDtoNew.getTraderId());
        verify(assetClient).getAssetsId(tradeOrderDtoNew.getAssetId());
        verify(tradeOrdersRepository).save(tradeOrderToSave);
    }

    @Test
    void addTradeOrders_shouldThrowException_whenTraderInvalid() {

        doThrow(new RuntimeException()).when(traderClient).getTradersId(tradeOrderDtoNew.getTraderId());

        TradeOrdersNotFoundException exception = assertThrows(TradeOrdersNotFoundException.class,
                () -> tradeOrdersService.addTradeOrders(tradeOrderDtoNew));

        assertThat(exception.getMessage()).contains("Trader id " + tradeOrderDtoNew.getTraderId() + " not exist.");
        verify(traderClient).getTradersId(tradeOrderDtoNew.getTraderId());
        verifyNoInteractions(assetClient);
        verify(tradeOrdersRepository, never()).save(any());
    }

    @Test
    void addTradeOrders_shouldThrowException_whenAssetInvalid() {

        TraderDto mockTrader = mock(TraderDto.class);

        when(traderClient.getTradersId(tradeOrderDtoNew.getTraderId()))
                .thenReturn(mockTrader);

        when(assetClient.getAssetsId(tradeOrderDtoNew.getAssetId()))
                .thenThrow(new RuntimeException());

        TradeOrdersNotFoundException exception = assertThrows(TradeOrdersNotFoundException.class,
                () -> tradeOrdersService.addTradeOrders(tradeOrderDtoNew));

        assertThat(exception.getMessage()).contains("Asset id " + tradeOrderDtoNew.getAssetId() + " not found.");

        verify(traderClient).getTradersId(tradeOrderDtoNew.getTraderId());
        verify(assetClient).getAssetsId(tradeOrderDtoNew.getAssetId());
        verify(tradeOrdersRepository, never()).save(any());
    }


    // --- UPDATE OPERATION ---


    @Test
    void updateTradeOrders_shouldReturnUpdatedTradeOrdersDto_whenValid() {

        long id = 1L;

        TradeOrdersDto updatedDto = tradeOrderDto1;
        updatedDto.setId(id);
        updatedDto.setTraderId(101L);

        TradeOrders tradeOrderToUpdate = new TradeOrders();
        TradeOrders savedTradeOrder = new TradeOrders();
        savedTradeOrder.setId(id);

        TraderDto mockTrader = mock(TraderDto.class);
        TraderDto mockAsset = mock(TraderDto.class);

        when(traderClient.getTradersId(updatedDto.getTraderId())).thenReturn(mockTrader);
        when(assetClient.getAssetsId(updatedDto.getAssetId())).thenReturn(mockAsset);

        when(tradeOrdersRepository.existsById(Math.toIntExact((Long) id))).thenReturn(true);

        when(modelMapper.map(updatedDto, TradeOrders.class)).thenReturn(tradeOrderToUpdate);
        when(tradeOrdersRepository.save(any(TradeOrders.class))).thenReturn(savedTradeOrder);
        when(modelMapper.map(savedTradeOrder, TradeOrdersDto.class)).thenReturn(updatedDto);

        TradeOrdersDto result = tradeOrdersService.updateTradeOrders(id, updatedDto);

        assertThat(result).isEqualTo(updatedDto);

        verify(tradeOrdersRepository).existsById((int) id);

        verify(traderClient).getTradersId(updatedDto.getTraderId());
        verify(assetClient).getAssetsId(updatedDto.getAssetId());
    }


    @Test
    void updateTradeOrders_shouldThrowException_whenNotFound() {
        long id = 99L;
        TradeOrdersDto updatedDto = tradeOrderDtoNew;

        TraderDto mockTrader = mock(TraderDto.class);
        TraderDto mockAsset = mock(TraderDto.class);

        when(traderClient.getTradersId(updatedDto.getTraderId())).thenReturn(mockTrader);
        when(assetClient.getAssetsId(updatedDto.getAssetId())).thenReturn(mockAsset);

        when(tradeOrdersRepository.existsById(Math.toIntExact((Long) id))).thenReturn(false);


        TradeOrdersNotFoundException exception = assertThrows(TradeOrdersNotFoundException.class,
                () -> tradeOrdersService.updateTradeOrders(id, updatedDto));

        assertThat(exception.getMessage()).isEqualTo("TradeOrders with ID " + id + " not found");


        verify(traderClient).getTradersId(updatedDto.getTraderId());
        verify(assetClient).getAssetsId(updatedDto.getAssetId());

        verify(tradeOrdersRepository).existsById((int) id);
        verify(tradeOrdersRepository, never()).save(any());
    }



    // --- DELETE OPERATION ---



    @Test
    void deleteTradeOrders_shouldReturnSuccessMessage_whenFound() {

        long id = 1L;
        when(tradeOrdersRepository.existsById((int) id)).thenReturn(true);
        doNothing().when(tradeOrdersRepository).deleteById((int) id);

        String result = tradeOrdersService.deleteTradeOrders(id);

        assertThat(result).isEqualTo("Trader with ID " + id + " deleted successfully");
        verify(tradeOrdersRepository).existsById((int) id);
        verify(tradeOrdersRepository).deleteById((int) id);
    }

    @Test
    void deleteTradeOrders_shouldThrowException_whenNotFound() {

        long id = 99L;
        when(tradeOrdersRepository.existsById((int) id)).thenReturn(false);


        TradeOrdersNotFoundException exception = assertThrows(TradeOrdersNotFoundException.class,
                () -> tradeOrdersService.deleteTradeOrders(id));


        assertThat(exception.getMessage()).isEqualTo("Trader with ID " + id + " not found");
        verify(tradeOrdersRepository).existsById((int) id);
        verify(tradeOrdersRepository, never()).deleteById(anyInt());
    }
}