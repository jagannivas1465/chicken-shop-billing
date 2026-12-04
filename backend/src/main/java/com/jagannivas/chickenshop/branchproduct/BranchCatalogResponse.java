package com.jagannivas.chickenshop.branchproduct;
import java.math.BigDecimal;
public record BranchCatalogResponse(Long branchProductId,Long productId,String name,String sku,BigDecimal pricePerKg,BigDecimal availableKg,String unit,boolean active){
 public static BranchCatalogResponse from(BranchProduct bp){return new BranchCatalogResponse(bp.getId(),bp.getProduct().getId(),bp.getProduct().getName(),bp.getProduct().getSku(),bp.getPricePerKg(),bp.getAvailableKg(),bp.getProduct().getUnit(),bp.isActive());}
}