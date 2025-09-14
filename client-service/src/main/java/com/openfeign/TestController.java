package com.openfeign;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TestController {
    private final CountryService countryService;

    public TestController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/{name}")
    public String getCountry(@PathVariable("name") String name) {
        return countryService.getCountry(name);
    }
}
