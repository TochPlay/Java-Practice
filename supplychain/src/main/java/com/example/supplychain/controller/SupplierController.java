package com.example.supplychain.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.supplychain.dto.SupplierDto;
import com.example.supplychain.entity.Supplier;
import com.example.supplychain.mapper.SupplierMapper;
import com.example.supplychain.service.SupplierService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public List<SupplierDto> getAllSuppliers() {

        return supplierService.getAllSuppliers()
                .stream()
                .map(SupplierMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public SupplierDto getSupplierById(@PathVariable Long id) {

        return SupplierMapper.toDto(
                supplierService.getSupplierById(id)
        );
    }

    @PostMapping
    public SupplierDto createSupplier(
            @Valid @RequestBody SupplierDto dto) {

        Supplier supplier = supplierService.saveSupplier(
                SupplierMapper.toEntity(dto)
        );

        return SupplierMapper.toDto(supplier);
    }

    @PutMapping("/{id}")
    public SupplierDto updateSupplier(
            @PathVariable Long id,
            @Valid @RequestBody SupplierDto dto) {

        Supplier supplier = supplierService.updateSupplier(
                id,
                SupplierMapper.toEntity(dto)
        );

        return SupplierMapper.toDto(supplier);
    }

    @DeleteMapping("/{id}")
    public void deleteSupplier(@PathVariable Long id) {
        supplierService.deleteSupplier(id);
    }
}