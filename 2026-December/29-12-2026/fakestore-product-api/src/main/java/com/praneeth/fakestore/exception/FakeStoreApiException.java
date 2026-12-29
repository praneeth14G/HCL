package com.praneeth.fakestore.exception;

public class FakeStoreApiException extends RuntimeException {

    public FakeStoreApiException(Throwable cause) {
        super("could not get data from FakeStore API", cause);
    }
}
