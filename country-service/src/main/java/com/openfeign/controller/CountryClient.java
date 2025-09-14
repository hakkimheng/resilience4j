package com.openfeign.controller;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "country-service",
        url = "https://restcountries.com/v3.1/name"

)
public interface CountryClient {
    @GetMapping("/{name}")
    public Object getCountry(@PathVariable("name") String name);
}
