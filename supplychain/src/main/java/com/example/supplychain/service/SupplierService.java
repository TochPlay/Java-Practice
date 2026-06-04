package com.example.supplychain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.supplychain.entity.Supplier;
import com.example.supplychain.exception.ResourceNotFoundException;
import com.example.supplychain.repository.SupplierRepository;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public Supplier getById(Long id) {

    return supplierRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Supplier not found with id: " + id
                    ));
    }

    public Supplier updateSupplier(Long id, Supplier supplierDetails) {

    Supplier supplier = getById(id);

    supplier.setName(supplierDetails.getName());
    supplier.setContactEmail(supplierDetails.getContactEmail());
    supplier.setPhone(supplierDetails.getPhone());

    return supplierRepository.save(supplier);
    }

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Supplier getSupplierById(Long id) {
    return supplierRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Supplier not found with id: " + id
                    ));
    }

    

    public Supplier saveSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
    }
}