package com.amazon.nav.contextpoints;

import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextualPoint.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/nav/contextpoints/ContextualPoint;", "", "location", "Lcom/amazon/location/model/geofence/LatLng;", "type", "Lcom/amazon/nav/contextpoints/ContextualPointType;", "<init>", "(Lcom/amazon/location/model/geofence/LatLng;Lcom/amazon/nav/contextpoints/ContextualPointType;)V", "getLocation", "()Lcom/amazon/location/model/geofence/LatLng;", "getType", "()Lcom/amazon/nav/contextpoints/ContextualPointType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContextualPoint {
    private final LatLng location;
    private final ContextualPointType type;

    public ContextualPoint(LatLng location, ContextualPointType type) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(type, "type");
        this.location = location;
        this.type = type;
    }

    public static /* synthetic */ ContextualPoint copy$default(ContextualPoint contextualPoint, LatLng latLng, ContextualPointType contextualPointType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            latLng = contextualPoint.location;
        }
        if ((i2 & 2) != 0) {
            contextualPointType = contextualPoint.type;
        }
        return contextualPoint.copy(latLng, contextualPointType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LatLng getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContextualPointType getType() {
        return this.type;
    }

    public final ContextualPoint copy(LatLng location, ContextualPointType type) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(type, "type");
        return new ContextualPoint(location, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextualPoint)) {
            return false;
        }
        ContextualPoint contextualPoint = (ContextualPoint) other;
        return Intrinsics.areEqual(this.location, contextualPoint.location) && Intrinsics.areEqual(this.type, contextualPoint.type);
    }

    public final LatLng getLocation() {
        return this.location;
    }

    public final ContextualPointType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.location.hashCode() * 31);
    }

    public String toString() {
        return "ContextualPoint(location=" + this.location + ", type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
