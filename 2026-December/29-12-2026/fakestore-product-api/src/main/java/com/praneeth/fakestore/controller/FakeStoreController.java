package com.praneeth.fakestore.controller;

import com.praneeth.fakestore.client.FakeStoreClient;
import com.praneeth.fakestore.dto.FakeStoreProduct;
import com.praneeth.fakestore.dto.ImportResult;
import com.praneeth.fakestore.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fakestore")
public class FakeStoreController {

    private final FakeStoreClient fakeStoreClient;
    private final ProductService productService;

    public FakeStoreController(FakeStoreClient fakeStoreClient, ProductService productService) {
        this.fakeStoreClient = fakeStoreClient;
        this.productService = productService;
    }

    // live products from fakestoreapi.com, or only one category: ?category=electronics
    @GetMapping("/products")
    public List<FakeStoreProduct> getProducts(@RequestParam(required = false) String category) {
        if (category != null) {
            return fakeStoreClient.getProductsByCategory(category);
        }
        return fakeStoreClient.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public FakeStoreProduct getProduct(@PathVariable Integer id) {
        return fakeStoreClient.getProduct(id);
    }

    // save the FakeStore products in our own database
    @PostMapping("/import")
    public ImportResult importProducts() {
        return productService.importFromFakeStore();
    }
}
