package com.openfeign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class CountryService {

    private final CountryClient countryClient;

    public CountryService(CountryClient countryClient) {
        this.countryClient = countryClient;
    }

    @CircuitBreaker(name = "countriesCircuitBreaker", fallbackMethod = "fallbackMethod")
    public String getCountry(String countryCode) {
        // Correct way: Let the exception propagate to the Resilience4j aspect
        return countryClient.getCountry(countryCode);
    }

    // Fallback must match original params + Throwable
    public String fallbackMethod(String countryCode, Throwable throwable) {
        return "❌ CountryService unavailable for: " + countryCode
                + " | reason: " + throwable.getClass().getSimpleName()
                + " - " + throwable.getMessage();
    }
}