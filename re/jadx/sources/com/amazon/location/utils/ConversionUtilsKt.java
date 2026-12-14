package com.amazon.location.utils;

import android.location.Location;
import com.amazon.geo.client.navigation.Coordinate;
import com.amazon.geo.client.navigation.GPSLocation;
import com.amazon.geospatial.styles.Stylesheet;
import com.amazon.location.model.geofence.LatLng;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversionUtils.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0006\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0004\u001a\n\u0010\u0007\u001a\u00020\u0002*\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0002*\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0004¨\u0006\b"}, d2 = {"toLocation", "Landroid/location/Location;", "Lcom/amazon/geo/client/navigation/GPSLocation;", "toLatLng", "Lcom/amazon/location/model/geofence/LatLng;", "toCoordinate", "Lcom/amazon/geo/client/navigation/Coordinate;", "toGPSLocation", "LocationAndroidSDK_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ConversionUtilsKt {
    public static final Coordinate toCoordinate(GPSLocation gPSLocation) {
        Intrinsics.checkNotNullParameter(gPSLocation, "<this>");
        return new Coordinate(gPSLocation.getLongitude(), gPSLocation.getLatitude());
    }

    public static final Coordinate toCoordinate(LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "<this>");
        return new Coordinate(latLng.getLongitude(), latLng.getLatitude());
    }

    public static final GPSLocation toGPSLocation(Location location) {
        Intrinsics.checkNotNullParameter(location, "<this>");
        return ConversionUtils.INSTANCE.toECGPSLocation(location);
    }

    public static final GPSLocation toGPSLocation(LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "<this>");
        return new GPSLocation(latLng.getLongitude(), latLng.getLatitude(), 0.0f, new Date(), 0.0f, 0.0f, null, null, null, null, null, null);
    }

    public static final LatLng toLatLng(Coordinate coordinate) {
        Intrinsics.checkNotNullParameter(coordinate, "<this>");
        return new LatLng(coordinate.getLatitude(), coordinate.getLongitude());
    }

    public static final LatLng toLatLng(GPSLocation gPSLocation) {
        Intrinsics.checkNotNullParameter(gPSLocation, "<this>");
        return new LatLng(gPSLocation.getLatitude(), gPSLocation.getLongitude());
    }

    public static final Location toLocation(GPSLocation gPSLocation) {
        Intrinsics.checkNotNullParameter(gPSLocation, "<this>");
        return ConversionUtils.INSTANCE.toAndroidLocation(gPSLocation);
    }

    public static final Location toLocation(LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "<this>");
        Location location = new Location(Stylesheet.AMZN);
        location.setLongitude(latLng.getLongitude());
        location.setLatitude(latLng.getLatitude());
        return location;
    }
}
