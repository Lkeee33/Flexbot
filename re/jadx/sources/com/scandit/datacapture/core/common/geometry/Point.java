package com.scandit.datacapture.core.common.geometry;

import a.D$$ExternalSyntheticOutline1;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class Point {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final float f5871x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final float f5872y;

    public Point(float f2, float f3) {
        this.f5871x = f2;
        this.f5872y = f3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Point)) {
            return false;
        }
        Point point = (Point) obj;
        return this.f5871x == point.f5871x && this.f5872y == point.f5872y;
    }

    public float getX() {
        return this.f5871x;
    }

    public float getY() {
        return this.f5872y;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f5872y) + Format$$ExternalSyntheticOutline0.m(this.f5871x, ErrorCode.SYNC_EES, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Point{x=");
        sb.append(this.f5871x);
        sb.append(",y=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.f5872y);
    }
}
