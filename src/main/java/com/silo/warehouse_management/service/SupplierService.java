package com.silo.warehouse_management.service;

import com.silo.warehouse_management.entity.Supplier;
import com.silo.warehouse_management.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {
    @Autowired
    private SupplierRepository supplierRepository;


// ============   METHOD TO CREATE A SUPPLIER ========== //
    public Supplier createSupplier(Supplier supplier){
//        TO CHECK IF THE SUPPLIER NAME GIVEN IS EMPTY
        if(supplier.getSupplierName() == null || supplier.getSupplierName().trim().isEmpty()){
            throw new IllegalArgumentException("Supplier name is required");
        }

//        RETURN AND SAVE
        return supplierRepository.save(supplier);
    }


// ============  METHOD TO GET ALL SUPPLIERS ========== //
    public List<Supplier> getAllSuppliers(){
        return supplierRepository.findAll();
    }
}
