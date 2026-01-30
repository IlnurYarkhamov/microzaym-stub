package com.example.microzaym.controller;

import com.example.microzaym.dto.response.CheckAccountResponse;
import com.example.microzaym.service.AccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v2")
public class AccountController {

    private static final Logger log = LoggerFactory.getLogger(AccountController.class);
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/checkAccount")
    public ResponseEntity<CheckAccountResponse> checkAccount(
            @RequestParam String acc,
            @RequestParam int days){
        log.info("GET /v2/checkAccount - acc={}, days={}", acc, days);

        CheckAccountResponse response = accountService.checkAccount(acc, days);

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(response);
    }

}
