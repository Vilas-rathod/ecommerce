package com.ecomm.search.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/search")
public class SearchController {

    @GetMapping("/products")
    public ResponseEntity<List<String>> searchProducts(@RequestParam String query) {
        return ResponseEntity.ok(List.of("Search hit for: " + query));
    }
}
