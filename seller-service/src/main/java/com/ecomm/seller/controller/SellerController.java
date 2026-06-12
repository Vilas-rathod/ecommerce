package com.ecomm.seller.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/sellers")
public class SellerController {

    @GetMapping("/{sellerId}/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard(@PathVariable String sellerId) {
        return ResponseEntity.ok(Map.of("sellerId", sellerId, "revenue", 0, "orders", 0));
    }
}
