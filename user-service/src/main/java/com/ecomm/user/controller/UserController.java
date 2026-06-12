package com.ecomm.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @GetMapping("/{userId}")
    public ResponseEntity<Map<String, Object>> getUserProfile(@PathVariable String userId) {
        return ResponseEntity.ok(Map.of("userId", userId, "fullName", "Sample User"));
    }

    @GetMapping("/{userId}/addresses")
    public ResponseEntity<Map<String, Object>> getAddresses(@PathVariable String userId) {
        return ResponseEntity.ok(Map.of("userId", userId, "addresses", Map.of()));
    }
}
