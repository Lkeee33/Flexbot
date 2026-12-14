package com.amazon.majixplatform.texmex;

import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyMetricConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapsConfigConstants.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/majixplatform/texmex/MapsConfigConstants;", "", "<init>", "()V", "CONFIG_NAME_SENSORML_CONFIG", "", "MAPBOX_TOKEN", "HERE_TOKEN", "CONFIG_DATA_NAME_STYLESHEET_URL", "STYLESHEET_URL_KEY", TripSafetyMetricConstants.ACTIVITY_NAVIGATION, "NAVIGATION_ENABLE", "JC_TILES_AID", "JC_TILES_LMTINF", "OFFLINE_ROUTING_ONLINE_ONLY_FALLBACK_DELAY_MS", "TIMEOUT_FAILED_HYBRID_REQUEST", "NEW_HTTP_CLIENT_ENABLE", "USE_LOCATION_BASED_COMPASS_ENABLE", "COMPASS_UPDATE_BEARING_TOLERANCE_STANDARD", "COMPASS_UPDATE_TTL_STANDARD", "COMPASS_UPDATE_BEARING_TOLERANCE_LOCATION_BASED", "COMPASS_UPDATE_TTL_LOCATION_BASED", "MODE_OF_TRANSPORT", "MODE_OF_TRANSPORT_DRAW_PARKING_LOCATION", "ROUTE_PREFETCH", "ROUTE_PREFETCH_ENABLED", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsConfigConstants {
    public static final String COMPASS_UPDATE_BEARING_TOLERANCE_LOCATION_BASED = "compassUpdateTolerance_LocationBased";
    public static final String COMPASS_UPDATE_BEARING_TOLERANCE_STANDARD = "compassUpdateTolerance";
    public static final String COMPASS_UPDATE_TTL_LOCATION_BASED = "compassUpdateTTL_LocationBased";
    public static final String COMPASS_UPDATE_TTL_STANDARD = "compassUpdateTtl";
    private static final String CONFIG_DATA_NAME_STYLESHEET_URL = "GetStyleSheet";
    public static final String CONFIG_NAME_SENSORML_CONFIG = "SensorMLConfig";
    public static final String HERE_TOKEN = "HERE_token";
    public static final MapsConfigConstants INSTANCE = new MapsConfigConstants();
    public static final String JC_TILES_AID = "JCTiles_aid";
    public static final String JC_TILES_LMTINF = "JCTiles_lmtinf";
    public static final String MAPBOX_TOKEN = "Mapbox_token";
    public static final String MODE_OF_TRANSPORT = "ModeOfTransport";
    public static final String MODE_OF_TRANSPORT_DRAW_PARKING_LOCATION = "drawParkingLocation";
    public static final String NAVIGATION = "Navigation";
    public static final String NAVIGATION_ENABLE = "Navigation_enable";
    public static final String NEW_HTTP_CLIENT_ENABLE = "NewHttpClient_enable";
    public static final String OFFLINE_ROUTING_ONLINE_ONLY_FALLBACK_DELAY_MS = "OnlineRouteRequestTimeout";
    public static final String ROUTE_PREFETCH = "RoutePrefetch";
    public static final String ROUTE_PREFETCH_ENABLED = "useOnline";
    private static final String STYLESHEET_URL_KEY = "styleSheets";
    public static final String TIMEOUT_FAILED_HYBRID_REQUEST = "TimeoutFailedHybridRequest";
    public static final String USE_LOCATION_BASED_COMPASS_ENABLE = "LocationBasedCompassEngine_enable";

    private MapsConfigConstants() {
    }
}
