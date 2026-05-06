package org.mushyn.soft_develo_by_testing.request;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class ProductUptadeRequest
    @version 1.0.0
    @since 15.04.2026 - 20.43
*/

public record ProductUpdateRequest(String id, String productName, String category, int quantity, double price) {
}
