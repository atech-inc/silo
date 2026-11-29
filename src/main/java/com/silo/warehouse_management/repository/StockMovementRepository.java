package com.silo.warehouse_management.repository;

import com.silo.warehouse_management.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockMovementRepository extends JpaRepository<StockMovement, Integer> {
}
