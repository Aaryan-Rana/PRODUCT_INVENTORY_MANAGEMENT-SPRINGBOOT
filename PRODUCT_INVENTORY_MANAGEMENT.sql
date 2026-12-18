CREATE DATABASE product_inventory;
USE product_inventory;
CREATE TABLE products (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(150) NOT NULL, description TEXT, price DECIMAL(10,2) NOT NULL, quantity INT NOT NULL DEFAULT 0, category VARCHAR(100) NOT NULL, active BOOLEAN DEFAULT TRUE, CHECK (price > 0), CHECK (quantity >= 0));
INSERT INTO products(name, description, price, quantity, category, active)VALUES('Laptop', 'Dell Inspiron Laptop', 55000.00, 10, 'Electronics', TRUE),('Mobile', 'Samsung Smartphone', 25000.00, 20, 'Electronics', TRUE),('Chair', 'Office revolving chair', 3500.00, 15, 'Furniture', TRUE),('Table', 'Wooden office table', 7000.00, 8, 'Furniture', TRUE),('Notebook', 'A4 ruled notebook', 50.00, 100, 'Stationery', TRUE);
SELECT * FROM products;
SELECT * FROM products WHERE id = 1;
SELECT * FROM products WHERE category = 'Electronics';
UPDATE products SET price = 60000, quantity = 12 WHERE id = 1;
DELETE FROM products WHERE id = 1;