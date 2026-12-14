DROP TABLE IF EXISTS enforcement;
CREATE TABLE IF NOT EXISTS enforcement (
  _enforcementid INTEGER PRIMARY KEY,
  enforcementtimestamp LONG NOT NULL,
  enforcementseverity TEXT,
  enforcementtype TEXT
);