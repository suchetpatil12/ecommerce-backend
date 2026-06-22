package week7_ecommerce_backend.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import week7_ecommerce_backend.entity.Product;
import week7_ecommerce_backend.repository.ProductRepository;

import java.util.List;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get Product By Id
    public Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product Not Found with ID : " + id));
    }

    // Save Product
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Update Product
    public Product updateProduct(Long id, Product product) {

        Product existing = getProduct(id);

        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());
        existing.setCategory(product.getCategory());
        existing.setImageUrl(product.getImageUrl());
        existing.setIsActive(product.getIsActive());

        return productRepository.save(existing);
    }

    // Delete Product
    public void deleteProduct(Long id) {
        getProduct(id);
        productRepository.deleteById(id);
    }

    // Reduce Stock
    public void reduceStock(Long productId, Integer quantity) {

        Product product = getProduct(productId);

        product.decreaseStock(quantity);

        productRepository.save(product);
    }
}