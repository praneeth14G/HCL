package com.praneeth.fakestore.repository;

import com.praneeth.fakestore.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    Optional<Product> findByTitleIgnoreCase(String title);
}
