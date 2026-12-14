package com.scandit.datacapture.core.internal.module.device.profiles.camera;

import a.J$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes19.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5908g;

    public f(boolean z2, boolean z3, boolean z4, float f2, boolean z5, boolean z6, int i2) {
        this.f5902a = z2;
        this.f5903b = z3;
        this.f5904c = z4;
        this.f5905d = f2;
        this.f5906e = z5;
        this.f5907f = z6;
        this.f5908g = i2;
    }

    public static f a(f fVar, boolean z2, float f2, boolean z3, boolean z4, int i2, int i3) {
        if ((i3 & 1) != 0) {
            z2 = fVar.f5902a;
        }
        boolean z5 = z2;
        boolean z6 = (i3 & 2) != 0 ? fVar.f5903b : false;
        boolean z7 = (i3 & 4) != 0 ? fVar.f5904c : false;
        if ((i3 & 8) != 0) {
            f2 = fVar.f5905d;
        }
        float f3 = f2;
        if ((i3 & 16) != 0) {
            z3 = fVar.f5906e;
        }
        boolean z8 = z3;
        if ((i3 & 32) != 0) {
            z4 = fVar.f5907f;
        }
        boolean z9 = z4;
        if ((i3 & 64) != 0) {
            i2 = fVar.f5908g;
        }
        fVar.getClass();
        return new f(z5, z6, z7, f3, z8, z9, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f5902a == fVar.f5902a && this.f5903b == fVar.f5903b && this.f5904c == fVar.f5904c && Float.compare(this.f5905d, fVar.f5905d) == 0 && this.f5906e == fVar.f5906e && this.f5907f == fVar.f5907f && this.f5908g == fVar.f5908g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5908g) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline1.m(this.f5905d, J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.f5902a) * 31, 31, this.f5903b), 31, this.f5904c), 31), 31, this.f5906e), 31, this.f5907f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Settings(disableTorch=");
        sb.append(this.f5902a);
        sb.append(", disableContinuous=");
        sb.append(this.f5903b);
        sb.append(", disableMacro=");
        sb.append(this.f5904c);
        sb.append(", minExposureTargetBias=");
        sb.append(this.f5905d);
        sb.append(", disableCustomMeteringAndFocusArea=");
        sb.append(this.f5906e);
        sb.append(", hasBrokenFullCropZoom=");
        sb.append(this.f5907f);
        sb.append(", defaultSharpnessStrength=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.f5908g, ')');
    }
}
