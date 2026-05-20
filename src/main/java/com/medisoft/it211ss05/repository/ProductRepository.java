package com.medisoft.it211ss05.repository;

import com.medisoft.it211ss05.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
