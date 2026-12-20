package com.seatlock.seatlock_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class HealthController {

    @GetMapping("/health")
    public ResponseEntity<Map> health(){
        return ResponseEntity.ok(Map.of(
                "service", "seatlock-backend",
                "status","UP"
        ));
    }

    @GetMapping("/protected-check")
    public ResponseEntity<Map> protectedCheck(){
        return ResponseEntity.ok(Map.of("message","Authenticated access works"));
    }
}
