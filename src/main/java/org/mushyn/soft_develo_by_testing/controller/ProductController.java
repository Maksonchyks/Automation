package org.mushyn.soft_develo_by_testing.controller;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class ProductController
    @version 1.0.0
    @since 05.04.2026 - 23.57
*/

import org.mushyn.soft_develo_by_testing.model.Product;
import org.mushyn.soft_develo_by_testing.request.ProductCreateRequest;
import org.mushyn.soft_develo_by_testing.request.ProductUpdateRequest;
import org.mushyn.soft_develo_by_testing.service.ProductService;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<Product> getAll() {
        return productService.getAll();
    }


    @PostMapping
    public Product create(@RequestBody Product product) {
        return productService.create(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable String id, @RequestBody Product product) {
        return productService.update(id, product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        productService.deleteById(id);
    }

    //============== request =====================
    @PostMapping("/dto")
    public Product insert(@RequestBody ProductCreateRequest request) {
        return productService.create(request);
    }

    @PutMapping("/uptade/{id}")
    public Product edit(@PathVariable String id, @RequestBody Product Product) {
        return productService.update(id, Product);
    }
    //============== request =====================
    @PutMapping("/dto")
    public Product edit(@RequestBody ProductUpdateRequest request) {
        return productService.updateRequest(request);
    }


    @DeleteMapping("delete/{id}")
    public void deleteProduct(@PathVariable String id) {
        productService.deleteById(id);
    }
}
