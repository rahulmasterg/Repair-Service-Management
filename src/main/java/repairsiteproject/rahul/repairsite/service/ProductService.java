package repairsiteproject.rahul.repairsite.service;

import repairsiteproject.rahul.repairsite.model.Product;
import repairsiteproject.rahul.repairsite.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // ADD PRODUCT
    public Product addProduct(Product product) {

        // Auto set created time if not present
        if (product.getCreatedAt() == null) {
            product.setCreatedAt(LocalDateTime.now());
        }

        return repository.save(product);
    }

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // GET PRODUCT BY ID
    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    // UPDATE PRODUCT
    public Product updateProduct(Long id, Product updated) {

        Product existing = getProductById(id);

        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setMrp(updated.getMrp());
        existing.setActualPrice(updated.getActualPrice());
        existing.setCouponCode(updated.getCouponCode());
        existing.setImageUrl(updated.getImageUrl());
        existing.setCategory(updated.getCategory());

        return repository.save(existing);
    }

    // DELETE PRODUCT
    public void deleteProduct(Long id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException("Cannot delete. Product not found with id: " + id);
        }

        repository.deleteById(id);
    }

    // SEARCH PRODUCTS (for future use)
    public List<Product> searchProducts(String keyword) {
        return repository.findByTitleContainingIgnoreCase(keyword);
    }

    // FILTER BY CATEGORY (for future upgrade)
    public List<Product> getByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }
}