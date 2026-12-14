package com.swmansion.rnscreens.safearea;

import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;

/* JADX INFO: compiled from: EdgeInsets.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class EdgeInsets {
    public static final Companion Companion = new Companion(0);
    private static final EdgeInsets ZERO = new EdgeInsets(0.0f, 0.0f, 0.0f, 0.0f);
    public final float bottom;
    public final float left;
    public final float right;
    public final float top;

    /* JADX INFO: compiled from: EdgeInsets.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/rnscreens/safearea/EdgeInsets$Companion;", "", "<init>", "()V", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public EdgeInsets(float f2, float f3, float f4, float f5) {
        this.left = f2;
        this.top = f3;
        this.right = f4;
        this.bottom = f5;
    }

    public static EdgeInsets copy$default(EdgeInsets edgeInsets, float f2, float f3, float f4, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = edgeInsets.left;
        }
        if ((i2 & 2) != 0) {
            f3 = edgeInsets.top;
        }
        if ((i2 & 4) != 0) {
            f4 = edgeInsets.right;
        }
        if ((i2 & 8) != 0) {
            f5 = edgeInsets.bottom;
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
        return Float.compare(this.left, edgeInsets.left) == 0 && Float.compare(this.top, edgeInsets.top) == 0 && Float.compare(this.right, edgeInsets.right) == 0 && Float.compare(this.bottom, edgeInsets.bottom) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.bottom) + MetricSchema$$ExternalSyntheticOutline1.m(this.right, MetricSchema$$ExternalSyntheticOutline1.m(this.top, Float.hashCode(this.left) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("EdgeInsets(left=", this.left, ", top=", this.top, ", right=");
        sbM.append(this.right);
        sbM.append(", bottom=");
        sbM.append(this.bottom);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
