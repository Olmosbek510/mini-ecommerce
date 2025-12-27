package com.ventionteams.miniecommerce.repository;

import com.ventionteams.miniecommerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}