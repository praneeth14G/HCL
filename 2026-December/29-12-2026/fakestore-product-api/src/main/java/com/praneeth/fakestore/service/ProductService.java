package com.praneeth.fakestore.service;

import com.praneeth.fakestore.client.FakeStoreClient;
import com.praneeth.fakestore.dto.FakeStoreProduct;
import com.praneeth.fakestore.dto.ImportResult;
import com.praneeth.fakestore.dto.ProductRequest;
import com.praneeth.fakestore.exception.DuplicateProductException;
import com.praneeth.fakestore.exception.ProductNotFoundException;
import com.praneeth.fakestore.model.Product;
import com.praneeth.fakestore.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final FakeStoreClient fakeStoreClient;

    public ProductService(ProductRepository productRepository, FakeStoreClient fakeStoreClient) {
        this.productRepository = productRepository;
        this.fakeStoreClient = fakeStoreClient;
    }

    public Product createProduct(ProductRequest request) {
        String title = request.title().trim();
        checkTitleIsFree(title, null);
        return productRepository.save(new Product(title, request.price(), request.description(),
                request.category(), request.image()));
    }

    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public Product getProduct(Integer id) {
        return productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product updateProduct(Integer id, ProductRequest request) {
        Product product = getProduct(id);
        String title = request.title().trim();
        checkTitleIsFree(title, id);

        product.setTitle(title);
        product.setPrice(request.price());
        product.setDescription(request.description());
        product.setCategory(request.category());
        product.setImage(request.image());
        return productRepository.save(product);
    }

    public void deleteProduct(Integer id) {
        productRepository.delete(getProduct(id));
    }

    // copies FakeStore products into our database, products we already have are skipped
    public ImportResult importFromFakeStore() {
        List<FakeStoreProduct> products = fakeStoreClient.getAllProducts();
        int imported = 0;
        for (FakeStoreProduct p : products) {
            String title = p.title().trim();
            if (productRepository.findByTitleIgnoreCase(title).isEmpty()) {
                productRepository.save(new Product(title, p.price(), p.description(), p.category(), p.image()));
                imported++;
            }
        }
        return new ImportResult(imported, products.size() - imported);
    }

    // title should not belong to some other product
    private void checkTitleIsFree(String title, Integer ownId) {
        productRepository.findByTitleIgnoreCase(title)
                .filter(existing -> !existing.getId().equals(ownId))
                .ifPresent(existing -> {
                    throw new DuplicateProductException(title);
                });
    }
}
