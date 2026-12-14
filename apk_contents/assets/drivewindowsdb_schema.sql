DROP TABLE IF EXISTS drivewindow;
CREATE TABLE IF NOT EXISTS drivewindow (
  _drivewindowid INTEGER PRIMARY KEY,
  drivewindowstart LONG NOT NULL,
  drivewindowend LONG NOT NULL
);