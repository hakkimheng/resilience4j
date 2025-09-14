package com.kshrd.resilience4j.config;

import org.springframework.stereotype.Component;

@Component
public class GlobalFallback {

    public String fallbackForAll(boolean fail, Throwable t) {
        return "Global Fallback: " + t.getMessage();
    }
}
