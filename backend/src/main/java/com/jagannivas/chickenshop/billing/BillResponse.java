package com.jagannivas.chickenshop.billing;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
public record BillResponse(Long id,Long branchId,String invoiceNumber,BigDecimal subTotal,BigDecimal discountAmount,
 BigDecimal totalAmount,String paymentMethod,String status,OffsetDateTime createdAt,List<BillItemResponse> items){
 public static BillResponse from(Bill b){return new BillResponse(b.getId(),b.getBranch().getId(),b.getInvoiceNumber(),b.getSubTotal(),
  b.getDiscountAmount(),b.getTotalAmount(),b.getPaymentMethod().name(),b.getStatus(),b.getCreatedAt(),
  b.getItems().stream().map(BillItemResponse::from).toList());}
}