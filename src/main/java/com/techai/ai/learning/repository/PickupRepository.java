package com.techai.ai.learning.repository;

import com.techai.ai.learning.entity.Pickup;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface PickupRepository extends JpaRepository<Pickup, UUID> {
}
