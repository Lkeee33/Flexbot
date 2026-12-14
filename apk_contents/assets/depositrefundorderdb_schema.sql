DROP TABLE IF EXISTS t_deposit_refund_order;
CREATE TABLE IF NOT EXISTS t_deposit_refund_order (
  id VARCHAR(32) PRIMARY KEY UNIQUE,
  tracking_id NVARCHAR NOT NULL,
  created_at LONG NOT NULL,
  updated_at LONG NOT NULL,
  status VARCHAR(20) NOT NULL,
  refund_order_details NVARCHAR NOT NULL
);
