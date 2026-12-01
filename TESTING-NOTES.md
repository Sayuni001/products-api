DigitalProductTest checks product price validation and discount boundaries, ProductServiceTest checks product retrieval, saving and deletion, and InMemoryProductRepositoryTest checks product storage, ID assignment and deletion.

ProductServiceTest uses a mocked ProductRepository to test the service independently, so a failing test points to service behaviour rather than problems in the actual storage implementation.

The coverage report showed 100% line coverage for ProductService, with no executable lines left uncovered, although this does not prove that every possible input or behaviour has been tested.