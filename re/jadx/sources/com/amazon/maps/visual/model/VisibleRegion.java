package com.amazon.maps.visual.model;

import com.amazon.location.model.geofence.LatLng;
import com.amazon.location.model.geofence.LatLngBounds;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.protobuf.MessageSchema$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisibleRegion.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/amazon/maps/visual/model/VisibleRegion;", "", "topLeft", "Lcom/amazon/location/model/geofence/LatLng;", "topRight", "bottomLeft", "bottomRight", "latLngBounds", "Lcom/amazon/location/model/geofence/LatLngBounds;", "<init>", "(Lcom/amazon/location/model/geofence/LatLng;Lcom/amazon/location/model/geofence/LatLng;Lcom/amazon/location/model/geofence/LatLng;Lcom/amazon/location/model/geofence/LatLng;Lcom/amazon/location/model/geofence/LatLngBounds;)V", "getTopLeft", "()Lcom/amazon/location/model/geofence/LatLng;", "getTopRight", "getBottomLeft", "getBottomRight", "getLatLngBounds", "()Lcom/amazon/location/model/geofence/LatLngBounds;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VisibleRegion {
    private final LatLng bottomLeft;
    private final LatLng bottomRight;
    private final LatLngBounds latLngBounds;
    private final LatLng topLeft;
    private final LatLng topRight;

    public VisibleRegion(LatLng topLeft, LatLng topRight, LatLng bottomLeft, LatLng bottomRight, LatLngBounds latLngBounds) {
        Intrinsics.checkNotNullParameter(topLeft, "topLeft");
        Intrinsics.checkNotNullParameter(topRight, "topRight");
        Intrinsics.checkNotNullParameter(bottomLeft, "bottomLeft");
        Intrinsics.checkNotNullParameter(bottomRight, "bottomRight");
        Intrinsics.checkNotNullParameter(latLngBounds, "latLngBounds");
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
        this.latLngBounds = latLngBounds;
    }

    public static /* synthetic */ VisibleRegion copy$default(VisibleRegion visibleRegion, LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            latLng = visibleRegion.topLeft;
        }
        if ((i2 & 2) != 0) {
            latLng2 = visibleRegion.topRight;
        }
        if ((i2 & 4) != 0) {
            latLng3 = visibleRegion.bottomLeft;
        }
        if ((i2 & 8) != 0) {
            latLng4 = visibleRegion.bottomRight;
        }
        if ((i2 & 16) != 0) {
            latLngBounds = visibleRegion.latLngBounds;
        }
        LatLngBounds latLngBounds2 = latLngBounds;
        LatLng latLng5 = latLng3;
        return visibleRegion.copy(latLng, latLng2, latLng5, latLng4, latLngBounds2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LatLng getTopLeft() {
        return this.topLeft;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LatLng getTopRight() {
        return this.topRight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LatLng getBottomLeft() {
        return this.bottomLeft;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LatLng getBottomRight() {
        return this.bottomRight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LatLngBounds getLatLngBounds() {
        return this.latLngBounds;
    }

    public final VisibleRegion copy(LatLng topLeft, LatLng topRight, LatLng bottomLeft, LatLng bottomRight, LatLngBounds latLngBounds) {
        Intrinsics.checkNotNullParameter(topLeft, "topLeft");
        Intrinsics.checkNotNullParameter(topRight, "topRight");
        Intrinsics.checkNotNullParameter(bottomLeft, "bottomLeft");
        Intrinsics.checkNotNullParameter(bottomRight, "bottomRight");
        Intrinsics.checkNotNullParameter(latLngBounds, "latLngBounds");
        return new VisibleRegion(topLeft, topRight, bottomLeft, bottomRight, latLngBounds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisibleRegion)) {
            return false;
        }
        VisibleRegion visibleRegion = (VisibleRegion) other;
        return Intrinsics.areEqual(this.topLeft, visibleRegion.topLeft) && Intrinsics.areEqual(this.topRight, visibleRegion.topRight) && Intrinsics.areEqual(this.bottomLeft, visibleRegion.bottomLeft) && Intrinsics.areEqual(this.bottomRight, visibleRegion.bottomRight) && Intrinsics.areEqual(this.latLngBounds, visibleRegion.latLngBounds);
    }

    public final LatLng getBottomLeft() {
        return this.bottomLeft;
    }

    public final LatLng getBottomRight() {
        return this.bottomRight;
    }

    public final LatLngBounds getLatLngBounds() {
        return this.latLngBounds;
    }

    public final LatLng getTopLeft() {
        return this.topLeft;
    }

    public final LatLng getTopRight() {
        return this.topRight;
    }

    public int hashCode() {
        return this.latLngBounds.hashCode() + MessageSchema$$ExternalSyntheticOutline0.m(this.bottomRight, MessageSchema$$ExternalSyntheticOutline0.m(this.bottomLeft, MessageSchema$$ExternalSyntheticOutline0.m(this.topRight, this.topLeft.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        return "VisibleRegion(topLeft=" + this.topLeft + ", topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", bottomRight=" + this.bottomRight + ", latLngBounds=" + this.latLngBounds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
