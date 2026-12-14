package com.amazon.geo.routingv2.ui.camera;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigationCameraZoomTilt.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/geo/routingv2/ui/camera/NavigationCameraZoomTilt;", "", "zoom", "", "tilt", "<init>", "(DD)V", "getZoom", "()D", "getTilt", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigationCameraZoomTilt {
    private final double tilt;
    private final double zoom;

    public NavigationCameraZoomTilt(double d2, double d3) {
        this.zoom = d2;
        this.tilt = d3;
    }

    public static /* synthetic */ NavigationCameraZoomTilt copy$default(NavigationCameraZoomTilt navigationCameraZoomTilt, double d2, double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = navigationCameraZoomTilt.zoom;
        }
        if ((i2 & 2) != 0) {
            d3 = navigationCameraZoomTilt.tilt;
        }
        return navigationCameraZoomTilt.copy(d2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getZoom() {
        return this.zoom;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getTilt() {
        return this.tilt;
    }

    public final NavigationCameraZoomTilt copy(double zoom, double tilt) {
        return new NavigationCameraZoomTilt(zoom, tilt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationCameraZoomTilt)) {
            return false;
        }
        NavigationCameraZoomTilt navigationCameraZoomTilt = (NavigationCameraZoomTilt) other;
        return Double.compare(this.zoom, navigationCameraZoomTilt.zoom) == 0 && Double.compare(this.tilt, navigationCameraZoomTilt.tilt) == 0;
    }

    public final double getTilt() {
        return this.tilt;
    }

    public final double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return Double.hashCode(this.tilt) + (Double.hashCode(this.zoom) * 31);
    }

    public String toString() {
        double d2 = this.zoom;
        return zzbe$$ExternalSyntheticOutline0.m(BackStackRecord$$ExternalSyntheticOutline0.m(d2, "NavigationCameraZoomTilt(zoom=", ", tilt="), this.tilt, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
