package com.th3rdwave.safeareacontext;

import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: EdgeInsets.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class EdgeInsets {
    public final float bottom;
    public final float left;
    public final float right;
    public final float top;

    public EdgeInsets(float f2, float f3, float f4, float f5) {
        this.top = f2;
        this.right = f3;
        this.bottom = f4;
        this.left = f5;
    }

    public static EdgeInsets copy$default(EdgeInsets edgeInsets, float f2, float f3, float f4, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = edgeInsets.top;
        }
        if ((i2 & 2) != 0) {
            f3 = edgeInsets.right;
        }
        if ((i2 & 4) != 0) {
            f4 = edgeInsets.bottom;
        }
        if ((i2 & 8) != 0) {
            f5 = edgeInsets.left;
        }
        edgeInsets.getClass();
        return new EdgeInsets(f2, f3, f4, f5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EdgeInsets)) {
            return false;
        }
        EdgeInsets edgeInsets = (EdgeInsets) obj;
        return Float.compare(this.top, edgeInsets.top) == 0 && Float.compare(this.right, edgeInsets.right) == 0 && Float.compare(this.bottom, edgeInsets.bottom) == 0 && Float.compare(this.left, edgeInsets.left) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.left) + MetricSchema$$ExternalSyntheticOutline1.m(this.bottom, MetricSchema$$ExternalSyntheticOutline1.m(this.right, Float.hashCode(this.top) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("EdgeInsets(top=", this.top, ", right=", this.right, ", bottom=");
        sbM.append(this.bottom);
        sbM.append(", left=");
        sbM.append(this.left);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
