package com.example.productsconsumer.controller;

import com.example.productsconsumer.dto.Product;
import com.example.productsconsumer.dto.ProductResponse;
import com.example.productsconsumer.service.ProductService;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Bucket4j;
import io.github.bucket4j.Refill;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Duration;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
@Import(ProductControllerTest.TestConfig.class)
class ProductControllerTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        public Bucket bucket() {
            Bandwidth limit = Bandwidth.classic(5, Refill.smooth(5, Duration.ofMinutes(1)));
            return Bucket4j.builder().addLimit(limit).build();
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Test
    void getAllProducts_shouldReturnProducts() throws Exception {
        Product product = Product.builder()
                .id(1L)
                .title("Test Product")
                .price(99.99)
                .build();
        ProductResponse response = new ProductResponse(List.of(product), 1, 0, 10);

        when(productService.listProducts(any(), any())).thenReturn(response);

        mockMvc.perform(get("/api/v1/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.products").isArray())
                .andExpect(jsonPath("$.data.products[0].id").value(1))
                .andExpect(jsonPath("$.data.products[0].title").value("Test Product"));
    }

    @Test
    void getAllProducts_withLimitAndSkip_shouldReturnProducts() throws Exception {
        ProductResponse response = new ProductResponse(List.of(), 0, 10, 10);

        when(productService.listProducts(10, 5)).thenReturn(response);

        mockMvc.perform(get("/api/v1/products")
                        .param("limit", "10")
                        .param("skip", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }

    @Test
    void getById_shouldReturnProduct() throws Exception {
        Product product = Product.builder()
                .id(1L)
                .title("Test Product")
                .price(99.99)
                .build();

        when(productService.getProduct(1L)).thenReturn(product);

        mockMvc.perform(get("/api/v1/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.title").value("Test Product"));
    }

    @Test
    void search_shouldReturnProducts() throws Exception {
        Product product = Product.builder()
                .id(1L)
                .title("iPhone")
                .build();

        when(productService.search("iPhone")).thenReturn(List.of(product));

        mockMvc.perform(get("/api/v1/products/search")
                        .param("item", "iPhone"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].title").value("iPhone"));
    }

    @Test
    void byCategory_shouldReturnProducts() throws Exception {
        Product product = Product.builder()
                .id(1L)
                .title("Smartphone")
                .category("smartphones")
                .build();

        when(productService.getByCategory("smartphones")).thenReturn(List.of(product));

        mockMvc.perform(get("/api/v1/products/category/smartphones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].category").value("smartphones"));
    }
}