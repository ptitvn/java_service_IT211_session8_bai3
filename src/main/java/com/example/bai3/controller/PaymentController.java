package com.example.bai3.controller;

import com.example.bai3.dto.DomesticPaymentRequest;
import com.example.bai3.dto.InternationalPaymentRequest;
import com.example.bai3.dto.RefundRequest;
import com.example.bai3.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/domestic")
    public ResponseEntity<String> domestic(@Valid @RequestBody DomesticPaymentRequest request) {
        return ResponseEntity.ok(service.processDomesticPayment(request.getAmount(), request.getCurrency()));
    }

    @PostMapping("/international")
    public ResponseEntity<String> international(@Valid @RequestBody InternationalPaymentRequest request) {
        return ResponseEntity.ok(service.processInternationalPayment(request.getAmount(), request.getCurrency()));
    }

    @PostMapping("/refund")
    public ResponseEntity<String> refund(@Valid @RequestBody RefundRequest request) {
        return ResponseEntity.ok(service.processRefund(request.getTransactionCode(), request.getAmount()));
    }
}
