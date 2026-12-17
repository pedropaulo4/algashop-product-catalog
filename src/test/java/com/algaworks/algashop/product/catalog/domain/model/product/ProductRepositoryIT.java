package com.algaworks.algashop.product.catalog.domain.model.product;

import com.algaworks.algashop.product.catalog.infrastructure.persistence.MongoConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.context.annotation.Import;

import java.util.List;

@DataMongoTest
@Import(MongoConfig.class)
@Slf4j
class ProductRepositoryIT {

    @Autowired
    private ProductRepository productRepository;

    @Test
    public void shouldFilter() {
        List<Product> products = productRepository.findAllByEnabled(true);
        products.forEach(p -> log.info("Product - Id {} Nome: {}", p.getId(), p.getName()));
    }

}