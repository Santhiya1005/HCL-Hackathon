package com.inventory.catalog.controller;

import com.inventory.catalog.entity.Supplier;
import com.inventory.catalog.repository.SupplierRepository;
import com.inventory.catalog.service.SupplierService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/supplier")
public class SupplierController {
    private final SupplierService supplierService;
    public SupplierController(SupplierService supplierService){
        this.supplierService=supplierService;
    }
    @PostMapping
    public Supplier addSupplier(@Valid @RequestBody Supplier supplier){
        return supplierService.addSupplier(supplier);
    }
    @GetMapping
    public List<Supplier> getAllSupplier(){
        return supplierService.getAllSupplier();
    }
    @GetMapping("{supplierId}")
    public Supplier getSupplierById(@PathVariable Long supplierId){
        return supplierService.getSupplierById(supplierId);
    }
    @PutMapping("{supplierId}")
    public Supplier updateSupplier(@PathVariable Long supplierId, @Valid @RequestBody Supplier updatedSupplier){
        return supplierService.updateSupplier(supplierId,updatedSupplier);
    }
    @GetMapping("/deleted")
    public List<Supplier> recentlyDeletedSupplier(){
        return supplierService.recentlyDeletedSupplier();
    }
    @PutMapping("/restore/{supplierId}")
    public Supplier restoreSupplier(@PathVariable Long supplierId){
        return supplierService.restoreSupplier(supplierId);
    }

    @DeleteMapping("{supplierId}")
    public Supplier deleteSupplier(@PathVariable Long supplierId){
        return supplierService.deleteSupplier(supplierId);
    }

    @DeleteMapping("force/{supplierId}")
    public String forceDeleteSupplier(@PathVariable Long supplierId){
        supplierService.forceDeleteSupplier(supplierId);
        return "This supplier can't be restored";
    }
}
