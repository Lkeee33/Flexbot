package com.amazon.rabbitjj.map;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.geometry.LatLng;

/* JADX INFO: compiled from: MapboxSnapshotConfig.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbitjj/map/MapCameraFrame;", "", "centerPoint", "Lorg/maplibre/android/geometry/LatLng;", "zoomLevel", "", "<init>", "(Lorg/maplibre/android/geometry/LatLng;D)V", "getCenterPoint", "()Lorg/maplibre/android/geometry/LatLng;", "getZoomLevel", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapCameraFrame {
    private final LatLng centerPoint;
    private final double zoomLevel;

    public MapCameraFrame(LatLng centerPoint, double d2) {
        Intrinsics.checkNotNullParameter(centerPoint, "centerPoint");
        this.centerPoint = centerPoint;
        this.zoomLevel = d2;
    }

    public static /* synthetic */ MapCameraFrame copy$default(MapCameraFrame mapCameraFrame, LatLng latLng, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            latLng = mapCameraFrame.centerPoint;
        }
        if ((i2 & 2) != 0) {
            d2 = mapCameraFrame.zoomLevel;
        }
        return mapCameraFrame.copy(latLng, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LatLng getCenterPoint() {
        return this.centerPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getZoomLevel() {
        return this.zoomLevel;
    }

    public final MapCameraFrame copy(LatLng centerPoint, double zoomLevel) {
        Intrinsics.checkNotNullParameter(centerPoint, "centerPoint");
        return new MapCameraFrame(centerPoint, zoomLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapCameraFrame)) {
            return false;
        }
        MapCameraFrame mapCameraFrame = (MapCameraFrame) other;
        return Intrinsics.areEqual(this.centerPoint, mapCameraFrame.centerPoint) && Double.compare(this.zoomLevel, mapCameraFrame.zoomLevel) == 0;
    }

    public final LatLng getCenterPoint() {
        return this.centerPoint;
    }

    public final double getZoomLevel() {
        return this.zoomLevel;
    }

    public int hashCode() {
        return Double.hashCode(this.zoomLevel) + (this.centerPoint.hashCode() * 31);
    }

    public String toString() {
        return "MapCameraFrame(centerPoint=" + this.centerPoint + ", zoomLevel=" + this.zoomLevel + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
