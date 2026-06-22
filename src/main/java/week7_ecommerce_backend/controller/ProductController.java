package week7_ecommerce_backend.controller;

import org.springframework.web.bind.annotation.*;
import week7_ecommerce_backend.entity.Product;
import week7_ecommerce_backend.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET All Products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // GET Product By Id
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.getProduct(id);
    }

    // POST Product
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }

    // PUT Product
    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {

        return productService.updateProduct(id, product);
    }

    // DELETE Product
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    // Reduce Stock
    @PutMapping("/{id}/reduce-stock/{quantity}")
    public Product reduceStock(
            @PathVariable Long id,
            @PathVariable Integer quantity) {

        productService.reduceStock(id, quantity);
        return productService.getProduct(id);
    }
}