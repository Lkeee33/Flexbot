package com.amazon.location.model.geofence;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LatLngBounds.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u0003J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006!"}, d2 = {"Lcom/amazon/location/model/geofence/LatLngBounds;", "Landroid/os/Parcelable;", "southwest", "Lcom/amazon/location/model/geofence/LatLng;", "northeast", "<init>", "(Lcom/amazon/location/model/geofence/LatLng;Lcom/amazon/location/model/geofence/LatLng;)V", "getSouthwest", "()Lcom/amazon/location/model/geofence/LatLng;", "getNortheast", "contains", "", "location", "getCenter", "including", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Builder", "Companion", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LatLngBounds implements Parcelable {
    private static final double FULL_CIRCLE = 360.0d;
    private static final double HALF_CIRCLE = 180.0d;
    private final LatLng northeast;
    private final LatLng southwest;
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new Creator();

    /* JADX INFO: compiled from: LatLngBounds.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u0014\u0010\t\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ\u0006\u0010\f\u001a\u00020\rR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/location/model/geofence/LatLngBounds$Builder;", "", "<init>", "()V", "southwest", "Lcom/amazon/location/model/geofence/LatLng;", "northeast", "include", "location", "includes", "locations", "", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/location/model/geofence/LatLngBounds;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private LatLng northeast;
        private LatLng southwest;

        public final LatLngBounds build() {
            if (this.southwest == null) {
                throw new IllegalStateException("southwest LatLng is null");
            }
            if (this.northeast == null) {
                throw new IllegalStateException("northeast LatLng is null");
            }
            LatLng latLng = this.southwest;
            Intrinsics.checkNotNull(latLng);
            LatLng latLng2 = this.northeast;
            Intrinsics.checkNotNull(latLng2);
            return new LatLngBounds(latLng, latLng2);
        }

        public final Builder include(LatLng location) {
            Intrinsics.checkNotNullParameter(location, "location");
            LatLng latLng = this.southwest;
            if (latLng == null || this.northeast == null) {
                this.southwest = location;
                this.northeast = location;
                return this;
            }
            Intrinsics.checkNotNull(latLng);
            double dMin = Math.min(latLng.getLatitude(), location.getLatitude());
            LatLng latLng2 = this.southwest;
            Intrinsics.checkNotNull(latLng2);
            double dMin2 = Math.min(latLng2.getLongitude(), location.getLongitude());
            LatLng latLng3 = this.northeast;
            Intrinsics.checkNotNull(latLng3);
            double dMax = Math.max(latLng3.getLatitude(), location.getLatitude());
            LatLng latLng4 = this.northeast;
            Intrinsics.checkNotNull(latLng4);
            double dMax2 = Math.max(latLng4.getLongitude(), location.getLongitude());
            this.southwest = new LatLng(dMin, dMin2);
            this.northeast = new LatLng(dMax, dMax2);
            return this;
        }

        public final Builder includes(List<LatLng> locations) {
            Intrinsics.checkNotNullParameter(locations, "locations");
            Iterator<T> it = locations.iterator();
            while (it.hasNext()) {
                include((LatLng) it.next());
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: LatLngBounds.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LatLngBounds> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LatLngBounds createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            return new LatLngBounds(creator.createFromParcel(parcel), creator.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LatLngBounds[] newArray(int i2) {
            return new LatLngBounds[i2];
        }
    }

    public LatLngBounds(LatLng southwest, LatLng northeast) {
        Intrinsics.checkNotNullParameter(southwest, "southwest");
        Intrinsics.checkNotNullParameter(northeast, "northeast");
        this.southwest = southwest;
        this.northeast = northeast;
    }

    public static /* synthetic */ LatLngBounds copy$default(LatLngBounds latLngBounds, LatLng latLng, LatLng latLng2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            latLng = latLngBounds.southwest;
        }
        if ((i2 & 2) != 0) {
            latLng2 = latLngBounds.northeast;
        }
        return latLngBounds.copy(latLng, latLng2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LatLng getSouthwest() {
        return this.southwest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LatLng getNortheast() {
        return this.northeast;
    }

    public final boolean contains(LatLng location) {
        Intrinsics.checkNotNullParameter(location, "location");
        double latitude = this.southwest.getLatitude();
        double latitude2 = this.northeast.getLatitude();
        double latitude3 = location.getLatitude();
        if (latitude > latitude3 || latitude3 > latitude2) {
            return false;
        }
        double longitude = this.southwest.getLongitude();
        double longitude2 = this.northeast.getLongitude();
        double longitude3 = location.getLongitude();
        return longitude <= longitude3 && longitude3 <= longitude2;
    }

    public final LatLngBounds copy(LatLng southwest, LatLng northeast) {
        Intrinsics.checkNotNullParameter(southwest, "southwest");
        Intrinsics.checkNotNullParameter(northeast, "northeast");
        return new LatLngBounds(southwest, northeast);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) other;
        return Intrinsics.areEqual(this.southwest, latLngBounds.southwest) && Intrinsics.areEqual(this.northeast, latLngBounds.northeast);
    }

    public final LatLng getCenter() {
        double latitude = (this.southwest.getLatitude() + this.northeast.getLatitude()) / 2.0d;
        double longitude = (this.southwest.getLongitude() + this.northeast.getLongitude()) / 2.0d;
        if (this.northeast.getLongitude() < this.southwest.getLongitude()) {
            longitude += 180.0d;
            if (longitude > 180.0d) {
                longitude -= 360.0d;
            }
        }
        return new LatLng(latitude, longitude);
    }

    public final LatLng getNortheast() {
        return this.northeast;
    }

    public final LatLng getSouthwest() {
        return this.southwest;
    }

    public int hashCode() {
        return this.northeast.hashCode() + (this.southwest.hashCode() * 31);
    }

    public final LatLngBounds including(LatLng location) {
        Intrinsics.checkNotNullParameter(location, "location");
        return new Builder().include(this.southwest).include(this.northeast).include(location).build();
    }

    public String toString() {
        return "LatLngBounds(southwest=" + this.southwest + ", northeast=" + this.northeast + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.southwest.writeToParcel(dest, flags);
        this.northeast.writeToParcel(dest, flags);
    }
}
