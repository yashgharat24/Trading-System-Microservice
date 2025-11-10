package com.example.controllers;


import com.example.dtos.CompanyDto;
import com.example.service.CompanyService;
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

@WebMvcTest(CompanyController.class)
class CompanyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CompanyService companyService;

    @Autowired
    private ObjectMapper objectMapper;

    private CompanyDto sampleDto;

    @BeforeEach
    void setUp() {
        sampleDto = new CompanyDto(
                1,
                "Global Trade Corp",
                "TRD-56789",
                "info@globaltrade.com",
                "150 Market Street",
                LocalDateTime.of(2025, 10, 3, 12, 53, 23)
        );
    }

    @Test
    void displayAll_shouldReturnListOfCompanies() throws Exception {
        Mockito.when(companyService.getAll()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/api/companies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].name").value("Global Trade Corp"));
    }

    @Test
    void getCompany_shouldReturnCompanyDto() throws Exception {
        Mockito.when(companyService.getById(1)).thenReturn(sampleDto);

        mockMvc.perform(get("/api/companies/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Global Trade Corp"))
                .andExpect(jsonPath("$.licenseNumber").value("TRD-56789"));
    }

    @Test
    void addCompany_shouldReturnCreatedCompany() throws Exception {
        Mockito.when(companyService.addCompany(any(CompanyDto.class))).thenReturn(sampleDto);

        mockMvc.perform(post("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Global Trade Corp"));
    }

    @Test
    void updateCompany_shouldReturnUpdatedCompany() throws Exception {
        Mockito.when(companyService.updateCompany(eq(1), any(CompanyDto.class))).thenReturn(sampleDto);

        mockMvc.perform(put("/api/companies/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDto)))
                .andDo(result -> System.out.println("Response Body: " + result.getResponse().getContentAsString()))
                .andExpect(status().isOk());
    }


    @Test
    void deleteCompany_shouldReturnSuccessMessage() throws Exception {
        Mockito.when(companyService.deleteCompany(1)).thenReturn("Company with Id 1 deleted successfully");

        mockMvc.perform(delete("/api/companies/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Company with Id 1 deleted successfully"));
    }
}