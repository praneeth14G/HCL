package com.praneeth.fakestore.exception;

public class DuplicateProductException extends RuntimeException {

    public DuplicateProductException(String title) {
        super("product already exists with title '" + title + "'");
    }
}
