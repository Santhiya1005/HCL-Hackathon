
CREATE DATABASE IF NOT EXISTS inventory_db;
USE inventory_db;

DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50),
    balance DECIMAL(10,2) NOT NULL
);

INSERT INTO accounts VALUES
(1, 'Santhiya', 10000.00),
(2, 'Rahul', 5000.00);

SELECT * FROM accounts;

START TRANSACTION;

UPDATE accounts
SET balance = balance - 2000
WHERE account_id = 1;

UPDATE accounts
SET balance = balance + 2000
WHERE account_id = 2;

COMMIT;

SELECT * FROM accounts;

START TRANSACTION;

UPDATE accounts
SET balance = balance - 1000
WHERE account_id = 1;

-- Simulating a failure:
-- Destination account does not exist.
UPDATE accounts
SET balance = balance + 1000
WHERE account_id = 99;

ROLLBACK;

SELECT * FROM accounts;


START TRANSACTION;

UPDATE accounts
SET balance = balance - 500
WHERE account_id = 1;

SAVEPOINT transfer_step;

UPDATE accounts
SET balance = balance + 500
WHERE account_id = 2;

-- Undo only changes after SAVEPOINT
ROLLBACK TO transfer_step;

-- Permanently save remaining transaction changes
ROLLBACK;

SELECT * FROM accounts;


SELECT @@autocommit;

SET autocommit = 0;

START TRANSACTION;

UPDATE accounts
SET balance = balance + 500
WHERE account_id = 1;

COMMIT;

SET autocommit = 1;

SELECT * FROM accounts;


-- READ UNCOMMITTED
SET SESSION TRANSACTION ISOLATION LEVEL READ UNCOMMITTED;

-- READ COMMITTED
SET SESSION TRANSACTION ISOLATION LEVEL READ COMMITTED;

-- REPEATABLE READ (MySQL default)
SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;

-- SERIALIZABLE
SET SESSION TRANSACTION ISOLATION LEVEL SERIALIZABLE;


START TRANSACTION;

-- Lock the selected account row.
SELECT balance
FROM accounts
WHERE account_id = 1
FOR UPDATE;

-- Update safely while holding the row lock.
UPDATE accounts
SET balance = balance - 100
WHERE account_id = 1;

COMMIT;

SELECT * FROM accounts;


DROP TABLE IF EXISTS inventory_stock;

CREATE TABLE inventory_stock (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    available_stock INT NOT NULL
);

INSERT INTO inventory_stock VALUES
(101, 'Laptop', 10),
(102, 'Keyboard', 20);

-- Successful stock deduction

START TRANSACTION;

SELECT available_stock
FROM inventory_stock
WHERE product_id = 101
FOR UPDATE;

UPDATE inventory_stock
SET available_stock = available_stock - 2
WHERE product_id = 101
AND available_stock >= 2;

COMMIT;

SELECT * FROM inventory_stock;


START TRANSACTION;

SELECT available_stock
FROM inventory_stock
WHERE product_id = 101
FOR UPDATE;

UPDATE inventory_stock
SET available_stock = available_stock - 5
WHERE product_id = 101;

-- Simulate an error and undo the stock deduction.
ROLLBACK;

SELECT * FROM inventory_stock;

-- Expected: Stock remains unchanged after rollback.
