package com.example.supplychain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.supplychain.entity.Product;
import com.example.supplychain.exception.ResourceNotFoundException;
import com.example.supplychain.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getById(Long id) {

    return productRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Product not found with id: " + id
                    ));
    }

    public Product updateProduct(Long id, Product productData) {

    Product product = getById(id);

    product.setName(productData.getName());
    product.setDescription(productData.getDescription());
    product.setPrice(productData.getPrice());
    product.setQuantityInStock(productData.getQuantityInStock());

    return productRepository.save(product);
}

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}