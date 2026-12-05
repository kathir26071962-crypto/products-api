Modularity is demonstrated in `src/main/java/uk/ac/westminster/products_api/repository/ProductRepository.java`, where the storage contract separates repository storage operations from `ProductService`.

Testability is improved because a test can construct `ProductService` directly with a fake or in-memory `ProductRepository` instead of relying on field injection or creating the Spring application context.

The swap test would require adding a database implementation of `ProductRepository`, while `ProductService` and `ProductController` would remain unchanged because they depend on the interface rather than `InMemoryProductRepository`.
