package uk.ac.westminster.products_api.service;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.Repository.InMemoryProductRepository;
import uk.ac.westminster.products_api.product.Product;

import java.util.List;

@Service
public class ProductService {
    private final InMemoryProductRepository repository;

    public ProductService(InMemoryProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct(Long id) {
        repository.delete(id);
    }

    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(product -> product.getName().contains(name))
                .toList();
    }

    public List<String> getAllSummaries() {
        return repository.findAll().stream()
                .map(Product::getsummary)
                .toList();
    }
}
