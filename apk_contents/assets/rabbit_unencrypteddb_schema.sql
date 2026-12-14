DROP TABLE IF EXISTS simple_data_records;
CREATE TABLE IF NOT EXISTS simple_data_records (
  simple_data_type TEXT NOT NULL PRIMARY KEY UNIQUE,
  simple_data_content TEXT NOT NULL,
  simple_data_last_update_time INTEGER NOT NULL
);