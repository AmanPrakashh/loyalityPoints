INSERT INTO CUSTOMER (id, account_level) VALUES ('cust-123', 'SILVER');
INSERT INTO CUSTOMER (id, account_level) VALUES ('cust-456', 'GOLD');
INSERT INTO CUSTOMER (id, account_level) VALUES ('cust-789', 'BRONZE');


INSERT INTO TRANSACTION_EVENT (id, customer_id, type, points, amount, timestamp)
VALUES ('event-1', 'cust-123', 'PURCHASE', 50, 100.0, CURRENT_TIMESTAMP);

INSERT INTO TRANSACTION_EVENT (id, customer_id, type, points, amount, timestamp)
VALUES ('event-2', 'cust-456', 'PURCHASE', 70, 200.0, CURRENT_TIMESTAMP);
