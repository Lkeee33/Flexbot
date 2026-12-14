package com.amazon.rabbit.android.shared.location;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeotraceMetricsHelperImpl.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u001f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0014\u0010\u001e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0014\u0010 \u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0014\u0010\"\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0014\u0010$\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0014\u0010&\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0014\u0010(\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0014\u0010*\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0014\u0010,\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007¨\u0006."}, d2 = {"Lcom/amazon/rabbit/android/shared/location/GeotraceMetricConstants;", "", "<init>", "()V", "DATABASE_FULL", "", "getDATABASE_FULL", "()Ljava/lang/String;", "FUSED_CLIENT_API_NAME", "getFUSED_CLIENT_API_NAME", "LOCATION_SERVICE_NAME", "getLOCATION_SERVICE_NAME", "LOCATION_MANAGER_API_NAME", "getLOCATION_MANAGER_API_NAME", "MAX_TIME_BETWEEN_TRACE_UPDATES_MS", "", "getMAX_TIME_BETWEEN_TRACE_UPDATES_MS", "()J", "CONNECT_OP_TYPE", "getCONNECT_OP_TYPE", "DISCONNECT_OP_TYPE", "getDISCONNECT_OP_TYPE", "CONNECTION_FAILED_OP_TYPE", "getCONNECTION_FAILED_OP_TYPE", "CONNECTION_SUCCESS_OP_TYPE", "getCONNECTION_SUCCESS_OP_TYPE", "CLEAR_STALE_DATA_OP_TYPE", "getCLEAR_STALE_DATA_OP_TYPE", "REQUEST_LOCATION_UPDATES_OP_TYPE", "getREQUEST_LOCATION_UPDATES_OP_TYPE", "START_SERVICE_FOR_GEOFENCE_OP_TYPE", "getSTART_SERVICE_FOR_GEOFENCE_OP_TYPE", "STOP_SERVICE_OP_TYPE", "getSTOP_SERVICE_OP_TYPE", "UNIFIED_LOCATION_PROVIDER_ON_OP_TYPE", "getUNIFIED_LOCATION_PROVIDER_ON_OP_TYPE", "UNIFIED_LOCATION_PROVIDER_OFF_OP_TYPE", "getUNIFIED_LOCATION_PROVIDER_OFF_OP_TYPE", "GTS_LEGACY_PROVIDER_OP_TYPE", "getGTS_LEGACY_PROVIDER_OP_TYPE", "FOREGROUND_SERVICE_START_NOT_ALLOWED_EXCEPTION", "getFOREGROUND_SERVICE_START_NOT_ALLOWED_EXCEPTION", "BACKGROUND_SERVICE_START_NOT_ALLOWED_EXCEPTION", "getBACKGROUND_SERVICE_START_NOT_ALLOWED_EXCEPTION", "SECURITY_EXCEPTION", "getSECURITY_EXCEPTION", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeotraceMetricConstants {
    public static final int $stable = 0;
    public static final GeotraceMetricConstants INSTANCE = new GeotraceMetricConstants();
    private static final String DATABASE_FULL = "DatabaseFull";
    private static final String FUSED_CLIENT_API_NAME = "FusedLocationProviderClient";
    private static final String LOCATION_SERVICE_NAME = "LocationUpdatesService";
    private static final String LOCATION_MANAGER_API_NAME = "LocationManager";
    private static final long MAX_TIME_BETWEEN_TRACE_UPDATES_MS = TimeUnit.SECONDS.toMillis(5);
    private static final String CONNECT_OP_TYPE = "Connect";
    private static final String DISCONNECT_OP_TYPE = "Disconnect";
    private static final String CONNECTION_FAILED_OP_TYPE = "Connection Failed";
    private static final String CONNECTION_SUCCESS_OP_TYPE = "Connection Success";
    private static final String CLEAR_STALE_DATA_OP_TYPE = "Clear Stale Data";
    private static final String REQUEST_LOCATION_UPDATES_OP_TYPE = "RequestLocationUpdates";
    private static final String START_SERVICE_FOR_GEOFENCE_OP_TYPE = "Start Service for Arrival Geofence";
    private static final String STOP_SERVICE_OP_TYPE = "Stop Location service.";
    private static final String UNIFIED_LOCATION_PROVIDER_ON_OP_TYPE = "Using Unified Location Provider";
    private static final String UNIFIED_LOCATION_PROVIDER_OFF_OP_TYPE = "Using Fused or Legacy Location Provider";
    private static final String GTS_LEGACY_PROVIDER_OP_TYPE = "Starting GTS with Fused or Legacy Location Provider";
    private static final String FOREGROUND_SERVICE_START_NOT_ALLOWED_EXCEPTION = "ForegroundServiceStartNotAllowedException";
    private static final String BACKGROUND_SERVICE_START_NOT_ALLOWED_EXCEPTION = "BackgroundServiceStartNotAllowedException";
    private static final String SECURITY_EXCEPTION = "SecurityException";

    private GeotraceMetricConstants() {
    }

    public final String getBACKGROUND_SERVICE_START_NOT_ALLOWED_EXCEPTION() {
        return BACKGROUND_SERVICE_START_NOT_ALLOWED_EXCEPTION;
    }

    public final String getCLEAR_STALE_DATA_OP_TYPE() {
        return CLEAR_STALE_DATA_OP_TYPE;
    }

    public final String getCONNECTION_FAILED_OP_TYPE() {
        return CONNECTION_FAILED_OP_TYPE;
    }

    public final String getCONNECTION_SUCCESS_OP_TYPE() {
        return CONNECTION_SUCCESS_OP_TYPE;
    }

    public final String getCONNECT_OP_TYPE() {
        return CONNECT_OP_TYPE;
    }

    public final String getDATABASE_FULL() {
        return DATABASE_FULL;
    }

    public final String getDISCONNECT_OP_TYPE() {
        return DISCONNECT_OP_TYPE;
    }

    public final String getFOREGROUND_SERVICE_START_NOT_ALLOWED_EXCEPTION() {
        return FOREGROUND_SERVICE_START_NOT_ALLOWED_EXCEPTION;
    }

    public final String getFUSED_CLIENT_API_NAME() {
        return FUSED_CLIENT_API_NAME;
    }

    public final String getGTS_LEGACY_PROVIDER_OP_TYPE() {
        return GTS_LEGACY_PROVIDER_OP_TYPE;
    }

    public final String getLOCATION_MANAGER_API_NAME() {
        return LOCATION_MANAGER_API_NAME;
    }

    public final String getLOCATION_SERVICE_NAME() {
        return LOCATION_SERVICE_NAME;
    }

    public final long getMAX_TIME_BETWEEN_TRACE_UPDATES_MS() {
        return MAX_TIME_BETWEEN_TRACE_UPDATES_MS;
    }

    public final String getREQUEST_LOCATION_UPDATES_OP_TYPE() {
        return REQUEST_LOCATION_UPDATES_OP_TYPE;
    }

    public final String getSECURITY_EXCEPTION() {
        return SECURITY_EXCEPTION;
    }

    public final String getSTART_SERVICE_FOR_GEOFENCE_OP_TYPE() {
        return START_SERVICE_FOR_GEOFENCE_OP_TYPE;
    }

    public final String getSTOP_SERVICE_OP_TYPE() {
        return STOP_SERVICE_OP_TYPE;
    }

    public final String getUNIFIED_LOCATION_PROVIDER_OFF_OP_TYPE() {
        return UNIFIED_LOCATION_PROVIDER_OFF_OP_TYPE;
    }

    public final String getUNIFIED_LOCATION_PROVIDER_ON_OP_TYPE() {
        return UNIFIED_LOCATION_PROVIDER_ON_OP_TYPE;
    }
}
