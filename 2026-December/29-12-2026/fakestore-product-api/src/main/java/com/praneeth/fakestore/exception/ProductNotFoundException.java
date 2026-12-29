package com.praneeth.fakestore.exception;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Integer id) {
        super("product not found with id " + id);
    }
}
