package com.example.microzaym.controller;

import com.example.microzaym.dto.request.PaymentRequest;
import com.example.microzaym.dto.response.PaymentResponse;
import com.example.microzaym.service.PaymentService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/v2")
public class PaymentController {

    private final PaymentService service;

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/payment/")
    public ResponseEntity<PaymentResponse> processPayment(
            @RequestHeader("BankCode") String bankCode,
            @RequestBody PaymentRequest request){

        PaymentResponse response = service.processPayment(request, bankCode);

        String processingTime = LocalDateTime.now().format(DATE_TIME_FORMATTER);

        HttpHeaders headers = new HttpHeaders();
        headers.set("ProcessingTime", processingTime);

        return ResponseEntity
                .ok()
                .headers(headers)
                .body(response);
    }
}
