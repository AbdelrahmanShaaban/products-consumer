package com.example.productsconsumer.swagger;

public final class ProductResponseExamples {

    private ProductResponseExamples() {
        throw new UnsupportedOperationException("Utility class - cannot be instantiated");
    }

    // -------------------------------------------------------------------------
    // GET /api/products - Get All Products
    // -------------------------------------------------------------------------

    public static final String GET_ALL_PRODUCTS_DESC =
            "Retrieve all products with optional pagination";

    public static final String GET_ALL_PRODUCTS_SUCCESS =
            """
            {
              "products": [
                {
                  "id": 1,
                  "title": "iPhone 9",
                  "description": "An apple mobile which is nothing like apple",
                  "category": "smartphones",
                  "price": 549,
                  "discountPercentage": 12.96,
                  "rating": 4.69,
                  "stock": 94,
                  "tags": ["smartphones", "apple"],
                  "brand": "Apple",
                  "sku": "IPHONE9",
                  "weight": 0.3,
                  "availabilityStatus": "In Stock",
                  "returnPolicy": "30 days",
                  "minimumOrderQuantity": 1,
                  "images": ["https://i.dummyjson.com/data/products/1/1.jpg"],
                  "thumbnail": "https://i.dummyjson.com/data/products/1/thumbnail.jpg"
                }
              ],
              "total": 100,
              "skip": 0,
              "limit": 10
            }
            """;

    public static final String GET_ALL_PRODUCTS_BAD_REQUEST =
            """
            {
              "products": [],
              "total": 0,
              "skip": 0,
              "limit": 0
            }
            """;

    // -------------------------------------------------------------------------
    // GET /api/products/{id} - Get Product By ID
    // -------------------------------------------------------------------------

    public static final String GET_PRODUCT_BY_ID_DESC =
            "Retrieve a specific product by its ID";

    public static final String GET_PRODUCT_BY_ID_SUCCESS =
            """
            {
              "id": 1,
              "title": "iPhone 9",
              "description": "An apple mobile which is nothing like apple",
              "category": "smartphones",
              "price": 549,
              "discountPercentage": 12.96,
              "rating": 4.69,
              "stock": 94,
              "tags": ["smartphones", "apple"],
              "brand": "Apple",
              "sku": "IPHONE9",
              "weight": 0.3,
              "availabilityStatus": "In Stock",
              "returnPolicy": "30 days",
              "minimumOrderQuantity": 1,
              "images": ["https://i.dummyjson.com/data/products/1/1.jpg"],
              "thumbnail": "https://i.dummyjson.com/data/products/1/thumbnail.jpg"
            }
            """;

    public static final String GET_PRODUCT_BY_ID_NOT_FOUND =
            """
            {
              "timestamp": "2026-04-23T10:00:00Z",
              "status": 404,
              "error": "Not Found",
              "message": "Product not found with id: 999"
            }
            """;

    // -------------------------------------------------------------------------
    // GET /api/products/search - Search Products
    // -------------------------------------------------------------------------

    public static final String SEARCH_PRODUCTS_DESC =
            "Search products by query string";

    public static final String SEARCH_PRODUCTS_SUCCESS =
            """
            [
              {
                "id": 1,
                "title": "iPhone 9",
                "description": "An apple mobile which is nothing like apple",
                "category": "smartphones",
                "price": 549,
                "rating": 4.69
              }
            ]
            """;

    // -------------------------------------------------------------------------
    // GET /api/products/category/{category} - Get Products By Category
    // -------------------------------------------------------------------------

    public static final String GET_PRODUCTS_BY_CATEGORY_DESC =
            "Retrieve products by category";

    public static final String GET_PRODUCTS_BY_CATEGORY_SUCCESS =
            """
            [
              {
                "id": 1,
                "title": "iPhone 9",
                "description": "An apple mobile which is nothing like apple",
                "category": "smartphones",
                "price": 549,
                "rating": 4.69
              }
            ]
            """;

    public static final String GET_PRODUCTS_BY_CATEGORY_NOT_FOUND =
            """
            [
            ]
            """;

    // -------------------------------------------------------------------------
    // Common Error Responses
    // -------------------------------------------------------------------------

    public static final String INTERNAL_SERVER_ERROR =
            """
            {
              "timestamp": "2026-04-23T10:00:00Z",
              "status": 500,
              "error": "Internal Server Error",
              "message": "An unexpected error occurred"
            }
            """;

    public static final String BAD_REQUEST =
            """
            {
              "timestamp": "2026-04-23T10:00:00Z",
              "status": 400,
              "error": "Bad Request",
              "message": "Invalid request parameters"
            }
            """;
}