CREATE TABLE transactions (
  id BIGSERIAL PRIMARY KEY,
  user_id BIGINT NOT NULL,
  status VARCHAR(20) NOT NULL,
  amount NUMERIC(12,2) NOT NULL,
  created_at TIMESTAMP NOT NULL
);

INSERT INTO transactions (user_id, status, amount, created_at)
SELECT
  (random() * 100000)::BIGINT,
  CASE
    WHEN random() < 0.33 THEN 'SUCCESS'
    WHEN random() < 0.66 THEN 'FAILED'
    ELSE 'PENDING'
  END,
  ROUND((random() * 10000)::numeric, 2),
  NOW() - (random() * INTERVAL '365 days')
FROM generate_series(1, 5000000);

CREATE INDEX idx_status_created_at
ON transactions (status, created_at DESC);

ANALYZE transactions;