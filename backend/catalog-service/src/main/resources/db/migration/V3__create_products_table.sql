CREATE TABLE products (
    id UUID PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    slug VARCHAR(180) NOT NULL UNIQUE,
    description TEXT,
    category_id UUID NOT NULL REFERENCES categories (id),
    supplier_id UUID NOT NULL,
    starting_price NUMERIC(12,2) NOT NULL CHECK (starting_price >= 0),
    trial_days INT NOT NULL DEFAULT 14,
    seal_s2b BOOLEAN NOT NULL DEFAULT FALSE,
    exports_data BOOLEAN NOT NULL DEFAULT FALSE,
    status VARCHAR(20) NOT NULL CHECK (status IN ('DRAFT', 'PUBLISHED')),
    logo_key VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_products_category_id ON products (category_id);
CREATE INDEX IF NOT EXISTS idx_products_status ON products (status);
CREATE INDEX IF NOT EXISTS idx_products_supplier_id ON products (supplier_id);