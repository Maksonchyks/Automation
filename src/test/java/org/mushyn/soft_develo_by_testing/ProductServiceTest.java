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
import org.mushyn.soft_develo_by_testing.request.ProductCreateRequest;
import org.mushyn.soft_develo_by_testing.request.ProductUpdateRequest;
import org.mushyn.soft_develo_by_testing.respons.ApiResponse;
import org.mushyn.soft_develo_by_testing.respons.BaseMetaData;
import org.mushyn.soft_develo_by_testing.service.ProductService;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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

//    @Test
//    void whenGetAllProducts_thenReturn30Elements() {
//        List<Product> products = productService.getAll();
//        assertEquals(30, products.size());
//    }
//
//    @Test
//    void whenCreateProduct_thenCountIncreases() {
//        int before = productService.getAll().size();
//
//        productService.create(Product.builder()
//                .name("New Product")
//                .category("Test")
//                .quantity(10)
//                .price(100)
//                .build());
//
//        int after = productService.getAll().size();
//
//        assertEquals(before + 1, after);
//    }
//
//    @Test
//    void whenCreateProduct_thenProductExists() {
//        Product created = productService.create(Product.builder()
//                .name("Unique Product")
//                .category("Test")
//                .quantity(5)
//                .price(50)
//                .build());
//
//        List<Product> products = productService.getAll();
//
//        boolean exists = products.stream()
//                .anyMatch(p -> p.getId().equals(created.getId()));
//
//        assertEquals(true, exists);
//    }
//
//    @Test
//    void whenDeleteProduct_thenCountDecreases() {
//        Product product = productService.getAll().get(0);
//
//        int before = productService.getAll().size();
//
//        productService.deleteById(product.getId());
//
//        int after = productService.getAll().size();
//
//        assertEquals(before - 1, after);
//    }
//
//    @Test
//    void whenDeleteProduct_thenProductNotExists() {
//        Product product = productService.getAll().get(0);
//
//        productService.deleteById(product.getId());
//
//        boolean exists = productService.getAll().stream()
//                .anyMatch(p -> p.getId().equals(product.getId()));
//
//        assertEquals(false, exists);
//    }
//
//    @Test
//    void whenUpdateProduct_thenNameUpdated() {
//        Product product = productService.getAll().get(0);
//
//        Product updated = Product.builder()
//                .name("Updated Name")
//                .category(product.getCategory())
//                .quantity(product.getQuantity())
//                .price(product.getPrice())
//                .build();
//
//        Product result = productService.update(product.getId(), updated);
//
//        assertEquals("Updated Name", result.getName());
//    }
//
//    @Test
//    void whenUpdateProduct_thenCategoryUpdated() {
//        Product product = productService.getAll().get(0);
//
//        Product updated = Product.builder()
//                .name(product.getName())
//                .category("Updated Category")
//                .quantity(product.getQuantity())
//                .price(product.getPrice())
//                .build();
//
//        Product result = productService.update(product.getId(), updated);
//
//        assertEquals("Updated Category", result.getCategory());
//    }
//
//    @Test
//    void whenUpdateProduct_thenQuantityUpdated() {
//        Product product = productService.getAll().get(0);
//
//        Product updated = Product.builder()
//                .name(product.getName())
//                .category(product.getCategory())
//                .quantity(999)
//                .price(product.getPrice())
//                .build();
//
//        Product result = productService.update(product.getId(), updated);
//
//        assertEquals(999, result.getQuantity());
//    }
//
//    @Test
//    void whenUpdateProduct_thenPriceUpdated() {
//        Product product = productService.getAll().get(0);
//
//        Product updated = Product.builder()
//                .name(product.getName())
//                .category(product.getCategory())
//                .quantity(product.getQuantity())
//                .price(999.99)
//                .build();
//
//        Product result = productService.update(product.getId(), updated);
//
//        assertEquals(999.99, result.getPrice());
//    }
//
//    @Test
//    void whenMultipleCreates_thenCorrectCount() {
//        int before = productService.getAll().size();
//
//        for (int i = 0; i < 5; i++) {
//            productService.create(Product.builder()
//                    .name("Bulk " + i)
//                    .category("Bulk")
//                    .quantity(i)
//                    .price(i)
//                    .build());
//        }
//
//        int after = productService.getAll().size();
//
//        assertEquals(before + 5, after);
//    }
//
//    @Test
//    void whenDeleteAllProducts_thenEmptyList() {
//        productRepository.deleteAll();
//
//        List<Product> products = productService.getAll();
//
//        assertEquals(0, products.size());
//    }
//
//    @Test
//    void whenCreateManyProducts_thenAllSaved() {
//        List<Product> newProducts = generateProducts(10);
//
//        productRepository.saveAll(newProducts);
//
//        assertEquals(40, productService.getAll().size());
//    }
//
//    @Test
//    void whenGetAll_thenNotNull() {
//        List<Product> products = productService.getAll();
//        assertEquals(false, products == null);
//    }
//
//    @Test
//    void whenProductsGenerated_thenCorrectFirstElement() {
//        List<Product> products = productService.getAll();
//        assertEquals("Product 1", products.get(0).getName());
//    }
//
//    @Test
//    void whenProductsGenerated_thenCorrectLastElement() {
//        List<Product> products = productService.getAll();
//        assertEquals("Product 30", products.get(29).getName());
//    }
//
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

    @Test
    void whenProductIsPresentThenReturnAsOkApiResponse() {
        // given
        String id = productRepository.findAll().get(0).getId();
        // when
        Product product = productService.getById(id);
        ApiResponse<BaseMetaData, Product> response = productService.getByIdAsApiResponse(id);
        //then
        assertNotNull(response);
        assertFalse(response.getData().isEmpty());
        assertNotNull(response.getData().get(0));
        assertTrue(response.getMeta().isSuccess());
        assertEquals(200, response.getMeta().getCode());
        assertNull(response.getMeta().getErrorMessage());
        assertEquals(product, response.getData().get(0));
    }

    @Test
    void whenProductIsNotPresentThenReturn400ApiResponseCode_404() {
        // given
        String id = "43d2cf1f46bfc140b27d0768";
        // when
        Product product = productService.getById(id);
        ApiResponse<BaseMetaData, Product> response = productService.getByIdAsApiResponse(id);
        //then
        assertNotNull(response);
        assertTrue(response.getData().isEmpty());
        assertFalse(response.getMeta().isSuccess());
        assertEquals(404, response.getMeta().getCode());
        assertNotNull(response.getMeta().getErrorMessage());
        assertEquals("Not found",response.getMeta().getErrorMessage());
    }

    @Test
    void whenGetAllAsApiResponse_thenReturn30Products() {

        ApiResponse<BaseMetaData, Product> response =
                productService.getAllAsApiResponse();

        assertNotNull(response);
        assertTrue(response.getMeta().isSuccess());
        assertEquals(200, response.getMeta().getCode());

        assertNotNull(response.getData());
        assertEquals(30, response.getData().size());
    }

    @Test
    void whenCreateProduct_thenReturnSavedProduct() {
        Product product = Product.builder()
                .name("Test")
                .category("Test")
                .quantity(10)
                .price(100.0)
                .build();

        Product saved = productService.create(product);

        assertNotNull(saved.getId());
        assertEquals("Test", saved.getName());
    }

    @Test
    void whenCreateProductByDto_thenReturnSavedProduct() {
        ProductCreateRequest request = new ProductCreateRequest(
                "DTO Product",
                "Category",
                5,
                50.0
        );

        Product saved = productService.create(request);

        assertNotNull(saved);
        assertEquals("DTO Product", saved.getName());
    }

    @Test
    void whenUpdateProduct_thenReturnUpdatedProduct() {
        Product existing = productRepository.findAll().get(0);

        Product update = Product.builder()
                .name("Updated")
                .category("Updated")
                .quantity(999)
                .price(999.0)
                .build();

        Product result = productService.update(existing.getId(), update);

        assertEquals("Updated", result.getName());
        assertEquals(999, result.getQuantity());
    }

    @Test
    void whenUpdateProductNotFound_thenThrowException() {
        Product update = Product.builder()
                .name("X")
                .category("X")
                .quantity(1)
                .price(1.0)
                .build();

        assertThrows(RuntimeException.class, () ->
                productService.update("invalid-id", update)
        );
    }

    @Test
    void whenDeleteById_thenRepositoryShouldBeSmaller() {
        Product product = productRepository.findAll().get(0);

        productService.deleteById(product.getId());

        assertFalse(productRepository.findById(product.getId()).isPresent());
    }

    @Test
    void whenDeleteAll_thenRepositoryIsEmpty() {
        productService.deleteAll();

        assertTrue(productRepository.findAll().isEmpty());
    }

    @Test
    void whenCreateProduct_thenReturnApiResponseSuccess() {

        Product product = Product.builder()
                .name("Api Create")
                .category("Test")
                .quantity(1)
                .price(10.0)
                .build();

        Product saved = productService.create(product);

        ApiResponse<BaseMetaData, Product> response =
                productService.getByIdAsApiResponse(saved.getId());

        assertNotNull(response);
        assertTrue(response.getMeta().isSuccess());
        assertEquals(200, response.getMeta().getCode());

        assertNotNull(response.getData());
        assertEquals(saved, response.getData().get(0));
    }
    @Test
    void whenCreateProductByDto_thenReturnApiResponseSuccess() {

        ProductCreateRequest request = new ProductCreateRequest(
                "DTO Api",
                "Category",
                2,
                20.0
        );

        Product saved = productService.create(request);

        ApiResponse<BaseMetaData, Product> response =
                productService.getByIdAsApiResponse(saved.getId());

        assertTrue(response.getMeta().isSuccess());
        assertEquals(200, response.getMeta().getCode());
        assertEquals(saved.getName(), response.getData().get(0).getName());
    }

    @Test
    void whenUpdateProduct_thenReturnApiResponseUpdated() {

        Product existing = productRepository.findAll().get(0);

        Product update = Product.builder()
                .name("Api Updated")
                .category("New")
                .quantity(777)
                .price(777.0)
                .build();

        productService.update(existing.getId(), update);

        ApiResponse<BaseMetaData, Product> response =
                productService.getByIdAsApiResponse(existing.getId());

        assertTrue(response.getMeta().isSuccess());
        assertEquals("Api Updated", response.getData().get(0).getName());
    }

    @Test
    void whenUpdateProductByDto_thenReturnApiResponse() {

        Product existing = productRepository.findAll().get(0);

        ProductUpdateRequest request = new ProductUpdateRequest(
                existing.getId(),
                "DTO Updated",
                "Category",
                9,
                99.0
        );

        productService.updateRequest(request);

        ApiResponse<BaseMetaData, Product> response =
                productService.getByIdAsApiResponse(existing.getId());

        assertTrue(response.getMeta().isSuccess());
        assertEquals("DTO Updated", response.getData().get(0).getName());
    }

    @Test
    void whenDeleteProduct_thenApiResponseNotFound() {

        Product product = productRepository.findAll().get(0);

        productService.deleteById(product.getId());

        ApiResponse<BaseMetaData, Product> response =
                productService.getByIdAsApiResponse(product.getId());

        assertFalse(response.getMeta().isSuccess());
        assertEquals(404, response.getMeta().getCode());
        assertEquals("Not found", response.getMeta().getErrorMessage());
    }

    @Test
    void whenCreateAll_thenRepositoryIncreased() {

        List<Product> newProducts = List.of(
                Product.builder().name("A").category("A").quantity(1).price(1.0).build(),
                Product.builder().name("B").category("B").quantity(2).price(2.0).build()
        );

        productService.createAll(newProducts);

        List<Product> all = productService.getAll();

        assertTrue(all.size() >= 32); // 30 + 2
    }

    @Test
    void whenDeleteAll_thenAllApiResponsesReturnNotFound() {

        productService.deleteAll();

        List<Product> all = productService.getAll();

        assertTrue(all.isEmpty());

        ApiResponse<BaseMetaData, Product> response =
                productService.getByIdAsApiResponse("any-id");

        assertFalse(response.getMeta().isSuccess());
        assertEquals(404, response.getMeta().getCode());
    }
}
