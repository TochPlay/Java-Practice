package com.example.supplychain.mapper;

import com.example.supplychain.dto.ShipmentDto;
import com.example.supplychain.entity.Shipment;

public class ShipmentMapper {

    public static ShipmentDto toDto(Shipment shipment) {

        return new ShipmentDto(
                shipment.getId(),
                shipment.getShippedAt(),
                shipment.getDeliveredAt(),
                shipment.getStatus()
        );
    }

    public static Shipment toEntity(ShipmentDto dto) {

        Shipment shipment = new Shipment();

        shipment.setShippedAt(dto.getShippedAt());
        shipment.setStatus(dto.getStatus());

        return shipment;
    }
}