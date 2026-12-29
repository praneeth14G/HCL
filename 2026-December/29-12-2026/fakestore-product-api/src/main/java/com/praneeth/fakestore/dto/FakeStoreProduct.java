package com.praneeth.fakestore.dto;

import java.math.BigDecimal;

// product as returned by fakestoreapi.com
public record FakeStoreProduct(Integer id, String title, BigDecimal price, String description,
                               String category, String image, Rating rating) {

    public record Rating(double rate, int count) {
    }
}
