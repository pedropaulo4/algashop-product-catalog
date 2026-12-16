package com.algaworks.algashop.product.catalog.domain.model;

public class DomainNotFoundException extends RuntimeException{

    public DomainNotFoundException() {
    }

    public DomainNotFoundException(String message) {
        super(message);
    }

    public DomainNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public DomainNotFoundException(Throwable cause) {
        super(cause);
    }

    public DomainNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
