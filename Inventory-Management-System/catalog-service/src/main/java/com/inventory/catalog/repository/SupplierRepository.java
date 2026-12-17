package com.inventory.catalog.repository;
import com.inventory.catalog.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SupplierRepository extends JpaRepository<Supplier,Long>{
    List<Supplier> findByIsDeletedFalse();
    Optional<Supplier> findBySupplierIdAndIsDeletedFalse(Long supplierId);
    List<Supplier> findByIsDeletedTrue();
    Optional<Supplier> findBySupplierId(Long supplierId);
}
