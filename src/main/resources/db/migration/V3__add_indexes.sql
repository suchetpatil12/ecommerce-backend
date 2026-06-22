CREATE INDEX idx_product_name
ON products(name);

CREATE INDEX idx_product_category
ON products(category_id);

CREATE INDEX idx_user_email
ON users(email);

CREATE INDEX idx_order_number
ON orders(order_number);