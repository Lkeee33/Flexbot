package com.scandit.datacapture.core.internal.sdk.common.graphics;

import a.D$$ExternalSyntheticOutline1;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeColor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final float f7008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float f7009b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final float f7010g;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final float f7011r;

    public NativeColor(float f2, float f3, float f4, float f5) {
        this.f7011r = f2;
        this.f7010g = f3;
        this.f7009b = f4;
        this.f7008a = f5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NativeColor)) {
            return false;
        }
        NativeColor nativeColor = (NativeColor) obj;
        return this.f7011r == nativeColor.f7011r && this.f7010g == nativeColor.f7010g && this.f7009b == nativeColor.f7009b && this.f7008a == nativeColor.f7008a;
    }

    public float getA() {
        return this.f7008a;
    }

    public float getB() {
        return this.f7009b;
    }

    public float getG() {
        return this.f7010g;
    }

    public float getR() {
        return this.f7011r;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f7008a) + Format$$ExternalSyntheticOutline0.m(this.f7009b, Format$$ExternalSyntheticOutline0.m(this.f7010g, Format$$ExternalSyntheticOutline0.m(this.f7011r, ErrorCode.SYNC_EES, 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeColor{r=");
        sb.append(this.f7011r);
        sb.append(",g=");
        sb.append(this.f7010g);
        sb.append(",b=");
        sb.append(this.f7009b);
        sb.append(",a=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.f7008a);
    }
}
