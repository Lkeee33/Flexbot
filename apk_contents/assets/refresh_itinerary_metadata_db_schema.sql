DROP TABLE IF EXISTS refresh_itinerary_metadata;
CREATE TABLE IF NOT EXISTS refresh_itinerary_metadata (
   route_id TEXT,
   itinerary_version INTEGER
);
