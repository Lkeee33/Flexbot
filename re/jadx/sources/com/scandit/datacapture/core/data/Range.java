package com.scandit.datacapture.core.data;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class Range {
    final int maximum;
    final int minimum;
    final int step;

    public Range(int i2, int i3, int i4) {
        this.minimum = i2;
        this.maximum = i3;
        this.step = i4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Range)) {
            return false;
        }
        Range range = (Range) obj;
        return this.minimum == range.minimum && this.maximum == range.maximum && this.step == range.step;
    }

    public int getMaximum() {
        return this.maximum;
    }

    public int getMinimum() {
        return this.minimum;
    }

    public int getStep() {
        return this.step;
    }

    public int hashCode() {
        return ((((this.minimum + ErrorCode.SYNC_EES) * 31) + this.maximum) * 31) + this.step;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Range{minimum=");
        sb.append(this.minimum);
        sb.append(",maximum=");
        sb.append(this.maximum);
        sb.append(",step=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.step, sb);
    }
}
