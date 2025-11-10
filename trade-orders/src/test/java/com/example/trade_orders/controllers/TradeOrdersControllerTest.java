package com.example.trade_orders.controllers;


import com.example.trade_orders.dtos.TradeOrdersDto;
import com.example.trade_orders.service.TradeOrdersService;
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

    @WebMvcTest(TradeOrdersController.class)
    class TradeOrderControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @MockitoBean
        private TradeOrdersService tradeOrderService;

        @Autowired
        private ObjectMapper objectMapper;

        private TradeOrdersDto sampleDto;

        @BeforeEach
        void setUp() {
            sampleDto = new TradeOrdersDto(
                    1L,
                    101L,
                    501L,
                    "BUY",
                    new BigDecimal("100.50"),
                    new BigDecimal("1500.75"),
                    "PENDING",
                    LocalDateTime.of(2025, 10, 3, 12, 53, 23)
            );
        }

        @Test
        void displayAll_shouldReturnListOfTradeOrders() throws Exception {
            Mockito.when(tradeOrderService.getAll()).thenReturn(List.of(sampleDto));

            mockMvc.perform(get("/api/tradeOrders"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.size()").value(1))
                    .andExpect(jsonPath("$[0].orderType").value("BUY"));
        }

        @Test
        void getTradeOrder_shouldReturnTradeOrderDto() throws Exception {
            Mockito.when(tradeOrderService.getById(1)).thenReturn(sampleDto);

            mockMvc.perform(get("/api/tradeOrders/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.orderType").value("BUY"))
                    .andExpect(jsonPath("$.status").value("PENDING"));
        }

        @Test
        void addTradeOrder_shouldReturnCreatedTradeOrder() throws Exception {
            Mockito.when(tradeOrderService.addTradeOrders(
                    any(TradeOrdersDto.class))).thenReturn(sampleDto);

            mockMvc.perform(post("/api/tradeOrders")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(sampleDto)))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.orderType").value("BUY"));
        }

        @Test
        void updateTradeOrder_shouldReturnUpdatedTradeOrder() throws Exception {
            Mockito.when(tradeOrderService.updateTradeOrders(
                    eq(1), any(TradeOrdersDto.class))).thenReturn(sampleDto);

            mockMvc.perform(put("/api/tradeOrders/1")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(sampleDto)))
                    .andExpect(status().isOk());
        }

        @Test
        void deleteTradeOrder_shouldReturnSuccessMessage() throws Exception {
            Mockito.when(tradeOrderService.deleteTradeOrders(
                    1)).thenReturn("TradeOrder with ID 1 deleted successfully");

            mockMvc.perform(delete("/api/tradeOrders/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.message").value("TradeOrder with ID 1 deleted successfully"));
        }
    }


