package com.ironhack.restapi.service;

import com.ironhack.restapi.exception.InvalidPriceRangeException;
import com.ironhack.restapi.exception.ProductAlreadyExistsException;
import com.ironhack.restapi.exception.ProductNotFoundException;
import com.ironhack.restapi.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class ProductService {

    private final List<Product> products = new CopyOnWriteArrayList<>();

    public synchronized Product addProduct(Product product) {
        if (findByName(product.getName()).isPresent()) {
            throw new ProductAlreadyExistsException(product.getName());
        }
        products.add(product);
        return product;
    }

    public List<Product> getAllProducts() {
        return List.copyOf(products);
    }

    public Product getProductByName(String name) {
        return findByName(name).orElseThrow(() -> new ProductNotFoundException(name));
    }

    public synchronized Product updateProduct(String name, Product updated) {
        Product existing = getProductByName(name);

        boolean renamed = !existing.getName().equalsIgnoreCase(updated.getName());
        if (renamed && findByName(updated.getName()).isPresent()) {
            throw new ProductAlreadyExistsException(updated.getName());
        }

        existing.setName(updated.getName());
        existing.setPrice(updated.getPrice());
        existing.setCategory(updated.getCategory());
        existing.setQuantity(updated.getQuantity());
        return existing;
    }

    public synchronized void deleteProduct(String name) {
        products.remove(getProductByName(name));
    }

    public List<Product> getProductsByCategory(String category) {
        return products.stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    public List<Product> getProductsByPriceRange(BigDecimal min, BigDecimal max) {
        if (min.signum() < 0 || max.signum() < 0 || min.compareTo(max) > 0) {
            throw new InvalidPriceRangeException(min, max);
        }
        return products.stream()
                .filter(product -> product.getPrice().compareTo(min) >= 0
                        && product.getPrice().compareTo(max) <= 0)
                .toList();
    }

    private Optional<Product> findByName(String name) {
        return products.stream()
                .filter(product -> product.getName().equalsIgnoreCase(name))
                .findFirst();
    }
}
