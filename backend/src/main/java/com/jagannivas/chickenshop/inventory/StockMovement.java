package com.jagannivas.chickenshop.inventory;
import com.jagannivas.chickenshop.branchproduct.BranchProduct;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
@Entity @Table(name="stock_movements")
public class StockMovement{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="branch_product_id",nullable=false) private BranchProduct branchProduct;
 @Column(name="quantity_change_kg",nullable=false,precision=12,scale=3) private BigDecimal quantityChangeKg;
 @Column(nullable=false,length=20) private String reason;
 @Column(name="reference_id") private Long referenceId;
 @Column(length=250) private String note;
 @Column(nullable=false) private OffsetDateTime createdAt;
 protected StockMovement(){}
 public StockMovement(BranchProduct bp,BigDecimal change,String reason,Long referenceId,String note){branchProduct=bp;quantityChangeKg=change;this.reason=reason;this.referenceId=referenceId;this.note=note;}
 @PrePersist void onCreate(){createdAt=OffsetDateTime.now();}
}