package com.example.ecommerce.repository;

import com.example.ecommerce.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByCategory_Name(String categoryName, Pageable pageable);

    @Query("SELECT p FROM Product p WHERE lower(p.name) LIKE lower(concat('%', :q, '%')) OR lower(p.description) LIKE lower(concat('%', :q, '%'))")
    Page<Product> search(@Param("q") String q, Pageable pageable);
}
