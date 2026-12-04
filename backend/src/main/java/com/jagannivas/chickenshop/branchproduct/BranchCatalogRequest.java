package com.jagannivas.chickenshop.branchproduct;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record BranchCatalogRequest(@NotNull @DecimalMin("0.01") @Digits(integer=10,fraction=2) BigDecimal pricePerKg,
 @NotNull @Digits(integer=9,fraction=3) BigDecimal stockAdjustmentKg,Boolean active) {}