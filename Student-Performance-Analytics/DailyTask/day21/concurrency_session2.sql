
USE transaction_lab;

-- SESSION 2

-- TASK 1: Read Arun's current balance
SELECT balance
FROM accounts
WHERE account_id = 101;

-- TASK 2: Try updating the same account

START TRANSACTION;

UPDATE accounts
SET balance = balance - 2000
WHERE account_id = 101;

COMMIT;

-- TASK 3: Verify final balance

SELECT *
FROM accounts
WHERE account_id = 101;


-- TASK 4: Demonstrate SELECT FOR UPDATE

START TRANSACTION;

SELECT balance
FROM accounts
WHERE account_id = 101
FOR UPDATE;


UPDATE accounts
SET balance = balance - 500
WHERE account_id = 101;

COMMIT;

SELECT *
FROM accounts
WHERE account_id = 101;
