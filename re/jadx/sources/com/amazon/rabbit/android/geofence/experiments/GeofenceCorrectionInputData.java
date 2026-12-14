package com.amazon.rabbit.android.geofence.experiments;

import com.amazon.rabbit.android.adaptiveguardrails.context.GeofenceHardblockGuardrailContext;
import com.amazon.rabbit.android.geofence.statemachineutil.GeocodeModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GeofenceCorrectionInputData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/geofence/experiments/GeofenceCorrectionInputData;", "", "<init>", "()V", GeofenceHardblockGuardrailContext.DISTANCE_TO_CENTER, "", "getDistanceToCenter", "()F", "locationAccuracy", "getLocationAccuracy", "geocode", "Lcom/amazon/rabbit/android/geofence/statemachineutil/GeocodeModel;", "getGeocode", "()Lcom/amazon/rabbit/android/geofence/statemachineutil/GeocodeModel;", "Lcom/amazon/rabbit/android/geofence/experiments/GeofenceCorrectionInputDataV1;", "Lcom/amazon/rabbit/android/geofence/experiments/GeofenceCorrectionInputDataV2;", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GeofenceCorrectionInputData {
    private GeofenceCorrectionInputData() {
    }

    public /* synthetic */ GeofenceCorrectionInputData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract float getDistanceToCenter();

    public abstract GeocodeModel getGeocode();

    public abstract float getLocationAccuracy();
}
