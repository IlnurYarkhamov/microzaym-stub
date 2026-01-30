package com.example.microzaym.controller;

import com.example.microzaym.service.TransactionService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @DeleteMapping("/cleare/{id}")
    public ResponseEntity<String> deleteTransaction(@PathVariable String id){

        String response = service.deleteTransaction(id);

        return ResponseEntity
                .status(100)
                .contentType(MediaType.TEXT_PLAIN)
                .body(response);
    }
}
