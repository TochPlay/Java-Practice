package com.example.supplychain.mapper;

import com.example.supplychain.dto.ProductDto;
import com.example.supplychain.entity.Product;

public class ProductMapper {

    public static ProductDto toDto(Product product) {

        return new ProductDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantityInStock()
        );
    }

    public static Product toEntity(ProductDto dto) {

        Product product = new Product();

        product.setId(dto.getId());
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setQuantityInStock(dto.getQuantityInStock());

        return product;
    }
}