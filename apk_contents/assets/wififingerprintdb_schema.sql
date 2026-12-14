DROP TABLE IF EXISTS wififingerprint;
CREATE TABLE IF NOT EXISTS wififingerprint (
  place_id TEXT NOT NULL PRIMARY KEY UNIQUE,
  wifi_fingerprint_model TEXT NOT NULL,
  md5 TEXT,
  model_timestamp INTEGER
);
