package com.amazon.rabbit.routeassignment;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import com.amazon.rabbit.weblab.UTRGatingWeblabs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceDischargeGatingManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/routeassignment/GeofenceDischargeGatingManagerImpl;", "Lcom/amazon/rabbit/routeassignment/GeofenceDischargeGatingManager;", "minimumTreatmentValidator", "Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "geofenceDischargeWeblab", "Lcom/amazon/rabbit/weblab/UTRGatingWeblabs;", "isGeofenceDischargeEnabled", "", "isQC", "isGSF", "isGeofenceEnabledForStation", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeofenceDischargeGatingManagerImpl implements GeofenceDischargeGatingManager {
    private final UTRGatingWeblabs geofenceDischargeWeblab;
    private final WeblabMinimumTreatmentValidator minimumTreatmentValidator;
    private final RemoteConfigFacade remoteConfigFacade;

    @Inject
    public GeofenceDischargeGatingManagerImpl(WeblabMinimumTreatmentValidator minimumTreatmentValidator, RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(minimumTreatmentValidator, "minimumTreatmentValidator");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.minimumTreatmentValidator = minimumTreatmentValidator;
        this.remoteConfigFacade = remoteConfigFacade;
        this.geofenceDischargeWeblab = UTRGatingWeblabs.RABBIT_AOS_ROUTE_ASSIGNMENT_GEOFENCE_TRACKING;
    }

    private final boolean isGeofenceEnabledForStation() {
        return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.ROUTE_ASSIGNMENT_GEOFENCE_TRACKING);
    }

    @Override // com.amazon.rabbit.routeassignment.GeofenceDischargeGatingManager
    public boolean isGeofenceDischargeEnabled(boolean isQC, boolean isGSF) {
        String str;
        if (isGeofenceEnabledForStation()) {
            str = "T1";
        } else if (isQC) {
            str = "T2";
        } else {
            str = isGSF ? "T3" : "T4";
        }
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(this.geofenceDischargeWeblab, str);
    }
}
