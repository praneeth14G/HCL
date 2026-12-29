package com.praneeth.fakestore.controller;

import com.praneeth.fakestore.dto.PageResponse;
import com.praneeth.fakestore.dto.ProductRequest;
import com.praneeth.fakestore.model.Product;
import com.praneeth.fakestore.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // create a product
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductRequest request) {
        Product saved = productService.createProduct(request);
        return ResponseEntity.created(URI.create("/products/" + saved.getId())).body(saved);
    }

    // get all products page by page: /products?page=0&size=5&sortBy=price&direction=desc
    @GetMapping
    public PageResponse<Product> getAllProducts(
            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "page cannot be less than 0") int page,

            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "size must be at least 1")
            @Max(value = 100, message = "size cannot be more than 100") int size,

            @RequestParam(defaultValue = "id")
            @Pattern(regexp = "id|title|price|category",
                    message = "sortBy must be id, title, price or category") String sortBy,

            @RequestParam(defaultValue = "asc")
            @Pattern(regexp = "asc|desc", message = "direction must be asc or desc") String direction) {

        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        if (!sortBy.equals("id")) {
            sort = sort.and(Sort.by("id")); // keeps the order fixed when values are equal
        }
        return PageResponse.from(productService.getAllProducts(PageRequest.of(page, size, sort)));
    }

    // get one product by id
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Integer id) {
        return productService.getProduct(id);
    }

    // update a product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Integer id, @Valid @RequestBody ProductRequest request) {
        return productService.updateProduct(id, request);
    }

    // delete a product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Integer id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
