package com.openfeign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "country-service" , url = "http://localhost:8080")
public interface CountryClient {
    @GetMapping("/{name}")
    String getCountry(@PathVariable("name") String name);
}
