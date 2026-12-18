
package com.example.PRODUCT_INVENTORY_MANAGEMENT.repository;

import com.example.PRODUCT_INVENTORY_MANAGEMENT.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

    List<Product> findByCategoryIgnoreCase(String category);

}
