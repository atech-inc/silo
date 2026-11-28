package com.silo.warehouse_management.repository;

import com.silo.warehouse_management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
