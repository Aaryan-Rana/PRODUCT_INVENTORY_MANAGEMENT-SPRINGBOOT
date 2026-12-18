package com.example.PRODUCT_INVENTORY_MANAGEMENT.service;
import com.example.PRODUCT_INVENTORY_MANAGEMENT.entity.Product;
import com.example.PRODUCT_INVENTORY_MANAGEMENT.repository.ProductRepository;
import com.example.PRODUCT_INVENTORY_MANAGEMENT.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository=repository;
    }

    public Product createProduct(Product product){
        return repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Product not found with ID: " + id));
    }

    public Product updateProduct(Long id, Product updatedProduct) {

        Product product = getProductById(id);

        product.setName(updatedProduct.getName());
        product.setDescription(updatedProduct.getDescription());
        product.setPrice(updatedProduct.getPrice());
        product.setQuantity(updatedProduct.getQuantity());
        product.setCategory(updatedProduct.getCategory());
        product.setActive(updatedProduct.getActive());

        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        repository.delete(product);
    }

    public List<Product> getProductsByCategory(String category) {
        return repository.findAll().stream()
            .filter(product -> product.getCategory() != null
                && product.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }
}

