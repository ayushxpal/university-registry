-- day18_indexing.sql
-- Database Management Systems Reference: Transactions, ACID, and Indexing

-- ===================================================
-- 1. DATABASE TRANSACTIONS & ACID PROPERTIES
-- ===================================================
-- A Transaction is a group of SQL statements that must run as a single unit.
-- Every transaction is guaranteed by the ACID principles:
-- 
-- A - ATOMICITY: "All or Nothing". If a transaction fails mid-way, all changes are rolled back.
-- C - CONSISTENCY: Enforces data constraints (rules). Balance cannot be negative.
-- I - ISOLATION: Concurrent transactions execute independently without interference.
-- D - DURABILITY: Once committed, changes are written permanently to disk (survives crashes).


-- ===================================================
-- 2. DATABASE INDEXING
-- ===================================================
-- Problem: Without an index, querying requires a "Table Scan" (scanning every row, O(N) time).
-- Solution: Create an Index to build a B-Tree search index (O(log N) lookup time).

-- Syntax to create an index:
-- CREATE INDEX index_name ON table_name(column_name);

-- Task: Optimize product queries based on price
-- Table: Products, Column: price
CREATE INDEX idx_price ON Products(price);
