package com.inventory.catalog.service;
import com.inventory.catalog.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import com.inventory.catalog.entity.Supplier;
import com.inventory.catalog.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;
    public SupplierService(SupplierRepository supplierRepository){
        this.supplierRepository=supplierRepository;
    }

    public Supplier addSupplier(Supplier supplier){
        return supplierRepository.save(supplier);
    }

    public List<Supplier> getAllSupplier(){
        return supplierRepository.findByIsDeletedFalse();
    }
    public Supplier getSupplierById(Long supplierId){
        return supplierRepository.findBySupplierIdAndIsDeletedFalse(supplierId).orElseThrow(()-> new ResourceNotFoundException("Supplier not found with supplier ID: "+supplierId));
    }
    public Supplier updateSupplier(Long supplierId,Supplier updatedSupplier){
        Supplier existingSupplier=supplierRepository.findBySupplierIdAndIsDeletedFalse(supplierId).orElseThrow(()->new ResourceNotFoundException("Supplier not found with supplier ID: "+supplierId));
        existingSupplier.setSupplierName(updatedSupplier.getSupplierName());
        existingSupplier.setAddress(updatedSupplier.getAddress());
        existingSupplier.setEmail(updatedSupplier.getEmail());
        existingSupplier.setPhoneNo(updatedSupplier.getPhoneNo());
        return supplierRepository.save(existingSupplier);

    }
    public Supplier deleteSupplier(Long supplierId){
        Supplier existingSupplier=supplierRepository.findBySupplierIdAndIsDeletedFalse(supplierId).orElseThrow(()->new ResourceNotFoundException("Supplier not found with supplier ID: "+supplierId));
        existingSupplier.setIsDeleted(true);
        return supplierRepository.save(existingSupplier);
    }
    public void forceDeleteSupplier(Long supplierId){
        Supplier existingSupplier=supplierRepository.findBySupplierId(supplierId).orElseThrow(()->new ResourceNotFoundException("Supplier not found with supplier ID: "+supplierId));
        supplierRepository.delete(existingSupplier);
    }
    public List<Supplier> recentlyDeletedSupplier(){
        return supplierRepository.findByIsDeletedTrue();
    }

    public Supplier restoreSupplier(Long supplierId){
        Supplier existingSupplier=supplierRepository.findBySupplierId(supplierId).orElseThrow(()->new ResourceNotFoundException("Supplier not found with supplier ID: "+supplierId));
        if(!existingSupplier.getIsDeleted()){
            throw new IllegalStateException("The supplier is already active");
        }
        existingSupplier.setIsDeleted(false);
        return supplierRepository.save(existingSupplier);
    }

}
