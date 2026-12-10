-- REPORT 1: Total products available in each category

SELECT
    c.category_name,
    COUNT(p.product_id) AS total_products
FROM categories c
LEFT JOIN products p
ON c.category_id = p.category_id
GROUP BY c.category_id, c.category_name;


-- REPORT 2: Total stock quantity per category

SELECT
    c.category_name,
    SUM(p.stock_quantity) AS total_stock
FROM categories c
JOIN products p
ON c.category_id = p.category_id
GROUP BY c.category_id, c.category_name;


-- REPORT 3: Suppliers and their supplied products

SELECT
    s.supplier_name,
    p.product_name,
    p.price,
    p.stock_quantity
FROM suppliers s
LEFT JOIN products p
ON s.supplier_id = p.supplier_id
ORDER BY s.supplier_name;


-- REPORT 4: Products below reorder level

SELECT
    product_name,
    stock_quantity,
    reorder_level
FROM products
WHERE stock_quantity < reorder_level;


-- REPORT 5: Total inventory value per category

SELECT
    c.category_name,
    SUM(p.price * p.stock_quantity) AS inventory_value
FROM categories c
JOIN products p
ON c.category_id = p.category_id
GROUP BY c.category_id, c.category_name
HAVING SUM(p.price * p.stock_quantity) > 0
ORDER BY inventory_value DESC;
