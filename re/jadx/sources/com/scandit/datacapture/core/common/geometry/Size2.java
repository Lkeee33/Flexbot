package com.scandit.datacapture.core.common.geometry;

import a.D$$ExternalSyntheticOutline1;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class Size2 {
    final float height;
    final float width;

    public Size2(float f2, float f3) {
        this.width = f2;
        this.height = f3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Size2)) {
            return false;
        }
        Size2 size2 = (Size2) obj;
        return this.width == size2.width && this.height == size2.height;
    }

    public float getHeight() {
        return this.height;
    }

    public float getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.height) + Format$$ExternalSyntheticOutline0.m(this.width, ErrorCode.SYNC_EES, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Size2{width=");
        sb.append(this.width);
        sb.append(",height=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.height);
    }
}
