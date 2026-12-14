package com.amazon.geospatial.necto;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/geospatial/necto/NectoGeofence;", "", "polygon", "", "circle", "Lcom/amazon/geospatial/necto/NectoCircleGeofence;", "<init>", "(Ljava/lang/String;Lcom/amazon/geospatial/necto/NectoCircleGeofence;)V", "getPolygon", "()Ljava/lang/String;", "getCircle", "()Lcom/amazon/geospatial/necto/NectoCircleGeofence;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NectoGeofence {
    private final NectoCircleGeofence circle;
    private final String polygon;

    public NectoGeofence(String str, NectoCircleGeofence nectoCircleGeofence) {
        this.polygon = str;
        this.circle = nectoCircleGeofence;
    }

    public static /* synthetic */ NectoGeofence copy$default(NectoGeofence nectoGeofence, String str, NectoCircleGeofence nectoCircleGeofence, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nectoGeofence.polygon;
        }
        if ((i2 & 2) != 0) {
            nectoCircleGeofence = nectoGeofence.circle;
        }
        return nectoGeofence.copy(str, nectoCircleGeofence);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPolygon() {
        return this.polygon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NectoCircleGeofence getCircle() {
        return this.circle;
    }

    public final NectoGeofence copy(String polygon, NectoCircleGeofence circle) {
        return new NectoGeofence(polygon, circle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NectoGeofence)) {
            return false;
        }
        NectoGeofence nectoGeofence = (NectoGeofence) other;
        return Intrinsics.areEqual(this.polygon, nectoGeofence.polygon) && Intrinsics.areEqual(this.circle, nectoGeofence.circle);
    }

    public final NectoCircleGeofence getCircle() {
        return this.circle;
    }

    public final String getPolygon() {
        return this.polygon;
    }

    public int hashCode() {
        String str = this.polygon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        NectoCircleGeofence nectoCircleGeofence = this.circle;
        return iHashCode + (nectoCircleGeofence != null ? nectoCircleGeofence.hashCode() : 0);
    }

    public String toString() {
        return "NectoGeofence(polygon=" + this.polygon + ", circle=" + this.circle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
