-- ROLLBACK demonstration
BEGIN;

UPDATE Payment
SET payment_status = 'Paid'
WHERE payment_id = 2;

ROLLBACK;

-- COMMIT demonstration
BEGIN;

UPDATE Payment
SET payment_status = 'Paid'
WHERE payment_id = 6;

COMMIT;

-- Verify the final payment records
SELECT * FROM Payment
WHERE payment_id IN (2, 6);
