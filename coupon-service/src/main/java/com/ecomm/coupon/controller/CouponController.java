package com.ecomm.coupon.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/coupons")
public class CouponController {

    @PostMapping("/validate")
    public ResponseEntity<Map<String, Object>> validateCoupon(@RequestBody Map<String, Object> request) {
        return ResponseEntity.ok(Map.of(
                "couponCode", request.get("couponCode"),
                "valid", true,
                "discountAmount", 15
        ));
    }
}
