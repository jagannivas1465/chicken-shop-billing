package com.jagannivas.chickenshop.billing;
import java.math.BigDecimal;
public record BillItemResponse(Long productId,String productName,String sku,BigDecimal weightKg,BigDecimal pricePerKg,BigDecimal lineTotal){
 public static BillItemResponse from(BillItem i){return new BillItemResponse(i.getProductId(),i.getProductName(),i.getSku(),i.getWeightKg(),i.getPricePerKg(),i.getLineTotal());}
}