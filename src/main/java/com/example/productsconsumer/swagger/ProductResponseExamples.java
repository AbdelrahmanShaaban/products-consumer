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
              "success": true,
              "message": "Products retrieved successfully",
              "data": {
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
              },
              "timestamp": "2026-04-23T10:00:00Z"
            }
            """;

    public static final String GET_ALL_PRODUCTS_BAD_REQUEST =
            """
            {
              "success": false,
              "message": "Invalid request parameters",
              "timestamp": "2026-04-23T10:00:00Z"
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
              "success": true,
              "message": "Product retrieved successfully",
              "data": {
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
              },
              "timestamp": "2026-04-23T10:00:00Z"
            }
            """;

    public static final String GET_PRODUCT_BY_ID_NOT_FOUND =
            """
            {
              "success": false,
              "message": "Product not found with id: 999",
              "timestamp": "2026-04-23T10:00:00Z"
            }
            """;

    // -------------------------------------------------------------------------
    // GET /api/products/search - Search Products
    // -------------------------------------------------------------------------

    public static final String SEARCH_PRODUCTS_DESC =
            "Search products by query string";

    public static final String SEARCH_PRODUCTS_SUCCESS =
            """
            {
              "success": true,
              "message": "Products retrieved successfully",
              "data": [
                {
                  "id": 1,
                  "title": "iPhone 9",
                  "description": "An apple mobile which is nothing like apple",
                  "category": "smartphones",
                  "price": 549,
                  "rating": 4.69
                }
              ],
              "timestamp": "2026-04-23T10:00:00Z"
            }
            """;

    // -------------------------------------------------------------------------
    // GET /api/products/category/{category} - Get Products By Category
    // -------------------------------------------------------------------------

    public static final String GET_PRODUCTS_BY_CATEGORY_DESC =
            "Retrieve products by category";

    public static final String GET_PRODUCTS_BY_CATEGORY_SUCCESS =
            """
            {
              "success": true,
              "message": "Products retrieved successfully",
              "data": [
                {
                  "id": 1,
                  "title": "iPhone 9",
                  "description": "An apple mobile which is nothing like apple",
                  "category": "smartphones",
                  "price": 549,
                  "rating": 4.69
                }
              ],
              "timestamp": "2026-04-23T10:00:00Z"
            }
            """;

    public static final String GET_PRODUCTS_BY_CATEGORY_NOT_FOUND =
            """
            {
              "success": true,
              "message": "Products retrieved successfully",
              "data": [],
              "timestamp": "2026-04-23T10:00:00Z"
            }
            """;

    // -------------------------------------------------------------------------
    // Common Error Responses
    // -------------------------------------------------------------------------

    public static final String INTERNAL_SERVER_ERROR =
            """
            {
              "success": false,
              "message": "An unexpected error occurred",
              "timestamp": "2026-04-23T10:00:00Z"
            }
            """;

    public static final String BAD_REQUEST =
            """
            {
              "success": false,
              "message": "Invalid request parameters",
              "timestamp": "2026-04-23T10:00:00Z"
            }
            """;
}