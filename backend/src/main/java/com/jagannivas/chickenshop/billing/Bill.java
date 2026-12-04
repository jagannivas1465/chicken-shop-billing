package com.jagannivas.chickenshop.billing;
import com.jagannivas.chickenshop.branch.Branch;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.*;
@Entity @Table(name="bills",uniqueConstraints=@UniqueConstraint(name="uk_bills_branch_invoice",columnNames={"branch_id","invoice_number"}))
public class Bill{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="branch_id",nullable=false) private Branch branch;
 @Column(name="invoice_number",nullable=false,length=50) private String invoiceNumber;
 @Column(name="sub_total",nullable=false,precision=12,scale=2) private BigDecimal subTotal;
 @Column(name="discount_amount",nullable=false,precision=12,scale=2) private BigDecimal discountAmount;
 @Column(name="total_amount",nullable=false,precision=12,scale=2) private BigDecimal totalAmount;
 @Enumerated(EnumType.STRING) @Column(name="payment_method",nullable=false,length=10) private PaymentMethod paymentMethod;
 @Column(nullable=false,length=15) private String status="PAID";
 @Column(nullable=false) private OffsetDateTime createdAt;
 @OneToMany(mappedBy="bill",cascade=CascadeType.ALL,orphanRemoval=true) private List<BillItem> items=new ArrayList<>();
 protected Bill(){}
 public Bill(Branch branch,String invoice,BigDecimal sub,BigDecimal discount,BigDecimal total,PaymentMethod method){this.branch=branch;invoiceNumber=invoice;subTotal=sub;discountAmount=discount;totalAmount=total;paymentMethod=method;}
 public void addItem(BillItem item){items.add(item);item.setBill(this);}
 @PrePersist void onCreate(){createdAt=OffsetDateTime.now();}
 public Long getId(){return id;} public Branch getBranch(){return branch;} public String getInvoiceNumber(){return invoiceNumber;}
 public BigDecimal getSubTotal(){return subTotal;} public BigDecimal getDiscountAmount(){return discountAmount;} public BigDecimal getTotalAmount(){return totalAmount;}
 public PaymentMethod getPaymentMethod(){return paymentMethod;} public String getStatus(){return status;} public OffsetDateTime getCreatedAt(){return createdAt;} public List<BillItem> getItems(){return items;}
}