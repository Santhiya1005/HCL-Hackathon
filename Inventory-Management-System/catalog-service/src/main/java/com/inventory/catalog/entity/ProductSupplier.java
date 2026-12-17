package com.inventory.catalog.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name = "product_supplier")
public class ProductSupplier {
    @EmbeddedId
    private ProductSupplierId id;
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("productId")
    @JoinColumn(name = "product_id")
    private Product product;
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("supplierId")
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;
    @Column(name = "supplier_price",precision = 12,scale = 2)
    private BigDecimal supplierPrice;
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public ProductSupplier(){}
    public ProductSupplier(Product product,Supplier supplier,BigDecimal supplierPrice){
        this.product=product;
        this.supplier=supplier;
        id=new ProductSupplierId(product.getProductId(),supplier.getSupplierId());
        this.supplierPrice=supplierPrice;
    }

    public BigDecimal getSupplierPrice() {
        return supplierPrice;
    }

    public void setSupplierPrice(BigDecimal supplierPrice) {
        if(supplierPrice!=null && supplierPrice.signum()>0) this.supplierPrice = supplierPrice;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    @PrePersist
    protected void onCreated(){
        createdAt=LocalDateTime.now();
    }
    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Supplier getSupplier(){
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

}