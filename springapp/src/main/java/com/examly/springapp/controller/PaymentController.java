package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @PostMapping
    public void createPayment() {}

    @GetMapping("/{id}")
    public void getPaymentById(@PathVariable Long id) {}
}