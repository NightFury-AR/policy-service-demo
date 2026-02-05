CREATE TABLE policy (
                        id UUID PRIMARY KEY,
                        policy_number VARCHAR(100) NOT NULL UNIQUE,
                        holder_name VARCHAR(255),
                        status VARCHAR(50),
                        created_at TIMESTAMP
);

