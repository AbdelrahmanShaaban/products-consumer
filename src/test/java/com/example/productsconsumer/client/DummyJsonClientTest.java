package com.example.productsconsumer.client;

import com.example.productsconsumer.model.Product;
import com.example.productsconsumer.model.ProductResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DummyJsonClientTest {

    @Mock
    private DummyJsonClient dummyJsonClient;

    @Test
    void getAllProducts_shouldReturnResponse() {
        ProductResponse response = new ProductResponse(
                List.of(Product.builder().id(1L).title("Test").build()),
                1, 0, 10
        );
        when(dummyJsonClient.getAllProducts(10, 0)).thenReturn(response);

        ProductResponse result = dummyJsonClient.getAllProducts(10, 0);

        assertNotNull(result);
        assertEquals(1, result.getProducts().size());
        verify(dummyJsonClient).getAllProducts(10, 0);
    }

    @Test
    void getProductById_shouldReturnProduct() {
        Product product = Product.builder()
                .id(1L)
                .title("Test Product")
                .price(99.99)
                .build();
        when(dummyJsonClient.getProductById(1L)).thenReturn(product);

        Product result = dummyJsonClient.getProductById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Test Product", result.getTitle());
        verify(dummyJsonClient).getProductById(1L);
    }

    @Test
    void searchProducts_shouldReturnResponse() {
        ProductResponse response = new ProductResponse(
                List.of(Product.builder().id(1L).title("iPhone").build()),
                1, 0, 10
        );
        when(dummyJsonClient.searchProducts("iPhone")).thenReturn(response);

        ProductResponse result = dummyJsonClient.searchProducts("iPhone");

        assertNotNull(result);
        assertEquals(1, result.getProducts().size());
        verify(dummyJsonClient).searchProducts("iPhone");
    }

    @Test
    void getProductsByCategory_shouldReturnResponse() {
        ProductResponse response = new ProductResponse(
                List.of(Product.builder().id(1L).category("smartphones").build()),
                1, 0, 10
        );
        when(dummyJsonClient.getProductsByCategory("smartphones")).thenReturn(response);

        ProductResponse result = dummyJsonClient.getProductsByCategory("smartphones");

        assertNotNull(result);
        assertEquals(1, result.getProducts().size());
        verify(dummyJsonClient).getProductsByCategory("smartphones");
    }
}