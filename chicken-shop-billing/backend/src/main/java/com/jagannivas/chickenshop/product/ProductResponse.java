package com.jagannivas.chickenshop.product;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record ProductResponse(
        Long id, String name, String sku, BigDecimal pricePerKg,
        String unit, boolean active, OffsetDateTime createdAt
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(), product.getName(), product.getSku(),
                product.getPricePerKg(), product.getUnit(),
                product.isActive(), product.getCreatedAt()
        );
    }
}
