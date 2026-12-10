CREATE TABLE customers (
    customer_id SERIAL PRIMARY KEY,
    customer_name VARCHAR(100),
    email VARCHAR(100)
);

CREATE TABLE categories (
    category_id SERIAL PRIMARY KEY,
    category_name VARCHAR(100)
);

CREATE TABLE suppliers (
    supplier_id SERIAL PRIMARY KEY,
    supplier_name VARCHAR(100)
);

CREATE TABLE products (
    product_id SERIAL PRIMARY KEY,
    product_name VARCHAR(100),
    category_id INT REFERENCES categories(category_id),
    supplier_id INT REFERENCES suppliers(supplier_id),
    price DECIMAL(10,2),
    stock_quantity INT,
    reorder_level INT
);

CREATE TABLE orders (
    order_id SERIAL PRIMARY KEY,
    customer_id INT REFERENCES customers(customer_id),
    order_date DATE,
    total_amount DECIMAL(10,2)
);

CREATE TABLE employees (
    employee_id SERIAL PRIMARY KEY,
    employee_name VARCHAR(100),
    manager_id INT REFERENCES employees(employee_id)
);

-- INSERT CUSTOMERS
INSERT INTO customers (customer_name, email) VALUES
('Arun', 'arun@gmail.com'),
('Priya', 'priya@gmail.com'),
('Karthik', 'karthik@gmail.com'),
('Divya', 'divya@gmail.com'),
('Rahul', 'rahul@gmail.com'),
('Meena', 'meena@gmail.com');

-- INSERT CATEGORIES
INSERT INTO categories (category_name) VALUES
('Electronics'),
('Clothing'),
('Books'),
('Furniture');

-- INSERT SUPPLIERS
INSERT INTO suppliers (supplier_name) VALUES
('ABC Suppliers'),
('Tech World'),
('Global Traders'),
('Smart Distributors'),
('Prime Suppliers');

-- INSERT PRODUCTS
INSERT INTO products
(product_name, category_id, supplier_id, price, stock_quantity, reorder_level)
VALUES
('Laptop', 1, 2, 55000, 10, 5),
('Mobile', 1, 2, 20000, 15, 5),
('T-Shirt', 2, 1, 800, 50, 10),
('Jeans', 2, 1, 1500, 30, 8),
('SQL Book', 3, 3, 600, 20, 5),
('Java Book', 3, 3, 750, 12, 5),
('Office Chair', 4, 4, 5000, 8, 4),
('Table', 4, 4, 7500, 3, 5);

-- INSERT ORDERS
INSERT INTO orders (customer_id, order_date, total_amount) VALUES
(1, '2026-12-01', 55000),
(2, '2026-12-02', 20000),
(1, '2026-12-03', 1500),
(3, '2026-12-04', 600),
(4, '2026-12-05', 7500),
(2, '2026-12-06', 800),
(5, '2026-12-07', 5000);

-- INSERT EMPLOYEES
INSERT INTO employees (employee_name, manager_id) VALUES
('Manager A', NULL),
('Manager B', NULL),
('Employee 1', 1),
('Employee 2', 1),
('Employee 3', 2),
('Employee 4', 2);


-- 1. INNER JOIN: Customers and their orders
SELECT c.customer_name, o.order_id, o.total_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id;

-- 2. LEFT JOIN: All customers and their orders
SELECT c.customer_name, o.order_id
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id;

-- 3. RIGHT JOIN: All orders and their customers
SELECT c.customer_name, o.order_id
FROM customers c
RIGHT JOIN orders o
ON c.customer_id = o.customer_id;

-- 4. FULL OUTER JOIN: All customers and orders
SELECT c.customer_name, o.order_id
FROM customers c
FULL OUTER JOIN orders o
ON c.customer_id = o.customer_id;

-- 5. SELF JOIN: Employee and manager names
SELECT
    e.employee_name AS employee,
    m.employee_name AS manager
FROM employees e
LEFT JOIN employees m
ON e.manager_id = m.employee_id;

-- 6. Customers who have never placed orders
SELECT c.customer_id, c.customer_name
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

-- 7. All products and suppliers
SELECT p.product_name, s.supplier_name
FROM products p
FULL OUTER JOIN suppliers s
ON p.supplier_id = s.supplier_id;

-- TASK 3: AGGREGATIONS

-- 1. Total number of customers
SELECT COUNT(*) AS total_customers
FROM customers;

-- 2. Total revenue
SELECT SUM(total_amount) AS total_revenue
FROM orders;

-- 3. Average product price
SELECT AVG(price) AS average_price
FROM products;

-- 4. Total orders per customer
SELECT
    c.customer_name,
    COUNT(o.order_id) AS total_orders
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name;

-- 5. Revenue per category
SELECT
    cat.category_name,
    SUM(o.total_amount) AS revenue
FROM orders o
JOIN customers c ON o.customer_id = c.customer_id
JOIN products p ON p.product_id =
    CASE o.order_id
        WHEN 1 THEN 1
        WHEN 2 THEN 2
        WHEN 3 THEN 4
        WHEN 4 THEN 5
        WHEN 5 THEN 8
        WHEN 6 THEN 3
        WHEN 7 THEN 7
    END
JOIN categories cat ON p.category_id = cat.category_id
GROUP BY cat.category_id, cat.category_name;

-- 6. Categories having more than 2 products
SELECT
    c.category_name,
    COUNT(p.product_id) AS product_count
FROM categories c
JOIN products p ON c.category_id = p.category_id
GROUP BY c.category_id, c.category_name
HAVING COUNT(p.product_id) > 2;

-- 7. Categories with average order value above 1000
SELECT
    p.category_id,
    c.category_name,
    AVG(o.total_amount) AS average_order_value
FROM orders o
JOIN products p ON p.product_id =
    CASE o.order_id
        WHEN 1 THEN 1
        WHEN 2 THEN 2
        WHEN 3 THEN 4
        WHEN 4 THEN 5
        WHEN 5 THEN 8
        WHEN 6 THEN 3
        WHEN 7 THEN 7
    END
JOIN categories c ON p.category_id = c.category_id
GROUP BY p.category_id, c.category_name
HAVING AVG(o.total_amount) > 1000;

-- 8. Customers whose total spending exceeds 5000
SELECT
    c.customer_name,
    SUM(o.total_amount) AS total_spending
FROM customers c
JOIN orders o ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING SUM(o.total_amount) > 5000;
