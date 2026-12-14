package com.amazon.rabbit.android.data.deg.itinerary.metadata;

import kotlin.Metadata;

/* JADX INFO: compiled from: RefreshItineraryMetadataDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tX\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"REFRESH_ITINERARY_METADATA_DATABASE_NAME", "", "REFRESH_ITINERARY_METADATA_TABLE", "REFRESH_ITINERARY_METADATA_SCHEMA", "REFRESH_ITINERARY_METADATA_DATABASE_VERSION", "", "COL_REFRESH_ITINERARY_METADATA_ROUTE_ID", "COL_REFRESH_ITINERARY_METADATA_ITINERARY_VERSION", "REFRESH_ITINERARY_METADATA_COLUMNS", "", "getREFRESH_ITINERARY_METADATA_COLUMNS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "RabbitAndroidFramework_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RefreshItineraryMetadataDatabaseKt {
    public static final String COL_REFRESH_ITINERARY_METADATA_ROUTE_ID = "route_id";
    public static final String REFRESH_ITINERARY_METADATA_DATABASE_NAME = "refresh_itinerary_metadata_db";
    public static final int REFRESH_ITINERARY_METADATA_DATABASE_VERSION = 2;
    public static final String REFRESH_ITINERARY_METADATA_SCHEMA = "refresh_itinerary_metadata_db_schema.sql";
    public static final String REFRESH_ITINERARY_METADATA_TABLE = "refresh_itinerary_metadata";
    public static final String COL_REFRESH_ITINERARY_METADATA_ITINERARY_VERSION = "itinerary_version";
    private static final String[] REFRESH_ITINERARY_METADATA_COLUMNS = {"route_id", COL_REFRESH_ITINERARY_METADATA_ITINERARY_VERSION};

    public static final String[] getREFRESH_ITINERARY_METADATA_COLUMNS() {
        return REFRESH_ITINERARY_METADATA_COLUMNS;
    }
}
