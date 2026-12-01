package com.silo.warehouse_management.service;

import com.silo.warehouse_management.entity.Product;
import com.silo.warehouse_management.entity.StockMovement;
import com.silo.warehouse_management.entity.User;
import com.silo.warehouse_management.enums.MovementType;
import com.silo.warehouse_management.repository.ProductRepository;
import com.silo.warehouse_management.repository.StockMovementRepository;
import com.silo.warehouse_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StockMovementService {
    @Autowired
    private StockMovementRepository stockMovementRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;


/// ============  METHOD TO RECORD A STOCK MOVEMENT ============ //
// @Transactional = all-or-nothing. This method does two writes (update the
// product's stock, then insert the movement log). If anything fails in
// between, BOTH are cancelled, so stock and history can never disagree.
@Transactional
public StockMovement createStockMovement(StockMovement movement) {

    // 1. THE MOVEMENT TYPE MUST BE CHOSEN
    //    (the dropdown's "-- choose --" option sends null)
    MovementType type = movement.getMovementType();
    if (type == null) {
        throw new IllegalArgumentException("Movement type must be selected");
    }

    // 2. QUANTITY MUST BE ABOVE ZERO
    //    Moving 0 or a negative number of items makes no sense.
    //    The direction (in or out) comes from the type, not from a minus sign.
    if (movement.getQuantity() <= 0) {
        throw new IllegalArgumentException("Quantity must be greater than zero");
    }

    // 3. ALWAYS INSERT A NEW ROW
    //    null id = "brand new" to Spring Data, so history is never overwritten
    movement.setMovementId(null);

    // 4. THE PRODUCT MUST BE SELECTED AND MUST EXIST
    //    First check the form actually sent an id, because findById(null) crashes.
    if (movement.getProduct() == null || movement.getProduct().getProductId() == null) {
        throw new IllegalArgumentException("Product must be selected");
    }
    //    The form only sends an id, so we load the REAL product from the database.
    //    We never trust the object that came from the form.
    Product realProduct = productRepository.findById(movement.getProduct().getProductId())
            .orElseThrow(() -> new IllegalArgumentException("Product not found"));
    movement.setProduct(realProduct);

    // 5. THE USER MUST BE SELECTED AND MUST EXIST (same idea as the product)
    if (movement.getUser() == null) {
        throw new IllegalArgumentException("User must be selected");
    }
    User realUser = userRepository.findById(movement.getUser().getUserId())
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
    movement.setUser(realUser);

    // 6. WORK OUT THE NEW STOCK LEVEL
    int current = realProduct.getQuantityInStock();
    int qty = movement.getQuantity();

    if (type == MovementType.STOCK_IN) {
        // Goods arriving: add to the stock
        realProduct.setQuantityInStock(current + qty);
    } else if (type == MovementType.STOCK_OUT) {
        // Goods leaving: refuse if we don't have enough, so stock never goes below 0
        if (current < qty) {
            throw new IllegalArgumentException("Insufficient stock. Available: " + current);
        }
        realProduct.setQuantityInStock(current - qty);
    }

    // 7. SAVE BOTH: the updated product and the movement log
    //    If either save fails, @Transactional rolls back both.
    productRepository.save(realProduct);
    return stockMovementRepository.save(movement);
}

    // ============  METHOD TO GET ALL MOVEMENTS (history, newest first) ============ //
    public List<StockMovement> getAllMovements() {
        // Sort.by(...) tells the database how to order the rows.
        // "movementDate" must match the FIELD name in StockMovement, not the column name.
        return stockMovementRepository.findAll(Sort.by(Sort.Direction.DESC, "movementDate"));
    }


}
