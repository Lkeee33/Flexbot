package com.amazon.rabbitjj.locationProvider;

import kotlin.Metadata;

/* JADX INFO: compiled from: LocationFusionMetricConstants.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbitjj/locationProvider/LocationFusionMetricConstants;", "", "<init>", "()V", "KEY_PROVIDER", "", "KEY_REASON", "KEY_ERROR", "KEY_EMIT_COUNT", "KEY_DROP_COUNT", "KEY_ACCURACY_MEAN", "KEY_STOP_DURATION_MS", "KEY_STOP_ID", "KEY_SUBSTOP_IDS", "KEY_SUBSTOP_ID", "KEY_SUBSTOP_INDEX", "KEY_SUBSTOP_DURATION_MS", "KEY_JJ_EMIT_COUNT", "KEY_JJ_DROP_COUNT", "KEY_BUNNY_EMIT_COUNT", "KEY_BUNNY_DROP_COUNT", "REASON_NAN_COORDINATES", "REASON_GNSS_ERROR", "REASON_INVALID_LLA", "REASON_INVALID_TIME", "REASON_STALE_FIX", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationFusionMetricConstants {
    public static final LocationFusionMetricConstants INSTANCE = new LocationFusionMetricConstants();
    public static final String KEY_ACCURACY_MEAN = "accuracyMean";
    public static final String KEY_BUNNY_DROP_COUNT = "bunnyDropCount";
    public static final String KEY_BUNNY_EMIT_COUNT = "bunnyEmitCount";
    public static final String KEY_DROP_COUNT = "dropCount";
    public static final String KEY_EMIT_COUNT = "emitCount";
    public static final String KEY_ERROR = "error";
    public static final String KEY_JJ_DROP_COUNT = "jjDropCount";
    public static final String KEY_JJ_EMIT_COUNT = "jjEmitCount";
    public static final String KEY_PROVIDER = "provider";
    public static final String KEY_REASON = "reason";
    public static final String KEY_STOP_DURATION_MS = "stopDurationMs";
    public static final String KEY_STOP_ID = "stopId";
    public static final String KEY_SUBSTOP_DURATION_MS = "substopDurationMs";
    public static final String KEY_SUBSTOP_ID = "substopId";
    public static final String KEY_SUBSTOP_IDS = "substopIds";
    public static final String KEY_SUBSTOP_INDEX = "substopIndex";
    public static final String REASON_GNSS_ERROR = "gnss_error";
    public static final String REASON_INVALID_LLA = "invalid_lla";
    public static final String REASON_INVALID_TIME = "invalid_time";
    public static final String REASON_NAN_COORDINATES = "nan_coordinates";
    public static final String REASON_STALE_FIX = "stale_fix";

    private LocationFusionMetricConstants() {
    }
}
