package com.example.productsconsumer.service.impl;

import com.example.productsconsumer.dto.Product;
import com.example.productsconsumer.dto.ProductResponse;

import java.util.List;

public interface ProductServiceImpl {

    ProductResponse listProducts(Integer limit, Integer skip) ;

    Product getProduct(Long id) ;

    List<Product> search(String query);

    List<Product> getByCategory(String category);
}
