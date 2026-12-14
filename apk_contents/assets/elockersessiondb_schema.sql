DROP TABLE IF EXISTS elockersessiondata;
CREATE TABLE IF NOT EXISTS elockersessiondata (
  primarykey TEXT NOT NULL PRIMARY KEY UNIQUE,
  data TEXT NOT NULL
);