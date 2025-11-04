package com.clickandcart.ecommercebackend.config;

import com.clickandcart.ecommercebackend.entity.Product;
import com.clickandcart.ecommercebackend.entity.User;
import com.clickandcart.ecommercebackend.repository.ProductRepository;
import com.clickandcart.ecommercebackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create default admin user if not exists
        if (userRepository.findByEmail("admin@example.com").isEmpty()) {
            User admin = User.builder()
                    .username("admin")
                    .email("admin@example.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role("ADMIN")
                    .build();
            userRepository.save(admin);
        }

        // Create default user if not exists
        if (userRepository.findByEmail("user@example.com").isEmpty()) {
            User user = User.builder()
                    .username("user")
                    .email("user@example.com")
                    .password(passwordEncoder.encode("user123"))
                    .role("USER")
                    .build();
            userRepository.save(user);
        }

        // Create sample products if none exist
        if (productRepository.count() == 0) {
            Product product1 = new Product();
            product1.setName("Wireless Headphones");
            product1.setDescription("High-quality wireless headphones with noise cancellation");
            product1.setPrice(199.99);
            product1.setImageUrl("headphone.jpg");
            product1.setCategory("Electronics");
            productRepository.save(product1);

            Product product2 = new Product();
            product2.setName("Smart Watch");
            product2.setDescription("Fitness tracking smart watch with heart rate monitor");
            product2.setPrice(299.99);
            product2.setImageUrl("smartwatch.jpg");
            product2.setCategory("Electronics");
            productRepository.save(product2);

            Product product3 = new Product();
            product3.setName("Laptop");
            product3.setDescription("Powerful laptop for work and gaming");
            product3.setPrice(999.99);
            product3.setImageUrl("Laptop.jpg");
            product3.setCategory("Electronics");
            productRepository.save(product3);

            Product product4 = new Product();
            product4.setName("Smartphone");
            product4.setDescription("Latest smartphone with advanced camera");
            product4.setPrice(699.99);
            product4.setImageUrl("Phone.png");
            product4.setCategory("Electronics");
            productRepository.save(product4);

            Product product5 = new Product();
            product5.setName("T-Shirt");
            product5.setDescription("Comfortable cotton t-shirt");
            product5.setPrice(29.99);
            product5.setImageUrl("tshirt.jpg");
            product5.setCategory("Fashion");
            productRepository.save(product5);

            Product product6 = new Product();
            product6.setName("Running Shoes");
            product6.setDescription("Lightweight running shoes for athletes");
            product6.setPrice(89.99);
            product6.setImageUrl("shoes.jpg");
            product6.setCategory("Fashion");
            productRepository.save(product6);
        }
    }
}
