package com.jagannivas.chickenshop.billing;
import com.jagannivas.chickenshop.product.Product;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="bill_items")
public class BillItem{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="bill_id",nullable=false) private Bill bill;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="product_id",nullable=false) private Product product;
 @Column(name="product_name",nullable=false,length=100) private String productName;
 @Column(nullable=false,length=40) private String sku;
 @Column(name="weight_kg",nullable=false,precision=12,scale=3) private BigDecimal weightKg;
 @Column(name="price_per_kg",nullable=false,precision=12,scale=2) private BigDecimal pricePerKg;
 @Column(name="line_total",nullable=false,precision=12,scale=2) private BigDecimal lineTotal;
 protected BillItem(){}
 public BillItem(Product p,BigDecimal kg,BigDecimal price,BigDecimal total){product=p;productName=p.getName();sku=p.getSku();weightKg=kg;pricePerKg=price;lineTotal=total;}
 void setBill(Bill bill){this.bill=bill;}
 public Long getId(){return id;} public Long getProductId(){return product.getId();} public String getProductName(){return productName;} public String getSku(){return sku;}
 public BigDecimal getWeightKg(){return weightKg;} public BigDecimal getPricePerKg(){return pricePerKg;} public BigDecimal getLineTotal(){return lineTotal;}
}