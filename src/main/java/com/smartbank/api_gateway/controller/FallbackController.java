package com.smartbank.api_gateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/customer")
    public ResponseEntity<String> customerServiceDown() {
        return ResponseEntity.ok("Customer Service is temporarily unavailable. Please try again later.");
    }
}
