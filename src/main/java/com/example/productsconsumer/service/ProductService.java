package com.example.productsconsumer.service;

import com.example.productsconsumer.client.DummyJsonClient;
import com.example.productsconsumer.common.exception.ResourceNotFoundException;
import com.example.productsconsumer.dto.Product;
import com.example.productsconsumer.dto.ProductResponse;
import com.example.productsconsumer.service.impl.ProductServiceImpl;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService implements ProductServiceImpl {

    private final DummyJsonClient dummyJsonClient;

    public ProductResponse listProducts(Integer limit, Integer skip) {
        return dummyJsonClient.getAllProducts(limit, skip);
    }

    public Product getProduct(Long id) {

        try {
            return dummyJsonClient.getProductById(id);
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException("Product with id " + id + " not found");
        }
    }

    public List<Product> search(String query) {
        return ensureNotEmpty(
                dummyJsonClient.searchProducts(query),
                "No products found for: " + query
        );
    }

    public List<Product> getByCategory(String category) {

        return ensureNotEmpty(
                dummyJsonClient.getProductsByCategory(category),
                "No products found for: " + category
        );
    }

    private List<Product> ensureNotEmpty(ProductResponse body, String message) {
        if (body == null || body.getProducts() == null || body.getProducts().isEmpty()) {
            throw new ResourceNotFoundException(message);
        }
        return body.getProducts();
    }
}
