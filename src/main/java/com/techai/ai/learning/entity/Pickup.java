package com.techai.ai.learning.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "pickup")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pickup {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "pickup_id", nullable = false, updatable = false)
    private UUID pickupId;

    @CreationTimestamp
    @Column(name = "pickup_create_timestamp", nullable = false, updatable = false)
    private Instant pickupCreateTimestamp;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "pickup_detail", nullable = false, columnDefinition = "jsonb")
    private PickupDetail pickupDetail;
}
