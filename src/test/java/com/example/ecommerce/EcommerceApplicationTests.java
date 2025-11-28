package com.example.ecommerce;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EcommerceApplicationTests {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void contextLoads() {
        assertNotNull(productRepository);
    }

    @Test
    void testProductCreation() {
        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(BigDecimal.valueOf(99.99));
        product.setInventory(50);
        
        Product saved = productRepository.save(product);
        
        assertNotNull(saved.getId());
        assertEquals("Test Product", saved.getName());
        assertEquals(0, saved.getVersion()); // Initial version
    }
}
