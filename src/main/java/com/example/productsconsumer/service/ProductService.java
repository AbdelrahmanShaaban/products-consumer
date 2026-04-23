package com.example.productsconsumer.service;

import com.example.productsconsumer.client.DummyJsonClient;
import com.example.productsconsumer.model.Product;
import com.example.productsconsumer.model.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final DummyJsonClient dummyJsonClient;

    public ProductResponse listProducts(Integer limit, Integer skip) {
        return dummyJsonClient.getAllProducts(limit, skip);
    }

    public Product getProduct(Long id) {
        return dummyJsonClient.getProductById(id);
    }

    public List<Product> search(String query) {
        return dummyJsonClient.searchProducts(query).getProducts();
    }

    public List<Product> getByCategory(String category) {
        return dummyJsonClient.getProductsByCategory(category).getProducts();
    }
}
