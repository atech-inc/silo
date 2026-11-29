package com.silo.warehouse_management.repository;

import com.silo.warehouse_management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {


    @Query("SELECT p FROM Product p WHERE p.quantityInStock <= p.minimumStockLevel")
    List<Product> findLowStockProducts();
}
