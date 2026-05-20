package com.medisoft.it211ss05.controller;

import com.medisoft.it211ss05.model.entity.Product;
import com.medisoft.it211ss05.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductRepository productRepo;

    public ProductController(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    // GET
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    // GET
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST
    @PostMapping
    public ResponseEntity<?> createProduct(@Valid @RequestBody Product product) {
        Product saved = productRepo.save(product);
        return ResponseEntity.status(201).body(saved);
    }
}
