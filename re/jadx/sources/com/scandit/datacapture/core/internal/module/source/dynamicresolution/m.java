package com.scandit.datacapture.core.internal.module.source.dynamicresolution;

import a.F$$ExternalSyntheticOutline0;
import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.scandit.datacapture.core.source.CameraSettings;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraSettings f6685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6688d;

    public m(CameraSettings initialCameraSettings, int i2, int i3, String currentResolution) {
        Intrinsics.checkNotNullParameter(initialCameraSettings, "initialCameraSettings");
        Intrinsics.checkNotNullParameter(currentResolution, "currentResolution");
        this.f6685a = initialCameraSettings;
        this.f6686b = i2;
        this.f6687c = i3;
        this.f6688d = currentResolution;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f6685a, mVar.f6685a) && this.f6686b == mVar.f6686b && this.f6687c == mVar.f6687c && Intrinsics.areEqual(this.f6688d, mVar.f6688d);
    }

    public final int hashCode() {
        return this.f6688d.hashCode() + F$$ExternalSyntheticOutline0.m(this.f6687c, F$$ExternalSyntheticOutline0.m(this.f6686b, this.f6685a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DynamicResolutionSettings(initialCameraSettings=");
        sb.append(this.f6685a);
        sb.append(", lowFpsBar=");
        sb.append(this.f6686b);
        sb.append(", measuringIntervalMillis=");
        sb.append(this.f6687c);
        sb.append(", currentResolution=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.f6688d, sb);
    }
}
