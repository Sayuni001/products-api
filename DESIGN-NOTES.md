The repository pattern improves modularity by separating product storage from business logic, with ProductService depending on the ProductRepository interface implemented by InMemoryProductRepository.

Constructor injection improves testability because ProductService can receive a mock ProductRepository in a unit test without requiring the actual storage implementation.

If the application changes from in-memory storage to database storage, a new repository implementation can be introduced without changing ProductService because it depends on the ProductRepository interface.