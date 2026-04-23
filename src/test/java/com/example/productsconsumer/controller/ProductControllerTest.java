package com.example.productsconsumer.controller;

import com.example.productsconsumer.model.Product;
import com.example.productsconsumer.model.ProductResponse;
import com.example.productsconsumer.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Test
    void getAll_shouldReturnProducts() throws Exception {
        Product product = Product.builder()
                .id(1L)
                .title("Test Product")
                .price(99.99)
                .build();
        ProductResponse response = new ProductResponse(List.of(product), 1, 0, 10);

        when(productService.listProducts(any(), any())).thenReturn(response);

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.products").isArray())
                .andExpect(jsonPath("$.products[0].id").value(1))
                .andExpect(jsonPath("$.products[0].title").value("Test Product"));
    }

    @Test
    void getAll_withLimitAndSkip_shouldReturnProducts() throws Exception {
        ProductResponse response = new ProductResponse(List.of(), 0, 10, 10);

        when(productService.listProducts(10, 5)).thenReturn(response);

        mockMvc.perform(get("/api/products")
                        .param("limit", "10")
                        .param("skip", "5"))
                .andExpect(status().isOk());
    }

    @Test
    void getById_shouldReturnProduct() throws Exception {
        Product product = Product.builder()
                .id(1L)
                .title("Test Product")
                .price(99.99)
                .build();

        when(productService.getProduct(1L)).thenReturn(product);

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Test Product"));
    }

    @Test
    void search_shouldReturnProducts() throws Exception {
        Product product = Product.builder()
                .id(1L)
                .title("iPhone")
                .build();

        when(productService.search("iPhone")).thenReturn(List.of(product));

        mockMvc.perform(get("/api/products/search")
                        .param("q", "iPhone"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("iPhone"));
    }

    @Test
    void byCategory_shouldReturnProducts() throws Exception {
        Product product = Product.builder()
                .id(1L)
                .title("Smartphone")
                .category("smartphones")
                .build();

        when(productService.getByCategory("smartphones")).thenReturn(List.of(product));

        mockMvc.perform(get("/api/products/category/smartphones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].category").value("smartphones"));
    }
}