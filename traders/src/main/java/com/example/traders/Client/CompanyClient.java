package com.example.traders.Client;

import com.example.traders.dtos.CompanyDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


//@FeignClient(name = "trading-company", url = "http://localhost:8091/api/companies")

@FeignClient(name = "trading-company", path="/api/companies")
public interface CompanyClient {

    @GetMapping("/{id}")
    CompanyDto getCompanyId(@PathVariable long id);

}

