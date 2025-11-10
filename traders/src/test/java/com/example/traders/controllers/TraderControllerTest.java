package com.example.traders.controllers;



import com.example.traders.dtos.TraderDto;
import com.example.traders.service.TraderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TraderController.class)
class TraderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TraderService traderService;

    @Autowired
    private ObjectMapper objectMapper;

    private TraderDto sampleDto;

    @BeforeEach
    void setUp() {
        sampleDto = new TraderDto(
                1L,
                101L,
                "Tushar",
                "Tarwey",
                "tushar@traders.com",
                "+91-9876543210",
                LocalDateTime.of(2025, 10, 3, 12, 53, 23)
        );
    }

    @Test
    void displayAll_shouldReturnListOfTraders() throws Exception {
        Mockito.when(traderService.getAll()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/api/traders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].firstName").value("Tushar"));
    }

    @Test
    void getTrader_shouldReturnTraderDto() throws Exception {
        Mockito.when(traderService.getById(1)).thenReturn(sampleDto);

        mockMvc.perform(get("/api/traders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Tushar"))
                .andExpect(jsonPath("$.lastName").value("Tarwey"));
    }

    @Test
    void addTrader_shouldReturnCreatedTrader() throws Exception {
        Mockito.when(traderService.addTrader(any(TraderDto.class))).thenReturn(sampleDto);

        mockMvc.perform(post("/api/traders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("Tushar"));
    }

    @Test
    void updateTrader_shouldReturnUpdatedTrader() throws Exception {
        Mockito.when(traderService.updateTrader(eq(1), any(TraderDto.class))).thenReturn(sampleDto);

        mockMvc.perform(put("/api/traders/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDto)))
                .andExpect(status().isOk());
    }

    @Test
    void deleteTrader_shouldReturnSuccessMessage() throws Exception {
        Mockito.when(traderService.deleteTrader(1)).thenReturn("Trader with Id 1 deleted successfully");

        mockMvc.perform(delete("/api/traders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Trader with Id 1 deleted successfully"));
    }
}
