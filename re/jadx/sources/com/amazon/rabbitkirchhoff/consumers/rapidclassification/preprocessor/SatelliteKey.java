package com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor;

import a.F$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: RAPIDGnssPreprocessor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/SatelliteKey;", "", "constellationType", "", "svid", "isNewFreq", "", "<init>", "(IIZ)V", "getConstellationType", "()I", "getSvid", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class SatelliteKey {
    private final int constellationType;
    private final boolean isNewFreq;
    private final int svid;

    public SatelliteKey(int i2, int i3, boolean z2) {
        this.constellationType = i2;
        this.svid = i3;
        this.isNewFreq = z2;
    }

    public static /* synthetic */ SatelliteKey copy$default(SatelliteKey satelliteKey, int i2, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = satelliteKey.constellationType;
        }
        if ((i4 & 2) != 0) {
            i3 = satelliteKey.svid;
        }
        if ((i4 & 4) != 0) {
            z2 = satelliteKey.isNewFreq;
        }
        return satelliteKey.copy(i2, i3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getConstellationType() {
        return this.constellationType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSvid() {
        return this.svid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsNewFreq() {
        return this.isNewFreq;
    }

    public final SatelliteKey copy(int constellationType, int svid, boolean isNewFreq) {
        return new SatelliteKey(constellationType, svid, isNewFreq);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SatelliteKey)) {
            return false;
        }
        SatelliteKey satelliteKey = (SatelliteKey) other;
        return this.constellationType == satelliteKey.constellationType && this.svid == satelliteKey.svid && this.isNewFreq == satelliteKey.isNewFreq;
    }

    public final int getConstellationType() {
        return this.constellationType;
    }

    public final int getSvid() {
        return this.svid;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isNewFreq) + F$$ExternalSyntheticOutline0.m(this.svid, Integer.hashCode(this.constellationType) * 31, 31);
    }

    public final boolean isNewFreq() {
        return this.isNewFreq;
    }

    public String toString() {
        int i2 = this.constellationType;
        int i3 = this.svid;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(Camera2CapturePipeline$$ExternalSyntheticOutline0.m("SatelliteKey(constellationType=", i2, ", svid=", i3, ", isNewFreq="), this.isNewFreq, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
