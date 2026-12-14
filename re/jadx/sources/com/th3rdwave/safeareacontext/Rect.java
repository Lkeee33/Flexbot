package com.th3rdwave.safeareacontext;

import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: Rect.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Rect {
    public final float height;
    public final float width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f7656x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f7657y;

    public Rect(float f2, float f3, float f4, float f5) {
        this.f7656x = f2;
        this.f7657y = f3;
        this.width = f4;
        this.height = f5;
    }

    public static Rect copy$default(Rect rect, float f2, float f3, float f4, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = rect.f7656x;
        }
        if ((i2 & 2) != 0) {
            f3 = rect.f7657y;
        }
        if ((i2 & 4) != 0) {
            f4 = rect.width;
        }
        if ((i2 & 8) != 0) {
            f5 = rect.height;
        }
        rect.getClass();
        return new Rect(f2, f3, f4, f5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rect)) {
            return false;
        }
        Rect rect = (Rect) obj;
        return Float.compare(this.f7656x, rect.f7656x) == 0 && Float.compare(this.f7657y, rect.f7657y) == 0 && Float.compare(this.width, rect.width) == 0 && Float.compare(this.height, rect.height) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.height) + MetricSchema$$ExternalSyntheticOutline1.m(this.width, MetricSchema$$ExternalSyntheticOutline1.m(this.f7657y, Float.hashCode(this.f7656x) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("Rect(x=", this.f7656x, ", y=", this.f7657y, ", width=");
        sbM.append(this.width);
        sbM.append(", height=");
        sbM.append(this.height);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
