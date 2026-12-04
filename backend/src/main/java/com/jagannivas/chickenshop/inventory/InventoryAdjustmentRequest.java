package com.jagannivas.chickenshop.inventory;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record InventoryAdjustmentRequest(@NotNull @Positive Long productId,
 @NotNull @Digits(integer=9,fraction=3) BigDecimal quantityChangeKg,@Size(max=250) String note){}