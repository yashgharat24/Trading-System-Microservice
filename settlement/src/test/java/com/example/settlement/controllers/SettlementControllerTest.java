package com.example.settlement.controllers;



import com.example.settlement.dtos.SettlementDto;
import com.example.settlement.service.SettlementService;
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
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

    @WebMvcTest(SettlementController.class)
    class SettlementControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @MockitoBean
        private SettlementService settlementService;

        @Autowired
        private ObjectMapper objectMapper;

        private SettlementDto sampleDto;

        @BeforeEach
        void setUp() {
            sampleDto = new SettlementDto(
                    1L,
                    1001L,
                    LocalDateTime.of(2025, 10, 3, 12, 53, 23),
                    new BigDecimal("25000.50"),
                    "COMPLETED",
                    "PAYREF123456"
            );
        }

        @Test
        void displayAll_shouldReturnListOfSettlements() throws Exception {
            Mockito.when(settlementService.getAll()).thenReturn(List.of(sampleDto));

            mockMvc.perform(get("/api/settlements"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.size()").value(1))
                    .andExpect(jsonPath("$[0].status").value("COMPLETED"));
        }

        @Test
        void getSettlement_shouldReturnSettlementDto() throws Exception {
            Mockito.when(settlementService.getById(1)).thenReturn(sampleDto);

            mockMvc.perform(get("/api/settlements/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.status").value("COMPLETED"))
                    .andExpect(jsonPath("$.paymentReference").value("PAYREF123456"));
        }

        @Test
        void addSettlement_shouldReturnCreatedSettlement() throws Exception {
            Mockito.when(settlementService.addSettlement(any(SettlementDto.class))).thenReturn(sampleDto);

            mockMvc.perform(post("/api/settlements")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(sampleDto)))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.status").value("COMPLETED"));
        }

        @Test
        void updateSettlement_shouldReturnUpdatedSettlement() throws Exception {
            Mockito.when(settlementService.updateSettlement(eq(1), any(SettlementDto.class))).thenReturn(sampleDto);

            mockMvc.perform(put("/api/settlements/1")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(sampleDto)))
                    .andExpect(status().isOk());
        }

        @Test
        void deleteSettlement_shouldReturnSuccessMessage() throws Exception {
            Mockito.when(settlementService.deleteSettlement(1)).thenReturn("Settlement with ID 1 deleted successfully");

            mockMvc.perform(delete("/api/settlements/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.message").value("Settlement with ID 1 deleted successfully"));
        }
    }


