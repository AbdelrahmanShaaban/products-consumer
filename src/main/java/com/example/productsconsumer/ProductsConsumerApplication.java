package com.example.productsconsumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ProductsConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductsConsumerApplication.class, args);
    }
}
