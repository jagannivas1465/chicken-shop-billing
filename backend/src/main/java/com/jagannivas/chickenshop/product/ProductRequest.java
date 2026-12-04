package com.jagannivas.chickenshop.product;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Size(max = 40) String sku,
        @NotNull @DecimalMin(value = "0.01") @Digits(integer = 10, fraction = 2)
        BigDecimal pricePerKg,
        @NotBlank @Pattern(regexp = "KG", message = "Only KG is supported in this version")
        String unit,
        Boolean active
) {}
