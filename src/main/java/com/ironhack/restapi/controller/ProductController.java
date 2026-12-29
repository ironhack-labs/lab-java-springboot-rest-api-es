package com.ironhack.restapi.controller;

import com.ironhack.restapi.exception.InvalidApiKeyException;
import com.ironhack.restapi.model.Product;
import com.ironhack.restapi.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private static final String API_KEY = "123456";

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Runs before every endpoint in this controller, and before the request body is read
     * and validated. A missing header raises MissingRequestHeaderException (401), and a wrong
     * value raises InvalidApiKeyException (401). Both are handled by GlobalExceptionHandler.
     */
    @ModelAttribute
    public void requireApiKey(@RequestHeader("API-Key") String apiKey) {
        if (!API_KEY.equals(apiKey)) {
            throw new InvalidApiKeyException();
        }
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        Product created = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{name}")
    public Product getProductByName(@PathVariable String name) {
        return productService.getProductByName(name);
    }

    @PutMapping("/{name}")
    public Product updateProduct(@PathVariable String name, @Valid @RequestBody Product product) {
        return productService.updateProduct(name, product);
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String name) {
        productService.deleteProduct(name);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productService.getProductsByCategory(category);
    }

    @GetMapping("/price")
    public List<Product> getProductsByPriceRange(@RequestParam("min") BigDecimal min,
                                                 @RequestParam("max") BigDecimal max) {
        return productService.getProductsByPriceRange(min, max);
    }
}
