package com.example.supplychain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.supplychain.entity.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
}