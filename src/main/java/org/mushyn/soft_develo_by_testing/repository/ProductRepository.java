package org.mushyn.soft_develo_by_testing.repository;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class ProductRepository
    @version 1.0.0
    @since 05.04.2026 - 23.56
*/

import org.mushyn.soft_develo_by_testing.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
}
