package com.techai.ai.learning.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PickupDetail {
    private String userFullName;
    private String pickupAddress;
    private String pickupZipcode;
    private BigDecimal orderValue;
    private String pickupStatus;
}
