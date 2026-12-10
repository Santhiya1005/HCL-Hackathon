
USE transaction_lab;

-- Insert Bank Accounts
INSERT INTO accounts (account_id, account_holder, balance)
VALUES
(101, 'Arun', 10000.00),
(102, 'Bala', 5000.00),
(103, 'Kumar', 8000.00);

-- Insert Orders
INSERT INTO orders (customer_name, total_amount, order_status)
VALUES
('Arun', 2500.00, 'PENDING'),
('Bala', 1500.00, 'PENDING'),
('Kumar', 3000.00, 'PENDING');

-- Insert Inventory
INSERT INTO inventory (product_id, product_name, stock_quantity)
VALUES
(1, 'Laptop', 10),
(2, 'Keyboard', 25),
(3, 'Mouse', 30);

-- Verify Bank Accounts
SELECT * FROM accounts;

-- Verify Orders
SELECT * FROM orders;

-- Verify Inventory
SELECT * FROM inventory;
