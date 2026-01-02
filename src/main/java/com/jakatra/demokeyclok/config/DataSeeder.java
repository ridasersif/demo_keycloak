package com.jakatra.demokeyclok.config;

import com.jakatra.demokeyclok.entity.Product;
import com.jakatra.demokeyclok.entity.User;
import com.jakatra.demokeyclok.repository.ProductRepository;
import com.jakatra.demokeyclok.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.saveAll(Arrays.asList(
                    User.builder().username("admin").email("admin@demo.com").role("ADMIN").build(),
                    User.builder().username("user").email("user@demo.com").role("USER").build()));
        }

        if (productRepository.count() == 0) {
            productRepository.saveAll(Arrays.asList(
                    Product.builder().name("Laptop").price(1200.0).description("High performance laptop").build(),
                    Product.builder().name("Phone").price(800.0).description("Latest smartphone").build(),
                    Product.builder().name("Tablet").price(500.0).description("Portable tablet").build(),
                    Product.builder().name("Monitor").price(300.0).description("4K resolution monitor").build(),
                    Product.builder().name("Keyboard").price(100.0).description("Mechanical keyboard").build(),
                    Product.builder().name("Mouse").price(50.0).description("Wireless optical mouse").build(),
                    Product.builder().name("Headphones").price(150.0).description("Noise cancelling headphones").build(),
                    Product.builder().name("Smartwatch").price(250.0).description("Modern smartwatch").build(),
                    Product.builder().name("Printer").price(200.0).description("Laser color printer").build(),
                    Product.builder().name("Camera").price(600.0).description("Digital DSLR camera").build()
            ));
        }
    }
}
