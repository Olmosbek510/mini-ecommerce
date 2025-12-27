package com.ventionteams.miniecommerce.service;

import com.ventionteams.miniecommerce.dto.CartItemRequest;
import com.ventionteams.miniecommerce.dto.CartItemResponse;
import com.ventionteams.miniecommerce.dto.CartResponse;
import com.ventionteams.miniecommerce.entity.CartItem;
import com.ventionteams.miniecommerce.entity.Product;
import com.ventionteams.miniecommerce.entity.User;
import com.ventionteams.miniecommerce.repository.CartItemRepository;
import com.ventionteams.miniecommerce.repository.ProductRepository;
import com.ventionteams.miniecommerce.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartService(CartItemRepository cartItemRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public CartResponse getCurrentCart() {
        User user = currentUser();
        List<CartItemResponse> responses = cartItemRepository.findByUser(user).stream()
                .map(this::toResponse)
                .toList();
        BigDecimal total = responses.stream()
                .map(CartItemResponse::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new CartResponse(responses, total);
    }

    @Transactional
    public CartResponse addOrUpdate(CartItemRequest request) {
        User user = currentUser();
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        CartItem cartItem = cartItemRepository.findByUserAndProduct(user, product)
                .map(existing -> {
                    existing.setQuantity(existing.getQuantity() + request.quantity());
                    return existing;
                })
                .orElse(CartItem.builder().user(user).product(product).quantity(request.quantity()).build());

        cartItemRepository.save(cartItem);
        return getCurrentCart();
    }

    @Transactional
    public CartResponse updateQuantity(CartItemRequest request) {
        User user = currentUser();
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        CartItem cartItem = cartItemRepository.findByUserAndProduct(user, product)
                .orElseThrow(() -> new IllegalArgumentException("Item not found in cart"));

        cartItem.setQuantity(request.quantity());
        cartItemRepository.save(cartItem);
        return getCurrentCart();
    }

    @Transactional
    public CartResponse removeItem(Long productId) {
        User user = currentUser();
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        cartItemRepository.deleteByUserAndProduct(user, product);
        return getCurrentCart();
    }

    private CartItemResponse toResponse(CartItem item) {
        BigDecimal lineTotal = item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
        return new CartItemResponse(
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getQuantity(),
                item.getProduct().getPrice(),
                lineTotal
        );
    }

    private User currentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("Authenticated user not found"));
    }
}