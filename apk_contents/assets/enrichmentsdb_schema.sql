DROP TABLE IF EXISTS enrichment;
CREATE TABLE IF NOT EXISTS enrichment (
  _enrichmentid TEXT NOT NULL PRIMARY KEY UNIQUE,
  enrichmenttype TEXT NOT NULL,
  enrichmentdata TEXT,
  targetid TEXT NOT NULL,
  targettype TEXT NOT NULL
);

DROP TABLE IF EXISTS photoAttribute;
CREATE TABLE IF NOT EXISTS photoAttribute (
    addressid TEXT NOT NULL,
    stopid TEXT NOT NULL,
    photoid TEXT NOT NULL,
    attributetype TEXT NOT NULL,
    filepath TEXT,
    orderby INT UNSIGNED,
    CONSTRAINT pkphotoaddressid PRIMARY KEY (addressid,photoid)
);

DROP TABLE IF EXISTS shipperPackages;
CREATE TABLE IF NOT EXISTS shipperPackages (
    transportRequestid TEXT NOT NULL,
    stopId TEXT NOT NULL,
    scannableId TEXT NOT NULL,
    transportRequestState TEXT NOT NULL,
    transportObjectState TEXT NOT NULL,
    assignedTransporterId TEXT,
    stationCode TEXT
);

DROP TABLE IF EXISTS breakPackage;
CREATE TABLE IF NOT EXISTS breakPackage (
    breaksEnrichment TEXT NOT NULL
);

DROP TABLE IF EXISTS defectPreventionGuardrails;
CREATE TABLE IF NOT EXISTS defectPreventionGuardrails (
    stopId TEXT NOT NULL,
    trId TEXT NOT NULL,
    addressId TEXT NOT NULL,
    preventSimultaneousDelivery INTEGER NOT NULL,
    preventSimultaneousDeliveryDNRRisk INTEGER NOT NULL,
    preventSimultaneousDeliveryUnsupportedPropertyType INTEGER NOT NULL,
    requireSignature INTEGER NOT NULL,
    changeDeliveryLocationToLocker INTEGER NOT NULL,
    showDriverNotificationOfRiskyDelivery INTEGER NOT NULL,
    CONSTRAINT pkstoptrid PRIMARY KEY (stopId,trId)
);

DROP TABLE IF EXISTS compositeGraphLocation;
CREATE TABLE IF NOT EXISTS compositeGraphLocation (
    stopId TEXT NOT NULL,
    referenceLocationLat DOUBLE NOT NULL,
    referenceLocationLong DOUBLE NOT NULL
);

DROP TABLE IF EXISTS graphLocation;
CREATE TABLE IF NOT EXISTS graphLocation (
    stopId TEXT NOT NULL,
    arcId INTEGER,
    arcOffset DOUBLE,
    sideOfStreet TEXT,
    uTurnAlongArcRestricted TEXT
);

DROP TABLE IF EXISTS floorMetadata;
CREATE TABLE IF NOT EXISTS floorMetadata (
    addressId TEXT NOT NULL,
    floorIndex INTEGER,
    floorDisplay TEXT
);

DROP TABLE IF EXISTS placeEnrichment;
CREATE TABLE IF NOT EXISTS placeEnrichment (
    stopId TEXT NOT NULL,
    placeId TEXT NOT NULL,
    placeType TEXT NOT NULL,
    placeSubType TEXT,
    address TEXT NOT NULL,
    floors TEXT,
    placeTags TEXT,
    notes TEXT,
    accessCodes TEXT,
    CONSTRAINT pkplaceid PRIMARY KEY (stopId,placeId)
);

DROP TABLE IF EXISTS stopTimeWindow;
CREATE TABLE IF NOT EXISTS stopTimeWindow (
    stopId TEXT NOT NULL PRIMARY KEY,
    shouldHideTimeWindow INTEGER NOT NULL,
    dueSoonOffsetInSec INTEGER NOT NULL
);

DROP TABLE IF EXISTS stopEnhancedVisibility;
CREATE TABLE IF NOT EXISTS stopEnhancedVisibility (
    stopId TEXT NOT NULL PRIMARY KEY,
    data TEXT NOT NULL
);

DROP TABLE IF EXISTS premiumDelivery;
CREATE TABLE IF NOT EXISTS premiumDelivery (
    isRushItinerary INTEGER NOT NULL
);

DROP TABLE IF EXISTS pickupScanConstraints;
CREATE TABLE IF NOT EXISTS pickupScanConstraints (
    stopId TEXT NOT NULL PRIMARY KEY,
    constraintsData TEXT NOT NULL
);

DROP TABLE IF EXISTS expectedExecutors;
CREATE TABLE IF NOT EXISTS expectedExecutors (
    targetId TEXT NOT NULL,
    executorType TEXT,
    executorId TEXT
);
