package repairsiteproject.rahul.repairsite.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import repairsiteproject.rahul.repairsite.model.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Search
    List<Product> findByTitleContainingIgnoreCase(String keyword);

    // Category filter
    List<Product> findByCategoryIgnoreCase(String category);
}