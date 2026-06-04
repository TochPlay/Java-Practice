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

import com.example.supplychain.dto.ProductDto;
import com.example.supplychain.entity.Product;
import com.example.supplychain.mapper.ProductMapper;
import com.example.supplychain.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable Long id) {

    return ProductMapper.toDto(
            productService.getById(id)
    );
    }

    @GetMapping
    public List<ProductDto> getAllProducts() {

    return productService.getAllProducts()
            .stream()
            .map(ProductMapper::toDto)
            .toList();
}

    @PutMapping("/{id}")
public ProductDto updateProduct(
        @PathVariable Long id,
        @Valid @RequestBody ProductDto dto) {

    Product updated = productService.updateProduct(
            id,
            ProductMapper.toEntity(dto)
    );

    return ProductMapper.toDto(updated);
}

    @PostMapping
    public ProductDto createProduct(
        @Valid @RequestBody ProductDto dto) {

    return ProductMapper.toDto(
            productService.saveProduct(
                    ProductMapper.toEntity(dto)
            )
    );
}

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {  
    productService.deleteProduct(id);
}
}
