package com.openfeign.service;

import com.openfeign.controller.CountryClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class CountryService {
    private final CountryClient countryClient;
    public CountryService(CountryClient countryClient) {
        this.countryClient = countryClient;
    }
    public Object getCountry(String countryCode) throws Exception {
        return countryClient.getCountry(countryCode);
    }
}
