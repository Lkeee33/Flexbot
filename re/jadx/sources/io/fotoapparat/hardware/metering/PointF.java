package io.fotoapparat.hardware.metering;

import a.D$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: PointF.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PointF {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f8862x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f8863y;

    public PointF(float f2, float f3) {
        this.f8862x = f2;
        this.f8863y = f3;
    }

    public static PointF copy$default(PointF pointF, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = pointF.f8862x;
        }
        if ((i2 & 2) != 0) {
            f3 = pointF.f8863y;
        }
        pointF.getClass();
        return new PointF(f2, f3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointF)) {
            return false;
        }
        PointF pointF = (PointF) obj;
        return Float.compare(this.f8862x, pointF.f8862x) == 0 && Float.compare(this.f8863y, pointF.f8863y) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f8863y) + (Float.floatToIntBits(this.f8862x) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointF(x=");
        sb.append(this.f8862x);
        sb.append(", y=");
        return D$$ExternalSyntheticOutline1.m(sb, CrashDetailKeys.CLOSED_PARENTHESIS, this.f8863y);
    }
}
