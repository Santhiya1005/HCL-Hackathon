# Day 22 - SQL Transactions

## Objective
Learn SQL transactions and understand how to maintain database consistency using MySQL.

## Concepts Covered
- ACID Properties
- COMMIT and ROLLBACK
- SAVEPOINT
- AUTOCOMMIT
- Transaction Isolation Levels
- Dirty, Non-repeatable and Phantom Reads
- SELECT FOR UPDATE
- Concurrent Transactions

## Files
- schema.sql - Creates database tables.
- seed.sql - Inserts sample records.
- transactions.sql - Demonstrates transactions.
- concurrency_session1.sql - First MySQL session.
- concurrency_session2.sql - Second MySQL session.
- output.txt - Expected execution output.

## Practical Tasks
1. Performed successful bank transfers using COMMIT.
2. Demonstrated ROLLBACK using a forced failure.
3. Practiced SAVEPOINT.
4. Updated order and inventory records within a transaction.
5. Tested concurrent updates using two MySQL sessions.
6. Used SELECT FOR UPDATE to prevent unsafe concurrent updates.

## Execution
```bash
mysql -u root -p < schema.sql
mysql -u root -p < seed.sql
mysql -u root -p < transactions.sql
```

Run concurrency files separately in two MySQL sessions.

## Learning Outcome
Understood transaction management, rollback handling, ACID properties, and concurrency control in MySQL.

**Key Takeaway:** Rollback leaves data consistent.
