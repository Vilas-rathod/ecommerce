package com.ecomm.review.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController {

    @PostMapping
    public ResponseEntity<Map<String, Object>> createReview(@RequestBody Map<String, Object> request) {
        return ResponseEntity.ok(Map.of("status", "REVIEW_CREATED", "review", request));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<Map<String, Object>> getProductReviews(@PathVariable String productId) {
        return ResponseEntity.ok(Map.of("productId", productId, "reviews", Map.of()));
    }
}
