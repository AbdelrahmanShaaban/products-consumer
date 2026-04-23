package com.example.productsconsumer.service;

import com.example.productsconsumer.client.DummyJsonClient;
import com.example.productsconsumer.model.Product;
import com.example.productsconsumer.model.ProductResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private DummyJsonClient dummyJsonClient;

    @InjectMocks
    private ProductService productService;

    private Product testProduct;
    private ProductResponse testResponse;

    @BeforeEach
    void setUp() {
        testProduct = Product.builder()
                .id(1L)
                .title("Test Product")
                .description("Test Description")
                .category("electronics")
                .price(99.99)
                .rating(4.5)
                .build();

        testResponse = new ProductResponse(
                List.of(testProduct),
                1,
                0,
                10
        );
    }

    @Test
    void listProducts_shouldReturnProducts() {
        when(dummyJsonClient.getAllProducts(10, 0)).thenReturn(testResponse);

        ProductResponse result = productService.listProducts(10, 0);

        assertNotNull(result);
        assertEquals(1, result.getProducts().size());
        assertEquals("Test Product", result.getProducts().get(0).getTitle());
        verify(dummyJsonClient, times(1)).getAllProducts(10, 0);
    }

    @Test
    void listProducts_withNullParams_shouldCallClient() {
        when(dummyJsonClient.getAllProducts(null, null)).thenReturn(testResponse);

        ProductResponse result = productService.listProducts(null, null);

        assertNotNull(result);
        verify(dummyJsonClient).getAllProducts(null, null);
    }

    @Test
    void getProduct_shouldReturnProduct() {
        when(dummyJsonClient.getProductById(1L)).thenReturn(testProduct);

        Product result = productService.getProduct(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Test Product", result.getTitle());
        verify(dummyJsonClient, times(1)).getProductById(1L);
    }

    @Test
    void search_shouldReturnProducts() {
        when(dummyJsonClient.searchProducts("phone")).thenReturn(testResponse);

        List<Product> result = productService.search("phone");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test Product", result.get(0).getTitle());
        verify(dummyJsonClient, times(1)).searchProducts("phone");
    }

    @Test
    void getByCategory_shouldReturnProducts() {
        when(dummyJsonClient.getProductsByCategory("electronics")).thenReturn(testResponse);

        List<Product> result = productService.getByCategory("electronics");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("electronics", result.get(0).getCategory());
        verify(dummyJsonClient, times(1)).getProductsByCategory("electronics");
    }
}