CREATE TABLE IF NOT EXISTS products (
 id BIGSERIAL PRIMARY KEY, name VARCHAR(100) NOT NULL, sku VARCHAR(40) NOT NULL,
 price_per_kg NUMERIC(12,2) NOT NULL, unit VARCHAR(10) NOT NULL DEFAULT 'KG',
 active BOOLEAN NOT NULL DEFAULT TRUE, created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE UNIQUE INDEX IF NOT EXISTS ux_products_sku_upper ON products (UPPER(sku));
CREATE TABLE IF NOT EXISTS branches (
 id BIGSERIAL PRIMARY KEY, code VARCHAR(20) NOT NULL UNIQUE, name VARCHAR(100) NOT NULL,
 address VARCHAR(250), phone VARCHAR(20), active BOOLEAN NOT NULL DEFAULT TRUE,
 created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS branch_products (
 id BIGSERIAL PRIMARY KEY, branch_id BIGINT NOT NULL REFERENCES branches(id),
 product_id BIGINT NOT NULL REFERENCES products(id), price_per_kg NUMERIC(12,2) NOT NULL CHECK(price_per_kg>0),
 available_kg NUMERIC(12,3) NOT NULL DEFAULT 0 CHECK(available_kg>=0), active BOOLEAN NOT NULL DEFAULT TRUE,
 version BIGINT NOT NULL DEFAULT 0, CONSTRAINT uk_branch_products_branch_product UNIQUE(branch_id,product_id)
);
CREATE TABLE IF NOT EXISTS bills (
 id BIGSERIAL PRIMARY KEY, branch_id BIGINT NOT NULL REFERENCES branches(id), invoice_number VARCHAR(50) NOT NULL,
 sub_total NUMERIC(12,2) NOT NULL CHECK(sub_total>=0), discount_amount NUMERIC(12,2) NOT NULL CHECK(discount_amount>=0),
 total_amount NUMERIC(12,2) NOT NULL CHECK(total_amount>=0), payment_method VARCHAR(10) NOT NULL,
 status VARCHAR(15) NOT NULL DEFAULT 'PAID', created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
 CONSTRAINT uk_bills_branch_invoice UNIQUE(branch_id,invoice_number)
);
CREATE TABLE IF NOT EXISTS bill_items (
 id BIGSERIAL PRIMARY KEY, bill_id BIGINT NOT NULL REFERENCES bills(id) ON DELETE CASCADE,
 product_id BIGINT NOT NULL REFERENCES products(id), product_name VARCHAR(100) NOT NULL, sku VARCHAR(40) NOT NULL,
 weight_kg NUMERIC(12,3) NOT NULL CHECK(weight_kg>0), price_per_kg NUMERIC(12,2) NOT NULL, line_total NUMERIC(12,2) NOT NULL
);
CREATE TABLE IF NOT EXISTS stock_movements (
 id BIGSERIAL PRIMARY KEY, branch_product_id BIGINT NOT NULL REFERENCES branch_products(id),
 quantity_change_kg NUMERIC(12,3) NOT NULL CHECK(quantity_change_kg<>0), reason VARCHAR(20) NOT NULL,
 reference_id BIGINT, note VARCHAR(250), created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX IF NOT EXISTS ix_branch_products_branch ON branch_products(branch_id);
CREATE INDEX IF NOT EXISTS ix_bills_branch_created ON bills(branch_id,created_at DESC);
CREATE INDEX IF NOT EXISTS ix_stock_movements_bp_created ON stock_movements(branch_product_id,created_at DESC);