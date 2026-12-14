package com.amazon.rabbit.android.geofence.experiments;

import com.amazon.rabbit.android.adaptiveguardrails.context.GeofenceHardblockGuardrailContext;
import com.amazon.rabbit.android.geofence.statemachineutil.GeocodeModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceBehavior.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\"\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\"\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0013H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/geofence/experiments/GeofenceBehavior;", "", "shouldShowGeofenceActivity", "", "getShouldShowGeofenceActivity", "()Z", "applicableWorkflowType", "Lcom/amazon/rabbit/android/geofence/experiments/GeofenceWorkflowType;", "getApplicableWorkflowType", "()Lcom/amazon/rabbit/android/geofence/experiments/GeofenceWorkflowType;", "setApplicableWorkflowType", "(Lcom/amazon/rabbit/android/geofence/experiments/GeofenceWorkflowType;)V", "isGeofenceCorrectionAllowed", GeofenceHardblockGuardrailContext.DISTANCE_TO_CENTER, "", "locationAccuracy", "geocode", "Lcom/amazon/rabbit/android/geofence/statemachineutil/GeocodeModel;", "getGeofenceBlockType", "Lcom/amazon/rabbit/android/geofence/experiments/GeofenceBlockType;", "geofenceCorrectionInputData", "Lcom/amazon/rabbit/android/geofence/experiments/GeofenceCorrectionInputData;", "isEligibleForGeofencing", "isEligibleForPolygonGeofencing", "blockType", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeofenceBehavior {

    /* JADX INFO: compiled from: GeofenceBehavior.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static GeofenceBlockType getGeofenceBlockType(GeofenceBehavior geofenceBehavior, float f2, float f3, GeocodeModel geocodeModel) {
            return GeofenceBehavior.super.getGeofenceBlockType(f2, f3, geocodeModel);
        }

        @Deprecated
        public static GeofenceBlockType getGeofenceBlockType(GeofenceBehavior geofenceBehavior, GeofenceCorrectionInputData geofenceCorrectionInputData) {
            Intrinsics.checkNotNullParameter(geofenceCorrectionInputData, "geofenceCorrectionInputData");
            return GeofenceBehavior.super.getGeofenceBlockType(geofenceCorrectionInputData);
        }

        @Deprecated
        public static boolean isEligibleForPolygonGeofencing(GeofenceBehavior geofenceBehavior, GeofenceBlockType blockType) {
            Intrinsics.checkNotNullParameter(blockType, "blockType");
            return GeofenceBehavior.super.isEligibleForPolygonGeofencing(blockType);
        }
    }

    GeofenceWorkflowType getApplicableWorkflowType();

    default GeofenceBlockType getGeofenceBlockType(float distanceToCenter, float locationAccuracy, GeocodeModel geocode) {
        return isGeofenceCorrectionAllowed(distanceToCenter, locationAccuracy, geocode) ? GeofenceBlockType.SOFTBLOCK : GeofenceBlockType.HARDBLOCK;
    }

    default GeofenceBlockType getGeofenceBlockType(GeofenceCorrectionInputData geofenceCorrectionInputData) {
        Intrinsics.checkNotNullParameter(geofenceCorrectionInputData, "geofenceCorrectionInputData");
        return getGeofenceBlockType(geofenceCorrectionInputData.getDistanceToCenter(), geofenceCorrectionInputData.getLocationAccuracy(), geofenceCorrectionInputData.getGeocode());
    }

    boolean getShouldShowGeofenceActivity();

    boolean isEligibleForGeofencing(GeocodeModel geocode);

    default boolean isEligibleForPolygonGeofencing(GeofenceBlockType blockType) {
        Intrinsics.checkNotNullParameter(blockType, "blockType");
        return false;
    }

    boolean isGeofenceCorrectionAllowed(float distanceToCenter, float locationAccuracy, GeocodeModel geocode);

    void setApplicableWorkflowType(GeofenceWorkflowType geofenceWorkflowType);
}
