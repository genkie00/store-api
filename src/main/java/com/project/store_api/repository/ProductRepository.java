package com.project.store_api.repository;

import com.project.store_api.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findById(Long id);

    @Modifying
    @Query("UPDATE Product p SET p.stock = p.stock - ?1 WHERE p.id = ?2")
    void decrementProduct(Integer quantity, Long productId);
}
