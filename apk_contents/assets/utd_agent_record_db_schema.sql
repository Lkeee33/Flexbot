-- UTD Agent Record table for Olsen CNA M1
CREATE TABLE IF NOT EXISTS utd_agent_record (
  request_id TEXT NOT NULL PRIMARY KEY UNIQUE,
  stop_id TEXT NOT NULL,
  substop_id TEXT,
  address_id TEXT,
  transporter_id TEXT,
  route_id TEXT,
  contact_status TEXT NOT NULL,
  contact_type TEXT,
  response_type TEXT,
  event TEXT,
  agent_message TEXT,
  is_success INTEGER NOT NULL DEFAULT 0,
  failure_reason TEXT,
  request_timestamp INTEGER NOT NULL,
  response_timestamp INTEGER,
  expiry_timestamp INTEGER,
  override_destination TEXT,
  tr_hash TEXT
);
CREATE INDEX IF NOT EXISTS idx_utd_stop_id ON utd_agent_record(stop_id);
CREATE INDEX IF NOT EXISTS idx_utd_substop_id ON utd_agent_record(substop_id);
CREATE INDEX IF NOT EXISTS idx_utd_agent_record_tr_hash ON utd_agent_record(tr_hash);
