package org.mushyn.soft_develo_by_testing.service;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class ProductService
    @version 1.0.0
    @since 05.04.2026 - 23.56
*/

import lombok.RequiredArgsConstructor;
import org.mushyn.soft_develo_by_testing.model.Product;
import org.mushyn.soft_develo_by_testing.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product create(Product product) {
        return productRepository.save(product);
    }

    public void delete(String id) {
        productRepository.deleteById(id);
    }

    public Product update(String id, Product updated) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existing.setName(updated.getName());
        existing.setCategory(updated.getCategory());
        existing.setQuantity(updated.getQuantity());
        existing.setPrice(updated.getPrice());

        return productRepository.save(existing);
    }
}