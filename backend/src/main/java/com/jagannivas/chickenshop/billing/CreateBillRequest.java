package com.jagannivas.chickenshop.billing;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;
public record CreateBillRequest(@NotEmpty List<@Valid BillLineRequest> items,@NotNull PaymentMethod paymentMethod,
 @NotNull @DecimalMin("0.00") @Digits(integer=10,fraction=2) BigDecimal discountAmount){
 public record BillLineRequest(@NotNull @Positive Long productId,@NotNull @DecimalMin("0.001") @Digits(integer=9,fraction=3) BigDecimal weightKg){}
}