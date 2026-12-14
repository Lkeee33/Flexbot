package com.amazon.rabbit.android.geofence.experiments;

import com.amazon.rabbit.android.geofence.statemachineutil.GeocodeModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceBehavior.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/geofence/experiments/ExperimentalGeofenceBehavior;", "Lcom/amazon/rabbit/android/geofence/experiments/GeofenceBehavior;", "experimentId", "", "getExperimentId", "()Ljava/lang/String;", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ExperimentalGeofenceBehavior extends GeofenceBehavior {

    /* JADX INFO: compiled from: GeofenceBehavior.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static GeofenceBlockType getGeofenceBlockType(ExperimentalGeofenceBehavior experimentalGeofenceBehavior, float f2, float f3, GeocodeModel geocodeModel) {
            return ExperimentalGeofenceBehavior.super.getGeofenceBlockType(f2, f3, geocodeModel);
        }

        @Deprecated
        public static GeofenceBlockType getGeofenceBlockType(ExperimentalGeofenceBehavior experimentalGeofenceBehavior, GeofenceCorrectionInputData geofenceCorrectionInputData) {
            Intrinsics.checkNotNullParameter(geofenceCorrectionInputData, "geofenceCorrectionInputData");
            return ExperimentalGeofenceBehavior.super.getGeofenceBlockType(geofenceCorrectionInputData);
        }

        @Deprecated
        public static boolean isEligibleForPolygonGeofencing(ExperimentalGeofenceBehavior experimentalGeofenceBehavior, GeofenceBlockType blockType) {
            Intrinsics.checkNotNullParameter(blockType, "blockType");
            return ExperimentalGeofenceBehavior.super.isEligibleForPolygonGeofencing(blockType);
        }
    }

    String getExperimentId();
}
