package com.amazon.rabbit.android.geofence.experiments;

import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.adaptiveguardrails.context.GeofenceHardblockGuardrailContext;
import com.amazon.rabbit.android.geofence.statemachineutil.GeocodeModel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceCorrectionInputData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/geofence/experiments/GeofenceCorrectionInputDataV1;", "Lcom/amazon/rabbit/android/geofence/experiments/GeofenceCorrectionInputData;", GeofenceHardblockGuardrailContext.DISTANCE_TO_CENTER, "", "locationAccuracy", "geocode", "Lcom/amazon/rabbit/android/geofence/statemachineutil/GeocodeModel;", "<init>", "(FFLcom/amazon/rabbit/android/geofence/statemachineutil/GeocodeModel;)V", "getDistanceToCenter", "()F", "getLocationAccuracy", "getGeocode", "()Lcom/amazon/rabbit/android/geofence/statemachineutil/GeocodeModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceCorrectionInputDataV1 extends GeofenceCorrectionInputData {
    private final float distanceToCenter;
    private final GeocodeModel geocode;
    private final float locationAccuracy;

    public GeofenceCorrectionInputDataV1(float f2, float f3, GeocodeModel geocodeModel) {
        super(null);
        this.distanceToCenter = f2;
        this.locationAccuracy = f3;
        this.geocode = geocodeModel;
    }

    public static /* synthetic */ GeofenceCorrectionInputDataV1 copy$default(GeofenceCorrectionInputDataV1 geofenceCorrectionInputDataV1, float f2, float f3, GeocodeModel geocodeModel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = geofenceCorrectionInputDataV1.distanceToCenter;
        }
        if ((i2 & 2) != 0) {
            f3 = geofenceCorrectionInputDataV1.locationAccuracy;
        }
        if ((i2 & 4) != 0) {
            geocodeModel = geofenceCorrectionInputDataV1.geocode;
        }
        return geofenceCorrectionInputDataV1.copy(f2, f3, geocodeModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getDistanceToCenter() {
        return this.distanceToCenter;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getLocationAccuracy() {
        return this.locationAccuracy;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GeocodeModel getGeocode() {
        return this.geocode;
    }

    public final GeofenceCorrectionInputDataV1 copy(float distanceToCenter, float locationAccuracy, GeocodeModel geocode) {
        return new GeofenceCorrectionInputDataV1(distanceToCenter, locationAccuracy, geocode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceCorrectionInputDataV1)) {
            return false;
        }
        GeofenceCorrectionInputDataV1 geofenceCorrectionInputDataV1 = (GeofenceCorrectionInputDataV1) other;
        return Float.compare(this.distanceToCenter, geofenceCorrectionInputDataV1.distanceToCenter) == 0 && Float.compare(this.locationAccuracy, geofenceCorrectionInputDataV1.locationAccuracy) == 0 && Intrinsics.areEqual(this.geocode, geofenceCorrectionInputDataV1.geocode);
    }

    @Override // com.amazon.rabbit.android.geofence.experiments.GeofenceCorrectionInputData
    public float getDistanceToCenter() {
        return this.distanceToCenter;
    }

    @Override // com.amazon.rabbit.android.geofence.experiments.GeofenceCorrectionInputData
    public GeocodeModel getGeocode() {
        return this.geocode;
    }

    @Override // com.amazon.rabbit.android.geofence.experiments.GeofenceCorrectionInputData
    public float getLocationAccuracy() {
        return this.locationAccuracy;
    }

    public int hashCode() {
        int iM = MetricSchema$$ExternalSyntheticOutline1.m(this.locationAccuracy, Float.hashCode(this.distanceToCenter) * 31, 31);
        GeocodeModel geocodeModel = this.geocode;
        return iM + (geocodeModel == null ? 0 : geocodeModel.hashCode());
    }

    public String toString() {
        float f2 = this.distanceToCenter;
        float f3 = this.locationAccuracy;
        GeocodeModel geocodeModel = this.geocode;
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("GeofenceCorrectionInputDataV1(distanceToCenter=", f2, ", locationAccuracy=", f3, ", geocode=");
        sbM.append(geocodeModel);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
