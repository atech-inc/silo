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

//    METHOS TO CREATE A PRODUCT
    public Product createProduct(Product product){
        if(product.getProductName() == null || product.getProductName().trim().isEmpty()){
            throw new IllegalArgumentException("Product Name Required");
        }

       if(product.getSellingPrice() <= 0){
           throw new IllegalArgumentException("Selling price must be greater than zero");
       }

       if(product.getCostPrice() < 0){
           throw new IllegalArgumentException("Cost price cannot be negative");
       }

//       TO CHECK IF CATEGORY EXSIST
       if(product.getCategory() == null){
         throw new IllegalArgumentException("Category must not be emty");
      }

       Category realCategory = categoryRepository.findById(product.getCategory().getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        product.setCategory(realCategory);

//      TO CHECK IF SUPPLIER EXIST
        if(product.getSupplier() == null){
            throw new IllegalArgumentException("Supplier is empty");
        }

        Supplier realSUpplier = supplierRepository.findById(product.getSupplier().getSupplierId())
                        .orElseThrow(() -> new IllegalArgumentException("Supplier not found"));
        product.setSupplier(realSUpplier);


        product.setQuantityInStock(0);


        return productRepository.save(product);
    }


//    METHOD TO GET ALL PRODUCTS
    public List<Product> getAllProduct(){
        return productRepository.findAll();
    }

//    METHOD TO FIND LOW STOCK PRODUCTS
    public List<Product> lowStockProducts(){
        return productRepository.findLowStockProducts();
    }


//    METHOD TO UPDATE A PRODUCT
    public Product updateProduct(Product product){
        Product existing = productRepository.findById(product.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("product not found"));

        if(product.getProductName() == null || product.getProductName().trim().isEmpty()){
            throw new IllegalArgumentException("Product Name required");
        }

        if(product.getCostPrice() < 0 ){
            throw new IllegalArgumentException("Cost Price Cannot Be Negative");
        }

        if(product.getSellingPrice() <= 0){
            throw new IllegalArgumentException("Selling Price Cannot be zero");
        }

  //       TO CHECK IF CATEGORY EXSIST
        if(product.getCategory() == null){
            throw new IllegalArgumentException("Category must not be emty");
        }

        Category realCategory = categoryRepository.findById(product.getCategory().getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));


//      TO CHECK IF SUPPLIER EXIST
        if(product.getSupplier() == null){
            throw new IllegalArgumentException("Supplier is empty");
        }

        Supplier realSupplier = supplierRepository.findById(product.getSupplier().getSupplierId())
                .orElseThrow(() -> new IllegalArgumentException("Supplier not found"));



        existing.setProductName(product.getProductName());
        existing.setDescription(product.getDescription());
        existing.setCostPrice(product.getCostPrice());
        existing.setSellingPrice(product.getSellingPrice());
        existing.setMinimumStockLevel(product.getMinimumStockLevel());
        existing.setCategory(realCategory);
        existing.setSupplier(realSupplier);
        existing.setSku(product.getSku());

        return productRepository.save(existing);
    }


}
