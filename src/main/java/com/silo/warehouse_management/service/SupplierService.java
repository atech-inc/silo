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

    public Supplier createSupplier(Supplier supplier){
//        IS THE NAME MISSSING OR BLANK
        if(supplier.getSupplierName() == null || supplier.getSupplierName().trim().isEmpty()){
            throw new IllegalArgumentException("Supplier name is required");
        }


//        RETURN AND SAVE
        return supplierRepository.save(supplier);
    }


    public List<Supplier> getAllSupplier(){
        return supplierRepository.findAll();
    }
}
