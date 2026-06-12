package com.ecomm.cart.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/carts")
public class CartController {

    @PostMapping("/{userId}/items")
    public ResponseEntity<Map<String, Object>> addToCart(@PathVariable String userId, @RequestBody Map<String, Object> item) {
        Map<String, Object> response = new HashMap<>();
        response.put("userId", userId);
        response.put("item", item);
        response.put("status", "added");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Map<String, Object>> getCart(@PathVariable String userId) {
        Map<String, Object> response = new HashMap<>();
        response.put("userId", userId);
        response.put("items", Map.of());
        return ResponseEntity.ok(response);
    }
}
