package com.praneeth.fakestore;

import com.praneeth.fakestore.client.FakeStoreClient;
import com.praneeth.fakestore.dto.FakeStoreProduct;
import com.praneeth.fakestore.exception.FakeStoreApiException;
import com.praneeth.fakestore.model.Product;
import com.praneeth.fakestore.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
class ProductControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductRepository productRepository;

    // so that tests do not depend on the internet
    @MockitoBean
    private FakeStoreClient fakeStoreClient;

    private Product mouse;

    @BeforeEach
    void setUp() {
        productRepository.deleteAll();
        mouse = save("Mouse", "499.00");
    }

    private Product save(String title, String price) {
        return productRepository.save(new Product(title, new BigDecimal(price), "test", "electronics", null));
    }

    private String json(String title, String price) {
        return """
                {"title": "%s", "price": %s, "description": "test", "category": "electronics"}
                """.formatted(title, price);
    }

    @Test
    void createProduct() throws Exception {
        mockMvc.perform(post("/products").contentType(MediaType.APPLICATION_JSON)
                        .content(json("Keyboard", "1299.50")))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.price").value(1299.50));
    }

    @Test
    void createProductWithWrongData() throws Exception {
        mockMvc.perform(post("/products").contentType(MediaType.APPLICATION_JSON)
                        .content(json("", "-5")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.title").value("title is required"))
                .andExpect(jsonPath("$.errors.price").value("price must be greater than 0"));
    }

    @Test
    void createProductWithBrokenJson() throws Exception {
        mockMvc.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content("{\"title\": "))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createProductWithSameTitle() throws Exception {
        mockMvc.perform(post("/products").contentType(MediaType.APPLICATION_JSON)
                        .content(json("mouse", "100")))
                .andExpect(status().isConflict());
    }

    @Test
    void getProductsWithPagination() throws Exception {
        save("Keyboard", "1299.50");
        save("Monitor", "8999.00");

        mockMvc.perform(get("/products?page=0&size=2&sortBy=price&direction=desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].title").value("Monitor"))
                .andExpect(jsonPath("$.totalElements").value(3))
                .andExpect(jsonPath("$.totalPages").value(2))
                .andExpect(jsonPath("$.last").value(false));
    }

    @Test
    void getProductsWithWrongParams() throws Exception {
        mockMvc.perform(get("/products?page=-1&size=0&sortBy=abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.page").exists())
                .andExpect(jsonPath("$.errors.size").exists())
                .andExpect(jsonPath("$.errors.sortBy").exists());
    }

    @Test
    void getProductById() throws Exception {
        mockMvc.perform(get("/products/" + mouse.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Mouse"));
        mockMvc.perform(get("/products/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("product not found with id 999999"));
        mockMvc.perform(get("/products/abc"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateProduct() throws Exception {
        mockMvc.perform(put("/products/" + mouse.getId()).contentType(MediaType.APPLICATION_JSON)
                        .content(json("Mouse", "599")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price").value(599));
        mockMvc.perform(put("/products/999999").contentType(MediaType.APPLICATION_JSON)
                        .content(json("Lamp", "599")))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateProductToTitleOfAnother() throws Exception {
        save("Keyboard", "1299.50");
        mockMvc.perform(put("/products/" + mouse.getId()).contentType(MediaType.APPLICATION_JSON)
                        .content(json("Keyboard", "599")))
                .andExpect(status().isConflict());
    }

    @Test
    void deleteProduct() throws Exception {
        mockMvc.perform(delete("/products/" + mouse.getId()))
                .andExpect(status().isNoContent());
        mockMvc.perform(delete("/products/" + mouse.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    void wrongUrlAndMethod() throws Exception {
        mockMvc.perform(get("/abc")).andExpect(status().isNotFound());
        mockMvc.perform(patch("/products")).andExpect(status().isMethodNotAllowed());
    }

    @Test
    void importSkipsExistingProducts() throws Exception {
        when(fakeStoreClient.getAllProducts()).thenReturn(List.of(
                new FakeStoreProduct(1, "Mouse ", new BigDecimal("10"), "a", "electronics", null, null),
                new FakeStoreProduct(2, "Ring", new BigDecimal("168"), "b", "jewelery", null, null)));

        mockMvc.perform(post("/fakestore/import"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.imported").value(1))
                .andExpect(jsonPath("$.skipped").value(1));
    }

    @Test
    void fakeStoreIsDown() throws Exception {
        when(fakeStoreClient.getAllProducts())
                .thenThrow(new FakeStoreApiException(new RuntimeException("timeout")));

        mockMvc.perform(get("/fakestore/products"))
                .andExpect(status().isBadGateway());
    }
}
