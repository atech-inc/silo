package com.silo.warehouse_management.service;

import com.silo.warehouse_management.entity.Product;
import com.silo.warehouse_management.entity.StockMovement;
import com.silo.warehouse_management.entity.User;
import com.silo.warehouse_management.enums.MovementType;
import com.silo.warehouse_management.repository.ProductRepository;
import com.silo.warehouse_management.repository.StockMovementRepository;
import com.silo.warehouse_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockMovementService {
    @Autowired
    private StockMovementRepository stockMovementRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;


// ============  METHOD TO CREATE A STOCKMOVEMENT =========== //
    @Transactional
    public StockMovement createStockMovement(StockMovement stockMovement){

        if(stockMovement.getQuantity() <= 0){
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        if(stockMovement.getMovementType() == null){
            throw new IllegalArgumentException("Movement type must not be null");
        }


            stockMovement.setMovementId(0); // always insert a new row, never overwrite history

            MovementType type = stockMovement.getMovementType();
            if(type == null){
                throw new IllegalArgumentException("Movement type must not be null");
            }

            // ADJUSTMENT may be 0 (empty shelf); the others must be above 0
            if(type == MovementType.ADJUSTMENT){
                if(stockMovement.getQuantity() < 0){
                    throw new IllegalArgumentException("Quantity cannot be negative");
                }
            } else if(stockMovement.getQuantity() <= 0){
                throw new IllegalArgumentException("Quantity must be greater than zero");
            }

            if(stockMovement.getProduct() == null){
                throw new IllegalArgumentException("Product is required");
            }
            Product realProduct = productRepository.findById(stockMovement.getProduct().getProductId())
                    .orElseThrow(() -> new IllegalArgumentException("Product not found"));
            stockMovement.setProduct(realProduct);

            if(stockMovement.getUser() == null){
                throw new IllegalArgumentException("User is required");
            }
            User realUser = userRepository.findById(stockMovement.getUser().getUserId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));
            stockMovement.setUser(realUser);

            int current = realProduct.getQuantityInStock();
            int qty = stockMovement.getQuantity();

            if(type == MovementType.STOCK_IN){
                realProduct.setQuantityInStock(current + qty);
            } else if(type == MovementType.STOCK_OUT){
                if(current < qty){
                    throw new IllegalArgumentException("Insufficient stock. Available: " + current);
                }
                realProduct.setQuantityInStock(current - qty);
            } else if(type == MovementType.ADJUSTMENT){
                realProduct.setQuantityInStock(qty); // quantity = the new correct stock level
            }

            productRepository.save(realProduct);
            return stockMovementRepository.save(stockMovement);

    }


}
