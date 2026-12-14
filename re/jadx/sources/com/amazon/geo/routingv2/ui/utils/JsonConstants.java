package com.amazon.geo.routingv2.ui.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: GtExtensions.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/geo/routingv2/ui/utils/JsonConstants;", "", "<init>", "()V", "LAT", "", "getLAT", "()Ljava/lang/String;", "LNG", "getLNG", "LATITUDE", "getLATITUDE", "LONGITUDE", "getLONGITUDE", "NORTHEAST", "getNORTHEAST", "SOUTHWEST", "getSOUTHWEST", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class JsonConstants {
    public static final JsonConstants INSTANCE = new JsonConstants();
    private static final String LAT = "lat";
    private static final String LNG = "lon";
    private static final String LATITUDE = "latitude";
    private static final String LONGITUDE = "longitude";
    private static final String NORTHEAST = "northeast";
    private static final String SOUTHWEST = "southwest";

    private JsonConstants() {
    }

    public final String getLAT() {
        return LAT;
    }

    public final String getLATITUDE() {
        return LATITUDE;
    }

    public final String getLNG() {
        return LNG;
    }

    public final String getLONGITUDE() {
        return LONGITUDE;
    }

    public final String getNORTHEAST() {
        return NORTHEAST;
    }

    public final String getSOUTHWEST() {
        return SOUTHWEST;
    }
}
