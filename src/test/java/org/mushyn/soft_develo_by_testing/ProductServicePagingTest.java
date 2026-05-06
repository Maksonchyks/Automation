package org.mushyn.soft_develo_by_testing;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class ProductServicePagingTest
    @version 1.0.0
    @since 15.04.2026 - 21.43
*/

import org.junit.jupiter.api.*;
import org.mushyn.soft_develo_by_testing.model.Product;
import org.mushyn.soft_develo_by_testing.repository.ProductRepository;
import org.mushyn.soft_develo_by_testing.request.ProductPageRequest;
import org.mushyn.soft_develo_by_testing.respons.ApiResponse;
import org.mushyn.soft_develo_by_testing.respons.PaginationMetaData;
import org.mushyn.soft_develo_by_testing.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ProductServicePagingTest {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    void setup() {
        productRepository.deleteAll();
        productRepository.saveAll(generateProducts(30));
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

    @Test
    void whenHappyPathThenOk() {
        // given
        ProductPageRequest request = new ProductPageRequest(0, 5);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertNotNull(response);
        assertEquals(5, response.getData().size());

        List<String> ids = response.getData()
                .stream()
                .map(Product::getId)
                .toList();

        List<String> sorted = new ArrayList<>(ids);
        sorted.sort(Comparator.reverseOrder());

        assertEquals(sorted, ids);
    }

    @Test
    void whenSizeIs7AndPageIs4ThenIsLastTrueAndSizeEquals2() {
        // given
        ProductPageRequest request = new ProductPageRequest(4, 7);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertNotNull(response);
        assertTrue(response.getMeta().isLast());
        assertEquals(2, response.getData().size());
    }

    @Test
    void whenTheListIsEmptyThenErrorMessageHasTheWarning() {
        // given
        productRepository.deleteAll();
        ProductPageRequest request = new ProductPageRequest(0, 5);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertNotNull(response.getMeta().getErrorMessage());
        assertTrue(response.getData().isEmpty());
    }

    @Test
    void whenTheListIsEmptyThenMetadataAndDataAreNotNull() {
        // given
        productRepository.deleteAll();
        ProductPageRequest request = new ProductPageRequest(0, 5);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertNotNull(response);
        assertNotNull(response.getMeta());
        assertNotNull(response.getData());
    }

    @Test
    void whenPageValueIsOutOfRangeThenErrorMessageHasTheWarning() {
        // given
        ProductPageRequest request = new ProductPageRequest(999, 5);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertNotNull(response.getMeta().getErrorMessage());
        assertTrue(response.getData().isEmpty());
    }

    @Test
    void whenPageIsZeroThenFirstIsTrue() {
        // given
        ProductPageRequest request = new ProductPageRequest(0, 5);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertTrue(response.getMeta().isFirst());
    }

    @Test
    void whenPageIsLastThenIsLastTrue() {
        // given
        ProductPageRequest request = new ProductPageRequest(5, 5);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertTrue(response.getMeta().isLast());
    }

    @Test
    void whenSizeIsOneThenEachPageHasSingleElement() {
        // given
        ProductPageRequest request = new ProductPageRequest(0, 1);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertEquals(1, response.getData().size());
    }

    @Test
    void whenPageSizeIsEqualToTotalElementsThenSinglePage() {
        // given
        int total = productRepository.findAll().size();
        ProductPageRequest request = new ProductPageRequest(0, total);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertEquals(1, response.getMeta().getTotalPages());
        assertTrue(response.getMeta().isLast());
    }

    @Test
    void whenNegativePageThenThrowException() {
        // given
        ProductPageRequest request = new ProductPageRequest(-1, 5);

        // when & then
        assertThrows(IllegalArgumentException.class, () ->
                productService.getProductsPage(request));
    }

    @Test
    void whenNegativeSizeThenThrowException() {
        // given
        ProductPageRequest request = new ProductPageRequest(0, -1);

        // when & then
        assertThrows(IllegalArgumentException.class, () ->
                productService.getProductsPage(request));
    }

    @Test
    void whenPageIsMiddleThenIsFirstAndIsLastFalse() {
        // given
        ProductPageRequest request = new ProductPageRequest(2, 5);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertFalse(response.getMeta().isFirst());
        assertFalse(response.getMeta().isLast());
    }

    @Test
    void whenTotalElementsMatchesRepositorySizeThenCorrect() {
        // given
        int expected = productRepository.findAll().size();
        ProductPageRequest request = new ProductPageRequest(0, 5);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertEquals(expected, response.getMeta().getTotalElements());
    }

    @Test
    void whenPageSizeBigThenReturnAllInOnePage() {
        // given
        int total = productRepository.findAll().size();
        ProductPageRequest request = new ProductPageRequest(0, total + 10);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertEquals(total, response.getData().size());
    }

    @Test
    void whenRepositoryHasDataThenDataIsSortedDesc() {
        // given
        ProductPageRequest request = new ProductPageRequest(0, 5);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        List<Product> data = response.getData();
        assertTrue(data.size() > 1);
        assertTrue(data.get(0).getId().compareTo(data.get(1).getId()) >= 0);
    }

    @Test
    void whenMetaCodeIs200ThenSuccessTrue() {
        // given
        ProductPageRequest request = new ProductPageRequest(0, 5);

        // when
        ApiResponse<PaginationMetaData, Product> response =
                productService.getProductsPage(request);

        // then
        assertEquals(200, response.getMeta().getCode());
        assertTrue(response.getMeta().isSuccess());
    }
}
