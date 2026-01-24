package com.techai.ai.learning.controller;

import com.techai.ai.learning.entity.Pickup;
import com.techai.ai.learning.service.PickupService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pickups-service")
@AllArgsConstructor
public class PickupController {

    private final PickupService pickupService;

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("ok");
    }

    @PostMapping("/pickup")
    public ResponseEntity<Pickup> createPickup(@RequestBody Pickup pickup) {
        Pickup saved = pickupService.createPickup(pickup);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("pickups")
    public ResponseEntity<List<Pickup>> getAllPickups() {
        List<Pickup> pickups = pickupService.getAllPickups();
        return ResponseEntity.ok(pickups);
    }
}
