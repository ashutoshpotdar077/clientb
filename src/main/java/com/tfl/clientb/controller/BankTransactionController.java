package com.tfl.clientb.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tfl.clientb.dto.TransactionRequest;
import com.tfl.clientb.service.BankTransactionService;

@RestController
@RequestMapping("/bank")
public class BankTransactionController {

    private final BankTransactionService service;

    public BankTransactionController(BankTransactionService service) {
        this.service = service;
    }

    @PostMapping("/transaction")
    public ResponseEntity<Map<String, String>> process(@RequestBody TransactionRequest request) {
        return ResponseEntity.ok(service.processTransaction(request));
    }
}