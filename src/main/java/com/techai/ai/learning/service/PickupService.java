package com.techai.ai.learning.service;

import com.techai.ai.learning.entity.Pickup;
import com.techai.ai.learning.repository.PickupRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PickupService {

    private final PickupRepository pickupRepository;

    public Pickup createPickup(Pickup pickup) {
        return pickupRepository.save(pickup);
    }

    public List<Pickup> getAllPickups() {
        return pickupRepository.findAll();
    }
}
