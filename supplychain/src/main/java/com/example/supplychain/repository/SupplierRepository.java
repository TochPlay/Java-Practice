package com.example.supplychain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.supplychain.entity.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}