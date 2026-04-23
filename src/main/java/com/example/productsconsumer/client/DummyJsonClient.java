package com.example.productsconsumer.client;

import com.example.productsconsumer.model.Product;
import com.example.productsconsumer.model.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "dummyJsonClient", url = "${dummyjson.url}")
public interface DummyJsonClient {

    @GetMapping("/products")
    ProductResponse getAllProducts(@RequestParam(value = "limit", required = false) Integer limit,
                                   @RequestParam(value = "skip", required = false) Integer skip);

    @GetMapping("/products/{id}")
    Product getProductById(@PathVariable("id") Long id);

    @GetMapping("/products/search")
    ProductResponse searchProducts(@RequestParam("q") String query);

    @GetMapping("/products/category/{category}")
    ProductResponse getProductsByCategory(@PathVariable("category") String category);
}
