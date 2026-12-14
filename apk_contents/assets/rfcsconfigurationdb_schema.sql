DROP TABLE IF EXISTS rcfsconfigurationdata;
CREATE TABLE IF NOT EXISTS rcfsconfigurationdata (
  primarykey TEXT NOT NULL PRIMARY KEY UNIQUE,
  data TEXT NOT NULL
);