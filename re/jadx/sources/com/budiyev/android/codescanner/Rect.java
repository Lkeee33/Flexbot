package com.budiyev.android.codescanner;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes26.dex */
public final class Rect {
    public final int mBottom;
    public final int mLeft;
    public final int mRight;
    public final int mTop;

    public Rect(int i2, int i3, int i4, int i5) {
        this.mLeft = i2;
        this.mTop = i3;
        this.mRight = i4;
        this.mBottom = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Rect) {
            Rect rect = (Rect) obj;
            if (this.mLeft == rect.mLeft && this.mTop == rect.mTop && this.mRight == rect.mRight && this.mBottom == rect.mBottom) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.mLeft * 31) + this.mTop) * 31) + this.mRight) * 31) + this.mBottom;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[(");
        sb.append(this.mLeft);
        sb.append(VectorFormat.DEFAULT_SEPARATOR);
        sb.append(this.mTop);
        sb.append(") - (");
        sb.append(this.mRight);
        sb.append(VectorFormat.DEFAULT_SEPARATOR);
        return ExifInterface$$ExternalSyntheticOutline0.m(")]", this.mBottom, sb);
    }
}
