package com.inventory.catalog.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "supplier")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "supplier_id")
    private Long supplierId;
    @Column(name = "supplier_name",nullable = false,length = 50)
    private String supplierName;
    @Column(name = "email",nullable = false,length = 150)
    private String email;
    @Column(name = "phone_no",length = 50,nullable = false)
    private String phoneNo;
    @Column(name = "address",length = 350,nullable = false)
    private String address;
    @Column(name = "registered_at",nullable = false)
    private LocalDateTime registeredAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @Column(name = "is_deleted")
    private Boolean isDeleted = false;
    public Supplier(){}
    public Supplier(String supplierName,String email,String phoneNo,String address){
        this.supplierName=supplierName;
        this.email=email;
        this.phoneNo=phoneNo;
        this.address=address;
    }
    public Long getSupplierId(){
        return supplierId;
    }
    public void setSupplierId(Long supplierId){
        this.supplierId=supplierId;
    }

    public String getSupplierName(){
        return supplierName;
    }
    public void setSupplierName(String supplierName){
        this.supplierName=supplierName;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }

    public String getPhoneNo(){
        return phoneNo;
    }
    public void setPhoneNo(String phoneNo){
        this.phoneNo=phoneNo;
    }

    public String getAddress(){
        return address;
    }
    public void setAddress(String address){
        this.address=address;
    }

    public LocalDateTime getRegisteredAt(){
        return registeredAt;
    }
    public LocalDateTime getUpdatedAt(){
        return updatedAt;
    }

    public Boolean getIsDeleted(){
        return isDeleted;
    }
    public void setIsDeleted(Boolean isDeleted){
        this.isDeleted=isDeleted;
    }

    @PrePersist
    protected void onRegister(){
        LocalDateTime now=LocalDateTime.now();
        registeredAt=now;
        updatedAt=now;
    }
    @PreUpdate
    protected void onUpdate(){
        updatedAt=LocalDateTime.now();
    }
}
