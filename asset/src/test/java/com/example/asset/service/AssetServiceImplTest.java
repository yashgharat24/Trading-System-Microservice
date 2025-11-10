package com.example.asset.service;

import com.example.asset.dtos.AssetDto;
import com.example.asset.entities.Asset;
import com.example.asset.exception.AssetNotFoundException;
import com.example.asset.repository.AssetRepository;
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
class AssetServiceImplTest {

    @Mock
    private AssetRepository assetRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private AssetServiceImpl assetService;

    private Asset assetEntity1;
    private AssetDto assetDto1;
    private Asset assetEntityNew;
    private AssetDto assetDtoNew;

    @BeforeEach
    void setUp() {

        assetEntity1 = new Asset();
        assetEntity1.setId(1L);
        assetEntity1.setName("Gold");
        assetEntity1.setSymbol("XAU");

        assetDto1 = new AssetDto();
        assetDto1.setId(1L);
        assetDto1.setName("Gold");
        assetDto1.setSymbol("XAU");

        assetDtoNew = new AssetDto();
        assetDtoNew.setName("Silver");
        assetDtoNew.setSymbol("XAG");

        assetEntityNew = new Asset();
        assetEntityNew.setName("Silver");
        assetEntityNew.setSymbol("XAG");
    }

    @Test
    void getAll_shouldReturnListOfAssetDto() {

        List<Asset> assetsList = List.of(assetEntity1);
        List<AssetDto> expectedDtoList = List.of(assetDto1);

        when(assetRepository.findAll()).thenReturn(assetsList);

        when(modelMapper.map(assetEntity1, AssetDto.class)).thenReturn(assetDto1);

        List<AssetDto> result = assetService.getAll();

        assertThat(result).isEqualTo(expectedDtoList);
        verify(assetRepository, times(1)).findAll();
        verify(modelMapper, times(1)).map(any(Asset.class), eq(AssetDto.class));
    }

    @Test
    void getById_shouldReturnAssetDto_whenFound() {

        long id = 1L;
        when(assetRepository.findById((int) id)).thenReturn(Optional.of(assetEntity1));
        when(modelMapper.map(assetEntity1, AssetDto.class)).thenReturn(assetDto1);

        AssetDto result = assetService.getById(id);

        assertThat(result).isEqualTo(assetDto1);
        verify(assetRepository).findById((int) id);
        verify(modelMapper).map(assetEntity1, AssetDto.class);
    }

    @Test
    void getById_shouldThrowException_whenNotFound() {

        long id = 99L;
        when(assetRepository.findById((int) id)).thenReturn(Optional.empty());

        AssetNotFoundException exception = assertThrows(
                AssetNotFoundException.class,
                () -> assetService.getById(id)
        );

        assertThat(exception.getMessage()).isEqualTo("Asset with " + id + " not found");
        verify(assetRepository).findById((int) id);
        verifyNoInteractions(modelMapper);
    }

    @Test
    void addAsset_shouldReturnSavedAssetDto() {

        Asset savedAsset = new Asset();
        savedAsset.setId(2L);
        savedAsset.setName(assetDtoNew.getName());
        savedAsset.setSymbol(assetDtoNew.getSymbol());

        AssetDto expectedDto = new AssetDto();
        expectedDto.setId(2L);
        expectedDto.setName(assetDtoNew.getName());
        expectedDto.setSymbol(assetDtoNew.getSymbol());

        when(modelMapper.map(assetDtoNew, Asset.class)).thenReturn(assetEntityNew);
        when(assetRepository.save(assetEntityNew)).thenReturn(savedAsset);
        when(modelMapper.map(savedAsset, AssetDto.class)).thenReturn(expectedDto);

        AssetDto result = assetService.addAsset(assetDtoNew);

        assertThat(result).isEqualTo(expectedDto);
        verify(modelMapper).map(assetDtoNew, Asset.class);
        verify(assetRepository).save(assetEntityNew);
        verify(modelMapper).map(savedAsset, AssetDto.class);
    }

    @Test
    void updateAsset_shouldReturnUpdatedAssetDto_whenFound() {

        long id = 1L;
        AssetDto updatedDto = new AssetDto();
        updatedDto.setName("Platinum");
        updatedDto.setSymbol("XPT");

        Asset assetToSave = new Asset();
        assetToSave.setName("Platinum");
        assetToSave.setSymbol("XPT");

        assetToSave.setId(id);

        Asset savedAsset = new Asset();
        savedAsset.setId(id);
        savedAsset.setName("Platinum");
        savedAsset.setSymbol("XPT");

        when(assetRepository.existsById((int) id)).thenReturn(true);
        when(modelMapper.map(updatedDto, Asset.class)).thenReturn(assetToSave);
        when(assetRepository.save(any(Asset.class))).thenReturn(savedAsset);
        when(modelMapper.map(savedAsset, AssetDto.class)).thenReturn(updatedDto);


        AssetDto result = assetService.updateAsset(id, updatedDto);

        assertThat(result).isEqualTo(updatedDto);
        verify(assetRepository).existsById((int) id);
        verify(modelMapper).map(updatedDto, Asset.class);

        verify(assetRepository).save(argThat(asset -> asset.getId() == id));
        verify(modelMapper).map(savedAsset, AssetDto.class);
    }

    @Test
    void updateAsset_shouldThrowException_whenNotFound() {

        long id = 99L;
        AssetDto updatedDto = new AssetDto();
        when(assetRepository.existsById((int) id)).thenReturn(false);


        AssetNotFoundException exception = assertThrows(
                AssetNotFoundException.class,
                () -> assetService.updateAsset(id, updatedDto)
        );

        assertThat(exception.getMessage()).isEqualTo("Asset with ID " + id + " not found");
        verify(assetRepository).existsById((int) id);
        verify(assetRepository, never()).save(any());
        verifyNoMoreInteractions(modelMapper);
    }

    @Test
    void deleteAsset_shouldReturnSuccessMessage_whenFound() {

        long id = 1L;
        when(assetRepository.existsById((int) id)).thenReturn(true);
        doNothing().when(assetRepository).deleteById((int) id);

        String result = assetService.deleteAsset(id);

        assertThat(result).isEqualTo("Asset with ID " + id + " deleted successfully");
        verify(assetRepository).existsById((int) id);
        verify(assetRepository).deleteById((int) id);
    }

    @Test
    void deleteAsset_shouldThrowException_whenNotFound() {

        long id = 99L;
        when(assetRepository.existsById((int) id)).thenReturn(false);

        AssetNotFoundException exception = assertThrows(
                AssetNotFoundException.class,
                () -> assetService.deleteAsset(id)
        );

        assertThat(exception.getMessage()).isEqualTo("Asset with ID " + id + " not found");
        verify(assetRepository).existsById((int) id);
        verify(assetRepository, never()).deleteById(anyInt());
    }
}