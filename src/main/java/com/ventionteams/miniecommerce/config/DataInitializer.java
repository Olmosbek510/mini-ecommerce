package com.ventionteams.miniecommerce.config;

import com.ventionteams.miniecommerce.entity.Product;
import com.ventionteams.miniecommerce.entity.User;
import com.ventionteams.miniecommerce.repository.ProductRepository;
import com.ventionteams.miniecommerce.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedDatabase(ProductRepository productRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (productRepository.count() == 0) {
                productRepository.saveAll(List.of(
                        Product.builder().name("Wireless Headphones").description("Noise cancelling over-ear headphones")
                                .price(BigDecimal.valueOf(149.99)).imageUrl("https://picsum.photos/seed/headphones/400/300").build(),
                        Product.builder().name("Smart Watch").description("Waterproof watch with health tracking")
                                .price(BigDecimal.valueOf(199.00)).imageUrl("https://picsum.photos/seed/watch/400/300").build(),
                        Product.builder().name("Gaming Keyboard").description("Mechanical keyboard with RGB lighting")
                                .price(BigDecimal.valueOf(89.50)).imageUrl("https://picsum.photos/seed/keyboard/400/300").build()
                ));
            }

            if (!userRepository.existsByEmail("admin@shop.test")) {
                User admin = User.builder()
                        .email("admin@shop.test")
                        .password(passwordEncoder.encode("admin123"))
                        .roles(Set.of("ROLE_ADMIN", "ROLE_USER"))
                        .build();
                userRepository.save(admin);
            }
        };
    }
}