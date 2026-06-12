package com.ecomm.payment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @PostMapping("/charge")
    public ResponseEntity<Map<String, Object>> charge(@RequestBody Map<String, Object> request) {
        return ResponseEntity.ok(Map.of(
                "status", "PAYMENT_SUCCESS",
                "transactionId", "txn_" + System.currentTimeMillis()
        ));
    }

    @PostMapping("/refund")
    public ResponseEntity<Map<String, Object>> refund(@RequestBody Map<String, Object> request) {
        return ResponseEntity.ok(Map.of(
                "status", "REFUND_INITIATED",
                "refundId", "refund_" + System.currentTimeMillis()
        ));
    }
}
