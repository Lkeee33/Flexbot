package com.amazon.location.interfaces.geofence;

import com.amazon.location.model.Distance;
import com.amazon.location.model.geofence.Geofence;
import com.amazon.location.model.geofence.GeofenceStatusDescriptor;
import com.amazon.rabbit.android.adaptiveguardrails.context.GeofenceHardblockGuardrailContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofenceState.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0012\u0010\u0013\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Lcom/amazon/location/interfaces/geofence/GeofenceState;", "", "isInside", "", "()Z", "geofenceStatusDescriptor", "Lcom/amazon/location/model/geofence/GeofenceStatusDescriptor;", "getGeofenceStatusDescriptor", "()Lcom/amazon/location/model/geofence/GeofenceStatusDescriptor;", "geofence", "Lcom/amazon/location/model/geofence/Geofence;", "getGeofence", "()Lcom/amazon/location/model/geofence/Geofence;", "distanceToBoundary", "Lcom/amazon/location/model/Distance;", "getDistanceToBoundary", "()Lcom/amazon/location/model/Distance;", GeofenceHardblockGuardrailContext.DISTANCE_TO_CENTER, "getDistanceToCenter", "distanceToGeocode", "getDistanceToGeocode", "locationAccuracy", "", "getLocationAccuracy", "()Ljava/lang/Float;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeofenceState {
    Distance getDistanceToBoundary();

    Distance getDistanceToCenter();

    Distance getDistanceToGeocode();

    Geofence getGeofence();

    GeofenceStatusDescriptor getGeofenceStatusDescriptor();

    Float getLocationAccuracy();

    boolean isInside();
}
