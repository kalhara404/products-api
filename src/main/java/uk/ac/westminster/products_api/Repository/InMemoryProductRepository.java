package uk.ac.westminster.products_api.Repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.product.DigitalProduct;
import uk.ac.westminster.products_api.product.Product;
import uk.ac.westminster.products_api.product.PhysicalProduct;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        save(new DigitalProduct(null, "app0", 200, "sdjhfbs", 200));

        PhysicalProduct physicalProduct = new PhysicalProduct(null, "app", 200, 500, "200*10*100");
        physicalProduct.setName("app");
        physicalProduct.setPrice(200);
        save(physicalProduct);
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}
