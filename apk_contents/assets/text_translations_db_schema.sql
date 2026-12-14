/*
 * Copyright 2025 Amazon.com, Inc. or its affiliates. All Rights Reserved.
 */

DROP TABLE IF EXISTS text_translation;
CREATE TABLE IF NOT EXISTS text_translation (
  _id TEXT NOT NULL PRIMARY KEY UNIQUE,
  entity_id TEXT NOT NULL,
  text_raw TEXT NOT NULL,
  text_translated TEXT,
  first_read_tracked TEXT NOT NULL,
  requested_at LONG NOT NULL,
  completed_at LONG,
  status TEXT NOT NULL,
  request_type TEXT NOT NULL
);
