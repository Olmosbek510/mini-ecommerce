package com.ventionteams.miniecommerce.contoller;

import com.ventionteams.miniecommerce.dto.CartItemRequest;
import com.ventionteams.miniecommerce.dto.CartResponse;
import com.ventionteams.miniecommerce.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public ResponseEntity<CartResponse> getCart() {
        return ResponseEntity.ok(cartService.getCurrentCart());
    }

    @PostMapping("/items")
    public ResponseEntity<CartResponse> addToCart(@Valid @RequestBody CartItemRequest request) {
        return ResponseEntity.ok(cartService.addOrUpdate(request));
    }

    @PutMapping("/items")
    public ResponseEntity<CartResponse> updateItem(@Valid @RequestBody CartItemRequest request) {
        return ResponseEntity.ok(cartService.updateQuantity(request));
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<CartResponse> deleteItem(@PathVariable Long productId) {
        return ResponseEntity.ok(cartService.removeItem(productId));
    }
}