package com.inventory.catalog.repository;
import com.inventory.catalog.entity.ProductSupplier;
import com.inventory.catalog.entity.ProductSupplierId;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductSupplierRepository extends JpaRepository<ProductSupplier, ProductSupplierId> {

}
