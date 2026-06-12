-- Seed data: 3 customers and transactions spanning six different months

-- Customers
INSERT INTO customers (id, name) VALUES (1, 'Alice Johnson');
INSERT INTO customers (id, name) VALUES (2, 'Bob Smith');
INSERT INTO customers (id, name) VALUES (3, 'Carol Lee');

-- Reward transactions (transactions span six different months)
-- Columns: customer_id, amount, transaction_date
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (1, 120.00, '2026-01-05');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (1, 75.50,  '2026-02-10');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (2, 200.00, '2026-03-15');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (3, 99.99,  '2026-04-20');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (2, 130.00, '2026-05-12');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (1, 45.00,  '2026-06-01');

-- Additional transactions to provide more realistic data
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (3, 250.00, '2026-01-22');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (2, 60.00,  '2026-03-30');
INSERT INTO reward_transactions (customer_id, amount, transaction_date) VALUES (1, 300.00, '2026-05-25');

-- Note: IDs for customers are explicitly provided to make seeding deterministic.
-- If your database has different naming or a different naming strategy, adjust column names accordingly.