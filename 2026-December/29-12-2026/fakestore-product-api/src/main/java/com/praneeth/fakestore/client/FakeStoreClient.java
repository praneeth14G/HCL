package com.praneeth.fakestore.client;

import com.praneeth.fakestore.dto.FakeStoreProduct;
import com.praneeth.fakestore.exception.FakeStoreApiException;
import com.praneeth.fakestore.exception.ProductNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.List;

@Component
public class FakeStoreClient {

    private final RestClient restClient;

    public FakeStoreClient(RestClient.Builder builder, @Value("${fakestore.base-url}") String baseUrl) {
        this.restClient = builder.baseUrl(baseUrl).build();
    }

    public List<FakeStoreProduct> getAllProducts() {
        return getList("/products");
    }

    public List<FakeStoreProduct> getProductsByCategory(String category) {
        return getList("/products/category/{category}", category);
    }

    public FakeStoreProduct getProduct(Integer id) {
        FakeStoreProduct product;
        try {
            product = restClient.get().uri("/products/{id}", id).retrieve().body(FakeStoreProduct.class);
        } catch (RestClientException e) {
            throw new FakeStoreApiException(e);
        }
        // FakeStore sends 200 with an empty body when the id does not exist
        if (product == null) {
            throw new ProductNotFoundException(id);
        }
        return product;
    }

    private List<FakeStoreProduct> getList(String uri, Object... variables) {
        try {
            FakeStoreProduct[] products = restClient.get().uri(uri, variables)
                    .retrieve().body(FakeStoreProduct[].class);
            return products == null ? List.of() : List.of(products);
        } catch (RestClientException e) {
            throw new FakeStoreApiException(e);
        }
    }
}
