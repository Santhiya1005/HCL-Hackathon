package com.inventory.catalog.entity;
import java.util.Objects;
import java.io.Serializable;
import jakarta.persistence.*;

@Embeddable
public class ProductSupplierId implements Serializable{
    private static final long serialVersionUID=1L;
    @Column(name = "product_id")
    private Long productId;
    @Column(name = "supplier_id")
    private Long supplierId;

    public ProductSupplierId(){}
    public ProductSupplierId(Long productId,Long supplierId){
        this.productId=productId;
        this.supplierId=supplierId;
    }
    public Long getProductId(){
        return productId;
    }
    public void setProductId(Long productId){
        this.productId=productId;
    }
    public Long getSupplierId(){
        return supplierId;
    }
    public void setSupplierId(Long supplierId){
        this.supplierId=supplierId;
    }

    @Override
    public boolean equals(Object obj){
        if(obj==this) return true;
        if(obj==null || obj.getClass()!=getClass()) return false;
        ProductSupplierId that=(ProductSupplierId) obj;
        return Objects.equals(that.supplierId,supplierId) && Objects.equals(that.productId,productId);
    }
    @Override
    public int hashCode(){
        return Objects.hash(productId,supplierId);
    }
}