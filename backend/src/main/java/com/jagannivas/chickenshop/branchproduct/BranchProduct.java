package com.jagannivas.chickenshop.branchproduct;
import com.jagannivas.chickenshop.branch.Branch;
import com.jagannivas.chickenshop.product.Product;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="branch_products",uniqueConstraints=@UniqueConstraint(name="uk_branch_products_branch_product",columnNames={"branch_id","product_id"}))
public class BranchProduct{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="branch_id",nullable=false) private Branch branch;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="product_id",nullable=false) private Product product;
 @Column(name="price_per_kg",nullable=false,precision=12,scale=2) private BigDecimal pricePerKg;
 @Column(name="available_kg",nullable=false,precision=12,scale=3) private BigDecimal availableKg=BigDecimal.ZERO;
 @Column(nullable=false) private boolean active=true;
 @Version private Long version;
 protected BranchProduct(){}
 public BranchProduct(Branch b,Product p,BigDecimal price,BigDecimal openingStock){branch=b;product=p;pricePerKg=price;availableKg=openingStock;}
 public void updatePrice(BigDecimal price){pricePerKg=price;} public void setActive(boolean active){this.active=active;}
 public void adjustStock(BigDecimal delta){BigDecimal next=availableKg.add(delta);if(next.signum()<0)throw new IllegalArgumentException("Insufficient stock for "+product.getName()+". Available: "+availableKg+" KG");availableKg=next;}
 public Long getId(){return id;} public Branch getBranch(){return branch;} public Product getProduct(){return product;}
 public BigDecimal getPricePerKg(){return pricePerKg;} public BigDecimal getAvailableKg(){return availableKg;} public boolean isActive(){return active;}
}