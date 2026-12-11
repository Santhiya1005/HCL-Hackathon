# Day 22 - SQL Transactions

## Overview
This project demonstrates SQL transactions using MySQL, focusing on data consistency and concurrency control.

## Concepts Covered
- COMMIT and ROLLBACK
- ACID Properties
- SAVEPOINT
- AUTOCOMMIT
- Transaction Isolation Levels
- SELECT FOR UPDATE
- Row-Level Locking

## Practical Implementation
1. Performed a bank money transfer using COMMIT.
2. Demonstrated ROLLBACK after a forced failure.
3. Practiced SAVEPOINT and partial rollback.
4. Demonstrated inventory stock deduction.
5. Used SELECT FOR UPDATE to prevent concurrent stock updates.

## Files
- `transactions.sql` - SQL queries and practical implementation.
- `output.txt` - Expected terminal output.

## Tools Used
- MySQL
- MySQL Workbench

## Result
Successfully implemented SQL transactions and demonstrated that ROLLBACK maintains database consistency.
