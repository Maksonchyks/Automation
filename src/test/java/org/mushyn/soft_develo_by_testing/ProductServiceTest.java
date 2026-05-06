package org.mushyn.soft_develo_by_testing;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class ProductServiceTest
    @version 1.0.0
    @since 06.04.2026 - 00.01
*/

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mushyn.soft_develo_by_testing.model.Product;
import org.mushyn.soft_develo_by_testing.repository.ProductRepository;
import org.mushyn.soft_develo_by_testing.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class ProductServiceTest {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    void setup() {
        productRepository.deleteAll();
        productRepository.saveAll(generateProducts(30));
    }

    @Test
    void whenGetAllProducts_thenReturn30Elements() {
        List<Product> products = productService.getAll();
        assertEquals(30, products.size());
    }

    @Test
    void whenCreateProduct_thenCountIncreases() {
        int before = productService.getAll().size();

        productService.create(Product.builder()
                .name("New Product")
                .category("Test")
                .quantity(10)
                .price(100)
                .build());

        int after = productService.getAll().size();

        assertEquals(before + 1, after);
    }

    @Test
    void whenCreateProduct_thenProductExists() {
        Product created = productService.create(Product.builder()
                .name("Unique Product")
                .category("Test")
                .quantity(5)
                .price(50)
                .build());

        List<Product> products = productService.getAll();

        boolean exists = products.stream()
                .anyMatch(p -> p.getId().equals(created.getId()));

        assertEquals(true, exists);
    }

    @Test
    void whenDeleteProduct_thenCountDecreases() {
        Product product = productService.getAll().get(0);

        int before = productService.getAll().size();

        productService.delete(product.getId());

        int after = productService.getAll().size();

        assertEquals(before - 1, after);
    }

    @Test
    void whenDeleteProduct_thenProductNotExists() {
        Product product = productService.getAll().get(0);

        productService.delete(product.getId());

        boolean exists = productService.getAll().stream()
                .anyMatch(p -> p.getId().equals(product.getId()));

        assertEquals(false, exists);
    }

    @Test
    void whenUpdateProduct_thenNameUpdated() {
        Product product = productService.getAll().get(0);

        Product updated = Product.builder()
                .name("Updated Name")
                .category(product.getCategory())
                .quantity(product.getQuantity())
                .price(product.getPrice())
                .build();

        Product result = productService.update(product.getId(), updated);

        assertEquals("Updated Name", result.getName());
    }

    @Test
    void whenUpdateProduct_thenCategoryUpdated() {
        Product product = productService.getAll().get(0);

        Product updated = Product.builder()
                .name(product.getName())
                .category("Updated Category")
                .quantity(product.getQuantity())
                .price(product.getPrice())
                .build();

        Product result = productService.update(product.getId(), updated);

        assertEquals("Updated Category", result.getCategory());
    }

    @Test
    void whenUpdateProduct_thenQuantityUpdated() {
        Product product = productService.getAll().get(0);

        Product updated = Product.builder()
                .name(product.getName())
                .category(product.getCategory())
                .quantity(999)
                .price(product.getPrice())
                .build();

        Product result = productService.update(product.getId(), updated);

        assertEquals(999, result.getQuantity());
    }

    @Test
    void whenUpdateProduct_thenPriceUpdated() {
        Product product = productService.getAll().get(0);

        Product updated = Product.builder()
                .name(product.getName())
                .category(product.getCategory())
                .quantity(product.getQuantity())
                .price(999.99)
                .build();

        Product result = productService.update(product.getId(), updated);

        assertEquals(999.99, result.getPrice());
    }

    @Test
    void whenMultipleCreates_thenCorrectCount() {
        int before = productService.getAll().size();

        for (int i = 0; i < 5; i++) {
            productService.create(Product.builder()
                    .name("Bulk " + i)
                    .category("Bulk")
                    .quantity(i)
                    .price(i)
                    .build());
        }

        int after = productService.getAll().size();

        assertEquals(before + 5, after);
    }

    @Test
    void whenDeleteAllProducts_thenEmptyList() {
        productRepository.deleteAll();

        List<Product> products = productService.getAll();

        assertEquals(0, products.size());
    }

    @Test
    void whenCreateManyProducts_thenAllSaved() {
        List<Product> newProducts = generateProducts(10);

        productRepository.saveAll(newProducts);

        assertEquals(40, productService.getAll().size());
    }

    @Test
    void whenGetAll_thenNotNull() {
        List<Product> products = productService.getAll();
        assertEquals(false, products == null);
    }

    @Test
    void whenProductsGenerated_thenCorrectFirstElement() {
        List<Product> products = productService.getAll();
        assertEquals("Product 1", products.get(0).getName());
    }

    @Test
    void whenProductsGenerated_thenCorrectLastElement() {
        List<Product> products = productService.getAll();
        assertEquals("Product 30", products.get(29).getName());
    }

    private List<Product> generateProducts(int count) {
        List<Product> list = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            list.add(Product.builder()
                    .name("Product " + i)
                    .category("Category " + i)
                    .quantity(i * 10)
                    .price(i * 100.0)
                    .build());
        }

        return list;
    }
}
