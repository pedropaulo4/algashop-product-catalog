package com.algaworks.algashop.product.catalog.domain.model.category;

import com.algaworks.algashop.product.catalog.domain.model.DomainNotFoundException;

import java.util.UUID;

public class CategoryNotFoundException extends DomainNotFoundException {
    public CategoryNotFoundException(UUID categoryId) {
        super(String.format("Category with id %s was not found", categoryId));
    }
}
