package com.silo.warehouse_management.service;

import com.silo.warehouse_management.entity.Category;
import com.silo.warehouse_management.entity.Product;
import com.silo.warehouse_management.entity.Supplier;
import com.silo.warehouse_management.repository.CategoryRepository;
import com.silo.warehouse_management.repository.ProductRepository;
import com.silo.warehouse_management.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private SupplierRepository supplierRepository;

// ============   METHOD TO CREATE A PRODUCT ============ //
    public Product createProduct(Product product){
//        CHECK IF THE NAME GIVEN IS EMPTY
        if(product.getProductName() == null || product.getProductName().trim().isEmpty()){
            throw new IllegalArgumentException("Product Name Required");
        }

//        CHECK IF THE SELLING PRICE GIVEN IS GREATER THEN ZERO
       if(product.getSellingPrice() <= 0){
           throw new IllegalArgumentException("Selling price must be greater than zero");
       }

//       CHECK IF THE COST PRICE GIVEN IS NEGATIVE
       if(product.getCostPrice() < 0){
           throw new IllegalArgumentException("Cost price cannot be negative");
       }
//       TO CHECK IF CATEGORY EXSIST
       if(product.getCategory() == null){
         throw new IllegalArgumentException("Category must not be emty");
      }

//       TO FIND A CATEGORY(BY ITS ID)
       Category realCategory = categoryRepository.findById(product.getCategory().getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        product.setCategory(realCategory);

//      TO CHECK IF SUPPLIER EXIST
        if(product.getSupplier() == null){
            throw new IllegalArgumentException("Supplier is empty");
        }
//TO FIND A SUPPLIER(BY ITS ID)
        Supplier realSUpplier = supplierRepository.findById(product.getSupplier().getSupplierId())
                        .orElseThrow(() -> new IllegalArgumentException("Supplier not found"));
        product.setSupplier(realSUpplier);


//        TO MAKE SURE QUANTITY IS ALWAYS ZERO
        product.setQuantityInStock(0);


//        TO SAVE AND RETURN THE PRODUCT
        return productRepository.save(product);
    }


// ============   METHOD TO GET ALL PRODUCTS =========== //
    public List<Product> getAllProduct(){
        return productRepository.findAll();
    }

// ============   METHOD TO FIND LOW STOCK PRODUCTS ========== //
    public List<Product> lowStockProducts(){
        return productRepository.findLowStockProducts();
    }


// ==============   METHOD TO UPDATE A PRODUCT ========== //
    public Product updateProduct(Product product){
//        TO FIND THE EXISTING PRODUCT
        Product existing = productRepository.findById(product.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("product not found"));

//        TO CHECK IF THE UPDATED PRODUCT NAME IS EMPTY
        if(product.getProductName() == null || product.getProductName().trim().isEmpty()){
            throw new IllegalArgumentException("Product Name required");
        }

//        TO CHECK IF THE UPDATED COST PRICE GIVEN IS NEGATIVE
        if(product.getCostPrice() < 0 ){
            throw new IllegalArgumentException("Cost Price Cannot Be Negative");
        }

//        TO CHECK IF THE UPDATED SELLINGN PRICE GIVEN IS ZERO
        if(product.getSellingPrice() <= 0){
            throw new IllegalArgumentException("Selling Price Cannot be zero");
        }

  //       TO CHECK IF CATEGORY EXSIST
        if(product.getCategory() == null || product.getCategory().getCategoryId() == null){
            throw new IllegalArgumentException("Category must not be empty");
        }
//            TO FIND A CATEGORY(BY ITS ID)
        Category realCategory = categoryRepository.findById(product.getCategory().getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));


//      TO CHECK IF SUPPLIER EXIST
        if (product.getSupplier() == null || product.getSupplier().getSupplierId() <= 0) {
            throw new IllegalArgumentException("Supplier must be selected");
        }
//        TO FIND THE SUPPLIER(BY ITS ID)
        Supplier realSupplier = supplierRepository.findById(product.getSupplier().getSupplierId())
                .orElseThrow(() -> new IllegalArgumentException("Supplier not found"));


//        TO COPY THE UPDATED PRPODUCT DETAILS INTO THE EXISITNG PRODUCT
        existing.setProductName(product.getProductName());
        existing.setDescription(product.getDescription());
        existing.setCostPrice(product.getCostPrice());
        existing.setSellingPrice(product.getSellingPrice());
        existing.setMinimumStockLevel(product.getMinimumStockLevel());
        existing.setCategory(realCategory);
        existing.setSupplier(realSupplier);
        existing.setSku(product.getSku());

//        TO SAVE AND RETURN THE PRODUCT
        return productRepository.save(existing);
    }

    public Product getProductById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }
}
