package com.example.supplychain.dto;

import java.time.LocalDateTime;

import com.example.supplychain.enums.ShipmentStatus;

public class ShipmentDto {

    private Long id;
    private LocalDateTime shippedAt;
    private LocalDateTime deliveredAt;
    private ShipmentStatus status;

    public ShipmentDto() {
    }

    public ShipmentDto(
            Long id,
            LocalDateTime shippedAt,
            LocalDateTime deliveredAt,
            ShipmentStatus status) {

        this.id = id;
        this.shippedAt = shippedAt;
        this.deliveredAt = deliveredAt;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getShippedAt() {
        return shippedAt;
    }

    public void setShippedAt(LocalDateTime shippedAt) {
        this.shippedAt = shippedAt;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(LocalDateTime deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public ShipmentStatus getStatus() {
        return status;
    }

    public void setStatus(ShipmentStatus status) {
        this.status = status;
    }
}