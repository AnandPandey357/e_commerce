package com.example.ecommerce.config;

import com.example.ecommerce.model.Category;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.CategoryRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ProductRepository productRepo, CategoryRepository categoryRepo, 
                                   UserRepository userRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            // Create categories
            Category electronics = categoryRepo.save(new Category("Electronics"));
            Category clothing = categoryRepo.save(new Category("Clothing"));
            Category books = categoryRepo.save(new Category("Books"));

            // Create sample products
            if (productRepo.count() == 0) {
                createProduct(productRepo, "MacBook Pro M3", "Latest Apple laptop with M3 chip", 
                             BigDecimal.valueOf(2499.99), 15, electronics);
                createProduct(productRepo, "iPhone 15 Pro", "Flagship smartphone with titanium design", 
                             BigDecimal.valueOf(1199.99), 30, electronics);
                createProduct(productRepo, "Sony WH-1000XM5", "Premium noise-cancelling headphones", 
                             BigDecimal.valueOf(399.99), 25, electronics);
                createProduct(productRepo, "Samsung 65\" QLED TV", "4K Smart TV with quantum dot technology", 
                             BigDecimal.valueOf(1499.99), 10, electronics);
                
                createProduct(productRepo, "Nike Air Max", "Comfortable running shoes", 
                             BigDecimal.valueOf(129.99), 50, clothing);
                createProduct(productRepo, "Levi's Denim Jacket", "Classic blue denim jacket", 
                             BigDecimal.valueOf(89.99), 40, clothing);
                createProduct(productRepo, "Adidas Hoodie", "Cotton blend pullover hoodie", 
                             BigDecimal.valueOf(59.99), 60, clothing);
                
                createProduct(productRepo, "Clean Code", "A Handbook of Agile Software Craftsmanship", 
                             BigDecimal.valueOf(44.99), 100, books);
                createProduct(productRepo, "The Pragmatic Programmer", "Your Journey To Mastery", 
                             BigDecimal.valueOf(49.99), 80, books);
                createProduct(productRepo, "Design Patterns", "Elements of Reusable Object-Oriented Software", 
                             BigDecimal.valueOf(54.99), 70, books);
            }

            // Create sample users
            if (userRepo.count() == 0) {
                User admin = new User("admin", passwordEncoder.encode("admin123"), Set.of("ADMIN", "USER"));
                userRepo.save(admin);
                
                User user = new User("user", passwordEncoder.encode("user123"), Set.of("USER"));
                userRepo.save(user);
                
                System.out.println("✅ Sample data initialized!");
                System.out.println("📌 Admin credentials - username: admin, password: admin123");
                System.out.println("📌 User credentials - username: user, password: user123");
            }
        };
    }

    private void createProduct(ProductRepository repo, String name, String desc, 
                              BigDecimal price, int inventory, Category category) {
        Product p = new Product();
        p.setName(name);
        p.setDescription(desc);
        p.setPrice(price);
        p.setInventory(inventory);
        p.setCategory(category);
        repo.save(p);
    }
}
