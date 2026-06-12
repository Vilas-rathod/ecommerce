package com.ecomm.wishlist.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/wishlists")
public class WishlistController {

    @PostMapping("/{userId}/items")
    public ResponseEntity<Map<String, Object>> addItem(@PathVariable String userId, @RequestBody Map<String, Object> item) {
        Map<String, Object> response = new HashMap<>();
        response.put("userId", userId);
        response.put("item", item);
        response.put("status", "saved");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{userId}/items/{productId}")
    public ResponseEntity<Void> removeItem(@PathVariable String userId, @PathVariable String productId) {
        return ResponseEntity.noContent().build();
    }
}
