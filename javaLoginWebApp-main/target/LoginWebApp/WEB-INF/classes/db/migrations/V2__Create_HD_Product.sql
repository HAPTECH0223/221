CREATE TABLE product (
    product_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    product_name VARCHAR(100),
    product_description VARCHAR(255),
    product_color VARCHAR(50),
    product_size VARCHAR(20),
    product_price DECIMAL(10,2)
);