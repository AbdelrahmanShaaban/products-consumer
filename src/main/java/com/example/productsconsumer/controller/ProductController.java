package com.example.productsconsumer.controller;

import com.example.productsconsumer.model.Product;
import com.example.productsconsumer.model.ProductResponse;
import com.example.productsconsumer.service.ProductService;
import com.example.productsconsumer.swagger.ProductResponseExamples;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(
        name = "Products",
        description = "Endpoints for managing products from dummyjson.com")
public class ProductController {

    private final ProductService productService;

    @Operation(summary = "Get All Products", description = ProductResponseExamples.GET_ALL_PRODUCTS_DESC)
    @ApiResponse(
            responseCode = "200",
            description = "Products retrieved successfully",
            content =
            @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ProductResponse.class),
                    examples =
                    @ExampleObject(
                            name = "Success Response",
                            value = ProductResponseExamples.GET_ALL_PRODUCTS_SUCCESS)))
    @ApiResponse(
            responseCode = "400",
            description = "Bad request",
            content =
            @Content(
                    mediaType = "application/json",
                    examples =
                    @ExampleObject(
                            name = "Bad Request",
                            value = ProductResponseExamples.GET_ALL_PRODUCTS_BAD_REQUEST)))
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content =
            @Content(
                    mediaType = "application/json",
                    examples =
                    @ExampleObject(
                            name = "Internal Server Error",
                            value = ProductResponseExamples.INTERNAL_SERVER_ERROR)))
    @GetMapping
    public ProductResponse getAll(@RequestParam(required = false) Integer limit,
                                  @RequestParam(required = false) Integer skip) {
        return productService.listProducts(limit, skip);
    }

    @Operation(summary = "Get Product By ID", description = ProductResponseExamples.GET_PRODUCT_BY_ID_DESC)
    @ApiResponse(
            responseCode = "200",
            description = "Product retrieved successfully",
            content =
            @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Product.class),
                    examples =
                    @ExampleObject(
                            name = "Success Response",
                            value = ProductResponseExamples.GET_PRODUCT_BY_ID_SUCCESS)))
    @ApiResponse(
            responseCode = "404",
            description = "Product not found",
            content =
            @Content(
                    mediaType = "application/json",
                    examples =
                    @ExampleObject(
                            name = "Not Found",
                            value = ProductResponseExamples.GET_PRODUCT_BY_ID_NOT_FOUND)))
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content =
            @Content(
                    mediaType = "application/json",
                    examples =
                    @ExampleObject(
                            name = "Internal Server Error",
                            value = ProductResponseExamples.INTERNAL_SERVER_ERROR)))
    @GetMapping("/{id}")
    public Product getById(@Parameter(description = "Product ID", required = true) @PathVariable Long id) {
        return productService.getProduct(id);
    }

    @Operation(summary = "Search Products", description = ProductResponseExamples.SEARCH_PRODUCTS_DESC)
    @ApiResponse(
            responseCode = "200",
            description = "Search results retrieved successfully",
            content =
            @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Product.class),
                    examples =
                    @ExampleObject(
                            name = "Success Response",
                            value = ProductResponseExamples.SEARCH_PRODUCTS_SUCCESS)))
    @ApiResponse(
            responseCode = "400",
            description = "Bad request",
            content =
            @Content(
                    mediaType = "application/json",
                    examples =
                    @ExampleObject(
                            name = "Bad Request",
                            value = ProductResponseExamples.BAD_REQUEST)))
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content =
            @Content(
                    mediaType = "application/json",
                    examples =
                    @ExampleObject(
                            name = "Internal Server Error",
                            value = ProductResponseExamples.INTERNAL_SERVER_ERROR)))
    @GetMapping("/search")
    public List<Product> search(@Parameter(description = "Search query", required = true) @RequestParam String q) {
        return productService.search(q);
    }

    @Operation(summary = "Get Products By Category", description = ProductResponseExamples.GET_PRODUCTS_BY_CATEGORY_DESC)
    @ApiResponse(
            responseCode = "200",
            description = "Products retrieved successfully",
            content =
            @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Product.class),
                    examples =
                    @ExampleObject(
                            name = "Success Response",
                            value = ProductResponseExamples.GET_PRODUCTS_BY_CATEGORY_SUCCESS)))
    @ApiResponse(
            responseCode = "404",
            description = "Category not found",
            content =
            @Content(
                    mediaType = "application/json",
                    examples =
                    @ExampleObject(
                            name = "Not Found",
                            value = ProductResponseExamples.GET_PRODUCTS_BY_CATEGORY_NOT_FOUND)))
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content =
            @Content(
                    mediaType = "application/json",
                    examples =
                    @ExampleObject(
                            name = "Internal Server Error",
                            value = ProductResponseExamples.INTERNAL_SERVER_ERROR)))
    @GetMapping("/category/{category}")
    public List<Product> byCategory(@Parameter(description = "Category name", required = true) @PathVariable String category) {
        return productService.getByCategory(category);
    }
}
