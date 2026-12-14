package com.scandit.datacapture.core.common.feedback;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class WaveFormVibration extends Vibration {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f5867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f5868d;

    public WaveFormVibration(long[] timings, int[] iArr) {
        Intrinsics.checkNotNullParameter(timings, "timings");
        this.f5867c = timings;
        this.f5868d = iArr;
    }

    @Override // com.scandit.datacapture.core.common.feedback.Vibration
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WaveFormVibration)) {
            return false;
        }
        WaveFormVibration waveFormVibration = (WaveFormVibration) obj;
        return Arrays.equals(this.f5867c, waveFormVibration.f5867c) && Arrays.equals(this.f5868d, waveFormVibration.f5868d);
    }

    @Override // com.scandit.datacapture.core.common.feedback.Vibration
    public final int hashCode() {
        int iHashCode = this.f5867c.hashCode() * 31;
        int[] iArr = this.f5868d;
        return iHashCode + (iArr != null ? iArr.hashCode() : 0);
    }
}
