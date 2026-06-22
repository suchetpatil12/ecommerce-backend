-- ==========================
-- Categories
-- ==========================

CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500)
);

-- ==========================
-- Users
-- ==========================

CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    email VARCHAR(150) UNIQUE NOT NULL,
    password VARCHAR(255),
    role VARCHAR(30),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

-- ==========================
-- Products
-- ==========================

CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    price NUMERIC(10,2) NOT NULL,
    stock INTEGER NOT NULL,
    image_url VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    category_id BIGINT NOT NULL,

    CONSTRAINT fk_product_category
    FOREIGN KEY(category_id)
    REFERENCES categories(id)
);

-- ==========================
-- Orders
-- ==========================

CREATE TABLE orders (

    id BIGSERIAL PRIMARY KEY,

    order_number VARCHAR(100) UNIQUE,

    user_id BIGINT,

    total_amount NUMERIC(10,2),

    status VARCHAR(30),

    shipping_address TEXT,

    created_at TIMESTAMP,

    updated_at TIMESTAMP,

    CONSTRAINT fk_order_user
    FOREIGN KEY(user_id)
    REFERENCES users(id)

);

-- ==========================
-- Order Items
-- ==========================

CREATE TABLE order_items (

    id BIGSERIAL PRIMARY KEY,

    order_id BIGINT,

    product_id BIGINT,

    quantity INTEGER,

    unit_price NUMERIC(10,2),

    CONSTRAINT fk_item_order
    FOREIGN KEY(order_id)
    REFERENCES orders(id),

    CONSTRAINT fk_item_product
    FOREIGN KEY(product_id)
    REFERENCES products(id)

);

-- ==========================
-- Payments
-- ==========================

CREATE TABLE payments (

    id BIGSERIAL PRIMARY KEY,

    order_id BIGINT UNIQUE,

    amount NUMERIC(10,2),

    payment_status VARCHAR(30),

    transaction_id VARCHAR(255),

    payment_date TIMESTAMP,

    CONSTRAINT fk_payment_order
    FOREIGN KEY(order_id)
    REFERENCES orders(id)

);