
USE transaction_lab;

-- TASK 1: Check initial balances

SELECT * FROM accounts;


-- TASK 2: Successful Bank Transfer
-- Transfer Rs. 2000 from Arun to Bala

START TRANSACTION;

UPDATE accounts
SET balance = balance - 2000
WHERE account_id = 101;

UPDATE accounts
SET balance = balance + 2000
WHERE account_id = 102;

COMMIT;

SELECT * FROM accounts;


-- TASK 3: Forced Failure and ROLLBACK
-- Transfer Rs. 3000 from Arun to Kumar
-- Force a failure before completing the transfer

START TRANSACTION;

UPDATE accounts
SET balance = balance - 3000
WHERE account_id = 101;

-- Deliberately trigger an error
UPDATE accounts
SET balance = balance + 3000
WHERE account_id = 999;

-- Roll back the transaction manually
ROLLBACK;

SELECT * FROM accounts;


-- TASK 4: SAVEPOINT Demonstration

START TRANSACTION;

UPDATE accounts
SET balance = balance - 500
WHERE account_id = 101;

SAVEPOINT transfer_point;

UPDATE accounts
SET balance = balance + 500
WHERE account_id = 102;

-- Undo changes made after the savepoint
ROLLBACK TO SAVEPOINT transfer_point;

-- Complete the transaction
ROLLBACK;

SELECT * FROM accounts;


-- TASK 5: Order Transaction

START TRANSACTION;

UPDATE inventory
SET stock_quantity = stock_quantity - 2
WHERE product_id = 1
AND stock_quantity >= 2;

UPDATE orders
SET order_status = 'CONFIRMED'
WHERE order_id = 1;

COMMIT;

SELECT * FROM inventory;
SELECT * FROM orders;


-- TASK 6: Autocommit Status

SELECT @@autocommit;


-- TASK 7: Isolation Level

SELECT @@transaction_isolation;

-- Set isolation level for the next transaction
SET TRANSACTION ISOLATION LEVEL
REPEATABLE READ;

START TRANSACTION;

SELECT * FROM accounts;

COMMIT;

