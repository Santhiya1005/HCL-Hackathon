
USE transaction_lab;

-- SESSION 1

-- Step 1: Start transaction
START TRANSACTION;

-- Step 2: Read Arun's current balance
SELECT balance
FROM accounts
WHERE account_id = 101;

-- Step 3: Update Arun's balance
UPDATE accounts
SET balance = balance - 1000
WHERE account_id = 101;

-- Step 4: Wait here.
-- Do not commit yet.
-- Execute Session 2 now.

-- Step 5: After Session 2 completes,
-- commit this transaction.
COMMIT;

-- Step 6: Verify final balance
SELECT *
FROM accounts
WHERE account_id = 101;


-- SOLUTION: SELECT FOR UPDATE

START TRANSACTION;

-- Lock Arun's account row
SELECT balance
FROM accounts
WHERE account_id = 101
FOR UPDATE;

-- Update after obtaining the lock
UPDATE accounts
SET balance = balance - 500
WHERE account_id = 101;

COMMIT;

-- Verify
SELECT *
FROM accounts
WHERE account_id = 101;
