
-- =====================================================
-- V1: Initial database schema
-- SmartStock - Inventory Management System
-- =====================================================

-- =====================================================
-- 1. CATEGORIES
-- =====================================================

CREATE TABLE categories (
                            id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            name VARCHAR(100) NOT NULL UNIQUE,
                            description TEXT,
                            created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- =====================================================
-- 2. SUPPLIERS
-- =====================================================

CREATE TABLE suppliers (
                           id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           name VARCHAR(150) NOT NULL,
                           phone VARCHAR(30) NOT NULL,
                           created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- =====================================================
-- 3. CUSTOMERS
-- =====================================================

CREATE TABLE customers (
                           id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           name VARCHAR(150) NOT NULL,
                           email VARCHAR(255) NOT NULL,
                           password_hash VARCHAR(255) NOT NULL,
                           phone VARCHAR(30) NOT NULL,

                           postal_code VARCHAR(10) NOT NULL,
                           street VARCHAR(150) NOT NULL,
                           number VARCHAR(20) NOT NULL,
                           complement VARCHAR(100),
                           neighborhood VARCHAR(100) NOT NULL,
                           city VARCHAR(100) NOT NULL,
                           state VARCHAR(2) NOT NULL,

                           created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                           CONSTRAINT uq_customers_email UNIQUE (email)
);

-- =====================================================
-- 4. PRODUCTS
-- =====================================================

CREATE TABLE products (
                          id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          category_id BIGINT NOT NULL,

                          sku VARCHAR(50) NOT NULL UNIQUE,
                          name VARCHAR(150) NOT NULL,
                          description TEXT,

                          price NUMERIC(12, 2) NOT NULL,

                          quantity_on_hand INTEGER NOT NULL DEFAULT 0,
                          quantity_reserved INTEGER NOT NULL DEFAULT 0,

                          active BOOLEAN NOT NULL DEFAULT TRUE,

                          created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                          CONSTRAINT fk_products_category
                              FOREIGN KEY (category_id)
                                  REFERENCES categories (id)
                                  ON DELETE RESTRICT,

                          CONSTRAINT chk_products_price
                              CHECK (price >= 0),

                          CONSTRAINT chk_products_quantity_on_hand
                              CHECK (quantity_on_hand >= 0),

                          CONSTRAINT chk_products_quantity_reserved
                              CHECK (
                                  quantity_reserved >= 0
                                      AND quantity_reserved <= quantity_on_hand
                                  )
);

-- =====================================================
-- 5. STOCK ENTRIES
-- =====================================================

CREATE TABLE stock_entries (
                               id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                               supplier_id BIGINT NOT NULL,

                               received_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                               created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                               CONSTRAINT fk_stock_entries_supplier
                                   FOREIGN KEY (supplier_id)
                                       REFERENCES suppliers (id)
                                       ON DELETE RESTRICT
);

-- =====================================================
-- 6. STOCK ENTRY ITEMS
-- =====================================================

CREATE TABLE stock_entry_items (
                                   id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                   stock_entry_id BIGINT NOT NULL,
                                   product_id BIGINT NOT NULL,

                                   quantity INTEGER NOT NULL,
                                   unit_cost NUMERIC(12, 2) NOT NULL,

                                   CONSTRAINT fk_stock_entry_items_entry
                                       FOREIGN KEY (stock_entry_id)
                                           REFERENCES stock_entries (id)
                                           ON DELETE RESTRICT,

                                   CONSTRAINT fk_stock_entry_items_product
                                       FOREIGN KEY (product_id)
                                           REFERENCES products (id)
                                           ON DELETE RESTRICT,

                                   CONSTRAINT uq_stock_entry_product
                                       UNIQUE (stock_entry_id, product_id),

                                   CONSTRAINT chk_stock_entry_items_quantity
                                       CHECK (quantity > 0),

                                   CONSTRAINT chk_stock_entry_items_unit_cost
                                       CHECK (unit_cost >= 0)
);

-- =====================================================
-- 7. ORDERS
-- =====================================================

CREATE TABLE orders (
                        id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        customer_id BIGINT NOT NULL,

                        status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
                        total_amount NUMERIC(12, 2) NOT NULL DEFAULT 0,

                        expires_at TIMESTAMPTZ,

    -- Shipping address snapshot
                        shipping_postal_code VARCHAR(10) NOT NULL,
                        shipping_street VARCHAR(150) NOT NULL,
                        shipping_number VARCHAR(20) NOT NULL,
                        shipping_complement VARCHAR(100),
                        shipping_neighborhood VARCHAR(100) NOT NULL,
                        shipping_city VARCHAR(100) NOT NULL,
                        shipping_state VARCHAR(2) NOT NULL,

                        created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                        CONSTRAINT fk_orders_customer
                            FOREIGN KEY (customer_id)
                                REFERENCES customers (id)
                                ON DELETE RESTRICT,

                        CONSTRAINT chk_orders_status
                            CHECK (
                                status IN (
                                           'PENDING',
                                           'CONFIRMED',
                                           'CANCELLED',
                                           'EXPIRED'
                                    )
                                ),

                        CONSTRAINT chk_orders_total_amount
                            CHECK (total_amount >= 0)
);

-- =====================================================
-- 8. ORDER ITEMS
-- =====================================================

CREATE TABLE order_items (
                             id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             order_id BIGINT NOT NULL,
                             product_id BIGINT NOT NULL,

                             quantity INTEGER NOT NULL,
                             unit_price NUMERIC(12, 2) NOT NULL,

                             CONSTRAINT fk_order_items_order
                                 FOREIGN KEY (order_id)
                                     REFERENCES orders (id)
                                     ON DELETE RESTRICT,

                             CONSTRAINT fk_order_items_product
                                 FOREIGN KEY (product_id)
                                     REFERENCES products (id)
                                     ON DELETE RESTRICT,

                             CONSTRAINT uq_order_product
                                 UNIQUE (order_id, product_id),

                             CONSTRAINT chk_order_items_quantity
                                 CHECK (quantity > 0),

                             CONSTRAINT chk_order_items_unit_price
                                 CHECK (unit_price >= 0)
);

-- =====================================================
-- INDEXES
-- =====================================================

CREATE INDEX idx_products_category_id
    ON products (category_id);

CREATE INDEX idx_stock_entries_supplier_id
    ON stock_entries (supplier_id);

CREATE INDEX idx_stock_entry_items_product_id
    ON stock_entry_items (product_id);

CREATE INDEX idx_orders_customer_id
    ON orders (customer_id);

CREATE INDEX idx_orders_status
    ON orders (status);

CREATE INDEX idx_order_items_product_id
    ON order_items (product_id);
