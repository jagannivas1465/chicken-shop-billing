package com.jagannivas.chickenshop.product;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "products", uniqueConstraints = {
        @UniqueConstraint(name = "uk_products_sku", columnNames = "sku")
})
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 40)
    private String sku;

    @Column(name = "price_per_kg", nullable = false, precision = 12, scale = 2)
    private BigDecimal pricePerKg;

    @Column(nullable = false, length = 10)
    private String unit = "KG";

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false)
    private OffsetDateTime createdAt;

    @PrePersist
    void onCreate() {
        createdAt = OffsetDateTime.now();
    }

    protected Product() {}

    public Product(String name, String sku, BigDecimal pricePerKg, String unit, boolean active) {
        this.name = name;
        this.sku = sku;
        this.pricePerKg = pricePerKg;
        this.unit = unit;
        this.active = active;
    }

    public void update(String name, String sku, BigDecimal pricePerKg, String unit, boolean active) {
        this.name = name;
        this.sku = sku;
        this.pricePerKg = pricePerKg;
        this.unit = unit;
        this.active = active;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSku() { return sku; }
    public BigDecimal getPricePerKg() { return pricePerKg; }
    public String getUnit() { return unit; }
    public boolean isActive() { return active; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
}
