package com.amazon.rabbit.routeassignment;

import kotlin.Metadata;

/* JADX INFO: compiled from: GeofenceDischargeGatingManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/routeassignment/GeofenceDischargeGatingManager;", "", "isGeofenceDischargeEnabled", "", "isQC", "isGSF", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeofenceDischargeGatingManager {

    /* JADX INFO: compiled from: GeofenceDischargeGatingManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ boolean isGeofenceDischargeEnabled$default(GeofenceDischargeGatingManager geofenceDischargeGatingManager, boolean z2, boolean z3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isGeofenceDischargeEnabled");
        }
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        if ((i2 & 2) != 0) {
            z3 = false;
        }
        return geofenceDischargeGatingManager.isGeofenceDischargeEnabled(z2, z3);
    }

    boolean isGeofenceDischargeEnabled(boolean isQC, boolean isGSF);
}
