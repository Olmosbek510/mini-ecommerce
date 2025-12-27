package com.ventionteams.miniecommerce.repository;

import com.ventionteams.miniecommerce.entity.CartItem;
import com.ventionteams.miniecommerce.entity.Product;
import com.ventionteams.miniecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUser(User user);
    Optional<CartItem> findByUserAndProduct(User user, Product product);
    void deleteByUserAndProduct(User user, Product product);
}