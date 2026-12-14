package com.google.android.renderscript;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: Toolkit.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/renderscript/Range2d;", "", "<init>", "()V", "renderscript-toolkit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Range2d {
    public final int endX;
    public final int endY;
    public final int startX;
    public final int startY;

    public Range2d() {
        this(0, 0, 0, 0);
    }

    public Range2d(int i2, int i3, int i4, int i5) {
        this.startX = i2;
        this.endX = i3;
        this.startY = i4;
        this.endY = i5;
    }

    public static Range2d copy$default(Range2d range2d, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = range2d.startX;
        }
        if ((i6 & 2) != 0) {
            i3 = range2d.endX;
        }
        if ((i6 & 4) != 0) {
            i4 = range2d.startY;
        }
        if ((i6 & 8) != 0) {
            i5 = range2d.endY;
        }
        range2d.getClass();
        return new Range2d(i2, i3, i4, i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Range2d)) {
            return false;
        }
        Range2d range2d = (Range2d) obj;
        return this.startX == range2d.startX && this.endX == range2d.endX && this.startY == range2d.startY && this.endY == range2d.endY;
    }

    public final int hashCode() {
        return Integer.hashCode(this.endY) + F$$ExternalSyntheticOutline0.m(this.startY, F$$ExternalSyntheticOutline0.m(this.endX, Integer.hashCode(this.startX) * 31, 31), 31);
    }

    public final String toString() {
        return BackEventCompat$$ExternalSyntheticOutline3.m(this.startY, this.endY, ", endY=", CrashDetailKeys.CLOSED_PARENTHESIS, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Range2d(startX=", this.startX, ", endX=", this.endX, ", startY="));
    }
}
