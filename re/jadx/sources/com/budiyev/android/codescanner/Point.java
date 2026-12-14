package com.budiyev.android.codescanner;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes26.dex */
public final class Point {
    public final int mX;
    public final int mY;

    public Point(int i2, int i3) {
        this.mX = i2;
        this.mY = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Point) {
            Point point = (Point) obj;
            if (this.mX == point.mX && this.mY == point.mY) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.mY;
        int i3 = i2 << 16;
        return this.mX ^ ((i2 >>> 16) | i3);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.mX);
        sb.append(VectorFormat.DEFAULT_SEPARATOR);
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.mY, sb);
    }
}
