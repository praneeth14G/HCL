package com.praneeth.fakestore.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

// body of POST and PUT requests
public record ProductRequest(

        @NotBlank(message = "title is required")
        @Size(max = 255, message = "title cannot be longer than 255 characters")
        String title,

        @NotNull(message = "price is required")
        @Positive(message = "price must be greater than 0")
        @Digits(integer = 8, fraction = 2, message = "price can have at most 8 digits and 2 decimals")
        BigDecimal price,

        @Size(max = 2000, message = "description cannot be longer than 2000 characters")
        String description,

        @NotBlank(message = "category is required")
        @Size(max = 255, message = "category cannot be longer than 255 characters")
        String category,

        @Size(max = 255, message = "image cannot be longer than 255 characters")
        @Pattern(regexp = "https?://.+", message = "image must be a valid URL")
        String image) {
}
