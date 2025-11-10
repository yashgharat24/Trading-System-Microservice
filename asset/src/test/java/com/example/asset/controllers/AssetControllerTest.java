package com.example.asset.controllers;


import com.example.asset.dtos.AssetDto;
import com.example.asset.service.AssetService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AssetController.class)
class AssetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AssetService assetService;

    @Autowired
    private ObjectMapper objectMapper;

    private AssetDto sampleDto;

    @BeforeEach
    void setUp() {
        sampleDto = new AssetDto(
                1L,
                "Infosys Ltd.",
                "INFY",
                "STOCK",
                new BigDecimal("1500.75"),
                LocalDate.of(2020, 1, 1)
        );
    }

    @Test
    void displayAll_shouldReturnListOfAssets() throws Exception {
        Mockito.when(assetService.getAll()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/api/assets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].symbol").value("INFY"));
    }

    @Test
    void getAsset_shouldReturnAssetDto() throws Exception {
        Mockito.when(assetService.getById(1)).thenReturn(sampleDto);

        mockMvc.perform(get("/api/assets/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.symbol").value("INFY"))
                .andExpect(jsonPath("$.name").value("Infosys Ltd."));
    }

    @Test
    void addAsset_shouldReturnCreatedAsset() throws Exception {
        Mockito.when(assetService.addAsset(any(AssetDto.class))).thenReturn(sampleDto);

        mockMvc.perform(post("/api/assets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.symbol").value("INFY"));
    }

    @Test
    void updateAsset_shouldReturnUpdatedAsset() throws Exception {
        Mockito.when(assetService.updateAsset(eq(1), any(AssetDto.class))).thenReturn(sampleDto);

        mockMvc.perform(put("/api/assets/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDto)))
                .andExpect(status().isOk());
    }

    @Test
    void deleteAsset_shouldReturnSuccessMessage() throws Exception {
        Mockito.when(assetService.deleteAsset(1)).thenReturn("Asset with ID 1 deleted successfully");

        mockMvc.perform(delete("/api/assets/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Asset with ID 1 deleted successfully"));
    }
}
