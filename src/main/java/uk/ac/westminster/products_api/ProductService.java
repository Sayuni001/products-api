package uk.ac.westminster.products_api;

import uk.ac.westminster.products_api.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    // The interface, never the implementation.
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        findById(id);            // throws 404 if it is not there
        repository.delete(id);
    }


    public List<String> getAllSummaries() {

        List<String> summaries = new ArrayList<>();

        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }

        return summaries;
    }


    public List<Product> findByName(String name) {

        List<Product> results = new ArrayList<>();

        for (Product p : repository.findAll()) {

            if (p.getName().toLowerCase()
                    .contains(name.toLowerCase())) {

                results.add(p);
            }
        }

        return results;
    }
}