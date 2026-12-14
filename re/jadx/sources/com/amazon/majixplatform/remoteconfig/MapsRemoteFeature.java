package com.amazon.majixplatform.remoteconfig;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsRemoteFeature.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b5\b\u0086\u0081\u0002\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4¨\u00066"}, d2 = {"Lcom/amazon/majixplatform/remoteconfig/MapsRemoteFeature;", "", "<init>", "(Ljava/lang/String;I)V", "CELL_BASED_MAPS_CELL_LIMIT", "CELL_BASED_MAPS_ITINERARY_BUFFER", "CELL_BASED_MAPS_TILES_MAX_ZOOM_LEVEL", "CELL_BASED_MAPS_TILES_MIN_ZOOM_LEVEL", "CONTEXTUAL_FEEDBACK_ENABLE_ADD_PHOTO", "CONTEXTUAL_FEEDBACK_PHOTO_GEOFENCE_RADIUS", "CONTEXTUAL_FEEDBACK_WRONG_STOP_LOCATION_ONLY", "DELIVERY_GEOFENCE_RADIUS", "DELIVERY_NEIGHBOR_GEOFENCE_RADIUS", "DEBUG_P_ICON", "DEVIATION_FRESHNESS_DURATION_IN_SEC", "DEVIATION_HYBRID_MODE_DELAY_IN_MS", "DEVIATION_MAX_REFRESH_COUNT", "DEVIATION_SOURCE_THRESHOLD_IN_MTS", "FUEL_STOP_OPTIMIZATION", "FUEL_STOP_OPTIMIZATION_V2", "GRAD_NAV_ELIGIBLE_SCOPE_LIST", "JC_TILES_DARK_LAYER_OPACITY", "JC_TILES_ENABLED", "JC_TILES_MAX_ZOOM_LEVEL", "JC_TILES_MIN_ZOOM_LEVEL", "JC_TILES_TILE_SIZE", "JC_TILES_URL", "JIGSAW_PERFORMANCE_MONITOR", "KIRCHHOFF_ANDROID_LOCATION_CADENCE_CONFIG", "KIRCHHOFF_ANDROID_LOCATION_TRANSMIT_INTERVAL_MICROS", "MAJIX_HOLODECK_GATE", "MAPS_CELL_DOWNLOAD_FAILURE_THRESHOLD", "MAPS_CONFIGURABLE_LOGGING_VERBOSITY", "ML_PARKING_DETECTION", "NECTO_PROXY_URL", "OFFLINE_DOWNLOAD_CONNECT_TIMEOUT", "OFFLINE_DOWNLOAD_MAX_RETRY_COUNT", "OFFLINE_DOWNLOAD_RESOURCE_TIMEOUT", "OFFLINE_DOWNLOAD_RETRY_BACKOFF_MULTIPLIER", "OFFLINE_DOWNLOAD_TIMEOUT_INTERVAL", "OFFLINE_MAPS_DISCOVERY_SERVICE_URL", "ON_MAP_WIDGETS", "PLACES_IAF_UNIFICATION_ACCESS_CODE", "PLACES_IAF_UNIFICATION_BUSINESS_HOURS", "PLACES_IAF_UNIFICATION_DELIVERY_INSTRUCTIONS", "PREFETCH_CACHE_FRESHNESS_DURATION_IN_SEC", "PREFETCH_CACHE_SIZE", "SPEED_LIMIT_OVERRIDE_ADJUSTED_SPEED_LIMITS", "SPEED_LIMIT_OVERRIDE_ADJUSTMENT", "SPEED_LIMIT_OVERRIDE_ENABLED", "SPEED_LIMIT_OVERRIDE_FIXED_FOUR_WHEELER", "SPEED_LIMIT_OVERRIDE_FIXED_TWO_WHEELER", "SPEED_LIMIT_OVERRIDE_MODE", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MapsRemoteFeature {
    CELL_BASED_MAPS_CELL_LIMIT,
    CELL_BASED_MAPS_ITINERARY_BUFFER,
    CELL_BASED_MAPS_TILES_MAX_ZOOM_LEVEL,
    CELL_BASED_MAPS_TILES_MIN_ZOOM_LEVEL,
    CONTEXTUAL_FEEDBACK_ENABLE_ADD_PHOTO,
    CONTEXTUAL_FEEDBACK_PHOTO_GEOFENCE_RADIUS,
    CONTEXTUAL_FEEDBACK_WRONG_STOP_LOCATION_ONLY,
    DELIVERY_GEOFENCE_RADIUS,
    DELIVERY_NEIGHBOR_GEOFENCE_RADIUS,
    DEBUG_P_ICON,
    DEVIATION_FRESHNESS_DURATION_IN_SEC,
    DEVIATION_HYBRID_MODE_DELAY_IN_MS,
    DEVIATION_MAX_REFRESH_COUNT,
    DEVIATION_SOURCE_THRESHOLD_IN_MTS,
    FUEL_STOP_OPTIMIZATION,
    FUEL_STOP_OPTIMIZATION_V2,
    GRAD_NAV_ELIGIBLE_SCOPE_LIST,
    JC_TILES_DARK_LAYER_OPACITY,
    JC_TILES_ENABLED,
    JC_TILES_MAX_ZOOM_LEVEL,
    JC_TILES_MIN_ZOOM_LEVEL,
    JC_TILES_TILE_SIZE,
    JC_TILES_URL,
    JIGSAW_PERFORMANCE_MONITOR,
    KIRCHHOFF_ANDROID_LOCATION_CADENCE_CONFIG,
    KIRCHHOFF_ANDROID_LOCATION_TRANSMIT_INTERVAL_MICROS,
    MAJIX_HOLODECK_GATE,
    MAPS_CELL_DOWNLOAD_FAILURE_THRESHOLD,
    MAPS_CONFIGURABLE_LOGGING_VERBOSITY,
    ML_PARKING_DETECTION,
    NECTO_PROXY_URL,
    OFFLINE_DOWNLOAD_CONNECT_TIMEOUT,
    OFFLINE_DOWNLOAD_MAX_RETRY_COUNT,
    OFFLINE_DOWNLOAD_RESOURCE_TIMEOUT,
    OFFLINE_DOWNLOAD_RETRY_BACKOFF_MULTIPLIER,
    OFFLINE_DOWNLOAD_TIMEOUT_INTERVAL,
    OFFLINE_MAPS_DISCOVERY_SERVICE_URL,
    ON_MAP_WIDGETS,
    PLACES_IAF_UNIFICATION_ACCESS_CODE,
    PLACES_IAF_UNIFICATION_BUSINESS_HOURS,
    PLACES_IAF_UNIFICATION_DELIVERY_INSTRUCTIONS,
    PREFETCH_CACHE_FRESHNESS_DURATION_IN_SEC,
    PREFETCH_CACHE_SIZE,
    SPEED_LIMIT_OVERRIDE_ADJUSTED_SPEED_LIMITS,
    SPEED_LIMIT_OVERRIDE_ADJUSTMENT,
    SPEED_LIMIT_OVERRIDE_ENABLED,
    SPEED_LIMIT_OVERRIDE_FIXED_FOUR_WHEELER,
    SPEED_LIMIT_OVERRIDE_FIXED_TWO_WHEELER,
    SPEED_LIMIT_OVERRIDE_MODE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MapsRemoteFeature.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/majixplatform/remoteconfig/MapsRemoteFeature$Companion;", "", "<init>", "()V", "fromString", "Lcom/amazon/majixplatform/remoteconfig/MapsRemoteFeature;", "value", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MapsRemoteFeature fromString(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                String upperCase = value.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return MapsRemoteFeature.valueOf(upperCase);
            } catch (IllegalArgumentException unused) {
                MLog.e$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Invalid remote feature value: ", value), null, null, 12, null);
                return null;
            }
        }
    }

    public static EnumEntries<MapsRemoteFeature> getEntries() {
        return $ENTRIES;
    }
}
