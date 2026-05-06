package org.mushyn.soft_develo_by_testing.service;

/*
  @author Andrii
  @project Soft_develo_by_Testing
  @class ProductService
  @version 1.0.0
  @since 05.04.2026 - 23.56
*/

import lombok.RequiredArgsConstructor;
import org.mushyn.soft_develo_by_testing.model.Product;
import org.mushyn.soft_develo_by_testing.repository.ProductRepository;
import org.mushyn.soft_develo_by_testing.request.ProductCreateRequest;
import org.mushyn.soft_develo_by_testing.request.ProductPageRequest;
import org.mushyn.soft_develo_by_testing.request.ProductUpdateRequest;
import org.mushyn.soft_develo_by_testing.respons.ApiResponse;
import org.mushyn.soft_develo_by_testing.respons.BaseMetaData;
import org.mushyn.soft_develo_by_testing.respons.PaginationMetaData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // ==================== CRUD ====================

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product getById(String id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product create(Product product) {
        return productRepository.save(product);
    }

    // Створення через DTO (рекомендовано)
    public Product create(ProductCreateRequest request) {
        Product product = new Product(
                request.name(),
                request.category(),
                request.quantity(),
                request.price()
        );
        return productRepository.save(product);
    }

    public Product update(String id, Product product) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existing.setName(product.getName());
        existing.setCategory(product.getCategory());
        existing.setQuantity(product.getQuantity());
        existing.setPrice(product.getPrice());

        return productRepository.save(existing);
    }

    // Оновлення через DTO
    public Product updateRequest(ProductUpdateRequest request) {
        Product existing = productRepository.findById(request.id())
                .orElse(null);

        if (existing != null) {
            Product updated = Product.builder()
                    .id(request.id())
                    .name(request.productName())
                    .category(request.category())
                    .quantity(request.quantity())
                    .price(request.price())
                    .build();

            return productRepository.save(updated);
        }
        return null;
    }

    public void deleteById(String id) {
        productRepository.deleteById(id);
    }

    public List<Product> createAll(List<Product> products) {
        return productRepository.saveAll(products);
    }

    public void deleteAll() {
        productRepository.deleteAll();
    }

    // ==================== ApiResponse методи ====================

    public ApiResponse<BaseMetaData, Product> getByIdAsApiResponse(String id) {

        Optional<Product> productOpt = productRepository.findById(id);

        if (productOpt.isEmpty()) {
            BaseMetaData meta = BaseMetaData.builder()
                    .success(false)
                    .code(404)
                    .errorMessage("Not found")
                    .build();

            return new ApiResponse<>(meta, null);
        }

        BaseMetaData meta = BaseMetaData.builder()
                .success(true)
                .code(200)
                .build();

        return new ApiResponse<>(meta, productOpt.get());
    }

    public ApiResponse<BaseMetaData, Product> getAllAsApiResponse() {

        List<Product> products = productRepository.findAll();

        BaseMetaData meta = BaseMetaData.builder()
                .success(true)
                .code(200)
                .build();

        return new ApiResponse<>(meta, products); // ✔️ працює
    }

    public ApiResponse<BaseMetaData, Product> updateAsApiResponse(ProductUpdateRequest request) {
        return null;
    }


    public ApiResponse<PaginationMetaData, Product> getProductsPage(ProductPageRequest request) {

        Pageable pageable = PageRequest.of(
                request.page(),
                request.size(),
                Sort.by(Sort.Direction.DESC, "id")
        );

        Page<Product> page = productRepository.findAll(pageable);

        PaginationMetaData metaData = new PaginationMetaData();
        metaData.setCode(200);

        metaData.setNumber(page.getNumber());
        metaData.setSize(page.getSize());

        metaData.setTotalElements(page.getTotalElements());
        metaData.setTotalPages(page.getTotalPages());

        metaData.setFirst(page.isFirst());
        metaData.setLast(page.isLast());

        // ✅ правильно обробляємо empty
        if (page.isEmpty()) {
            metaData.setErrorMessage("No products found");
        }

        return new ApiResponse<>(metaData, page.getContent());
    }
}