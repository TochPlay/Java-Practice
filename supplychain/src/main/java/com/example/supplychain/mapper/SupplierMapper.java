package com.example.supplychain.mapper;

import com.example.supplychain.dto.SupplierDto;
import com.example.supplychain.entity.Supplier;

public class SupplierMapper {

    public static SupplierDto toDto(Supplier supplier) {

        return new SupplierDto(
                supplier.getId(),
                supplier.getName(),
                supplier.getContactEmail(),
                supplier.getPhone()
        );
    }

    public static Supplier toEntity(SupplierDto dto) {

        Supplier supplier = new Supplier();

        supplier.setName(dto.getName());
        supplier.setContactEmail(dto.getContactEmail());
        supplier.setPhone(dto.getPhone());

        return supplier;
    }
}