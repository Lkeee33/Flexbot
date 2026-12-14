package com.amazon.kirchhoff.core;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorDataTypes.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/amazon/kirchhoff/core/GnssSatelliteInfo;", "", "svid", "", "constellationType", "azimuthDegrees", "", "elevationDegrees", "<init>", "(IIFF)V", "getSvid", "()I", "getConstellationType", "getAzimuthDegrees", "()F", "getElevationDegrees", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GnssSatelliteInfo {
    private final float azimuthDegrees;
    private final int constellationType;
    private final float elevationDegrees;
    private final int svid;

    public GnssSatelliteInfo(int i2, int i3, float f2, float f3) {
        this.svid = i2;
        this.constellationType = i3;
        this.azimuthDegrees = f2;
        this.elevationDegrees = f3;
    }

    public static /* synthetic */ GnssSatelliteInfo copy$default(GnssSatelliteInfo gnssSatelliteInfo, int i2, int i3, float f2, float f3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = gnssSatelliteInfo.svid;
        }
        if ((i4 & 2) != 0) {
            i3 = gnssSatelliteInfo.constellationType;
        }
        if ((i4 & 4) != 0) {
            f2 = gnssSatelliteInfo.azimuthDegrees;
        }
        if ((i4 & 8) != 0) {
            f3 = gnssSatelliteInfo.elevationDegrees;
        }
        return gnssSatelliteInfo.copy(i2, i3, f2, f3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSvid() {
        return this.svid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getConstellationType() {
        return this.constellationType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getAzimuthDegrees() {
        return this.azimuthDegrees;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getElevationDegrees() {
        return this.elevationDegrees;
    }

    public final GnssSatelliteInfo copy(int svid, int constellationType, float azimuthDegrees, float elevationDegrees) {
        return new GnssSatelliteInfo(svid, constellationType, azimuthDegrees, elevationDegrees);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GnssSatelliteInfo)) {
            return false;
        }
        GnssSatelliteInfo gnssSatelliteInfo = (GnssSatelliteInfo) other;
        return this.svid == gnssSatelliteInfo.svid && this.constellationType == gnssSatelliteInfo.constellationType && Float.compare(this.azimuthDegrees, gnssSatelliteInfo.azimuthDegrees) == 0 && Float.compare(this.elevationDegrees, gnssSatelliteInfo.elevationDegrees) == 0;
    }

    public final float getAzimuthDegrees() {
        return this.azimuthDegrees;
    }

    public final int getConstellationType() {
        return this.constellationType;
    }

    public final float getElevationDegrees() {
        return this.elevationDegrees;
    }

    public final int getSvid() {
        return this.svid;
    }

    public int hashCode() {
        return Float.hashCode(this.elevationDegrees) + MetricSchema$$ExternalSyntheticOutline1.m(this.azimuthDegrees, F$$ExternalSyntheticOutline0.m(this.constellationType, Integer.hashCode(this.svid) * 31, 31), 31);
    }

    public String toString() {
        int i2 = this.svid;
        int i3 = this.constellationType;
        float f2 = this.azimuthDegrees;
        float f3 = this.elevationDegrees;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("GnssSatelliteInfo(svid=", i2, ", constellationType=", i3, ", azimuthDegrees=");
        sbM.append(f2);
        sbM.append(", elevationDegrees=");
        sbM.append(f3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
