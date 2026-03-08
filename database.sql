CREATE TABLE accounts (
                          account_id SERIAL PRIMARY KEY,
                          account_holder_name VARCHAR(100),
                          account_number VARCHAR(20) UNIQUE,
                          balance DECIMAL(15,2),
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE transactions (
                              transaction_id SERIAL PRIMARY KEY,
                              account_number VARCHAR(20),
                              transaction_type VARCHAR(20),
                              amount DECIMAL(15,2),
                              transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);