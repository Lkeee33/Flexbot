package com.amazon.location.model.geofence;

import android.os.Parcelable;
import com.amazon.location.model.Location;
import com.amazon.location.model.geofence.region.GeometricRegionShape;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Geofence.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0&R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R(\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010!R\u001a\u0010\"\u001a\u00020 X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010!\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/amazon/location/model/geofence/Geofence;", "Landroid/os/Parcelable;", "<init>", "()V", "addressId", "", "getAddressId", "()Ljava/lang/String;", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "getPlaceId", "geocode", "Lcom/amazon/location/model/geofence/LatLng;", "getGeocode", "()Lcom/amazon/location/model/geofence/LatLng;", "type", "Lcom/amazon/location/model/geofence/GeofenceType;", "getType", "()Lcom/amazon/location/model/geofence/GeofenceType;", "shape", "Lcom/amazon/location/model/geofence/region/GeometricRegionShape;", "getShape", "()Lcom/amazon/location/model/geofence/region/GeometricRegionShape;", "regionShape", "getRegionShape$LocationAndroidModel_release", "value", "Lcom/amazon/location/model/Location;", "lastCheckedLocation", "getLastCheckedLocation", "()Lcom/amazon/location/model/Location;", "setLastCheckedLocation", "(Lcom/amazon/location/model/Location;)V", "isActive", "", "()Z", "isDisabled", "setDisabled", "(Z)V", "getBoundingBox", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class Geofence implements Parcelable {
    private boolean isDisabled;
    private Location lastCheckedLocation;
    private final String placeId;

    public abstract String getAddressId();

    public final List<LatLng> getBoundingBox() {
        return getShape().getBoundingBox();
    }

    public final LatLng getGeocode() {
        GeometricRegionShape shape = getShape();
        if (shape instanceof GeometricRegionShape.Circle) {
            return ((GeometricRegionShape.Circle) shape).getCenter();
        }
        if (shape instanceof GeometricRegionShape.Polygon) {
            return ((GeometricRegionShape.Polygon) shape).getGeocode();
        }
        throw new NoWhenBranchMatchedException();
    }

    public Location getLastCheckedLocation() {
        return this.lastCheckedLocation;
    }

    public String getPlaceId() {
        return this.placeId;
    }

    public final GeometricRegionShape getRegionShape$LocationAndroidModel_release() {
        return getShape();
    }

    public abstract GeometricRegionShape getShape();

    public abstract GeofenceType getType();

    public boolean isActive() {
        return getLastCheckedLocation() != null;
    }

    /* JADX INFO: renamed from: isDisabled, reason: from getter */
    public boolean getIsDisabled() {
        return this.isDisabled;
    }

    public void setDisabled(boolean z2) {
        this.isDisabled = z2;
    }

    public void setLastCheckedLocation(Location location) {
        setDisabled(location == null);
        this.lastCheckedLocation = location;
    }
}
