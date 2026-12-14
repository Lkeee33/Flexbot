package com.scandit.datacapture.core.common.geometry;

import a.D$$ExternalSyntheticOutline1;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class MarginsF {
    final float bottom;
    final float left;
    final float right;
    final float top;

    public MarginsF(float f2, float f3, float f4, float f5) {
        this.left = f2;
        this.top = f3;
        this.right = f4;
        this.bottom = f5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MarginsF)) {
            return false;
        }
        MarginsF marginsF = (MarginsF) obj;
        return this.left == marginsF.left && this.top == marginsF.top && this.right == marginsF.right && this.bottom == marginsF.bottom;
    }

    public float getBottom() {
        return this.bottom;
    }

    public float getLeft() {
        return this.left;
    }

    public float getRight() {
        return this.right;
    }

    public float getTop() {
        return this.top;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.bottom) + Format$$ExternalSyntheticOutline0.m(this.right, Format$$ExternalSyntheticOutline0.m(this.top, Format$$ExternalSyntheticOutline0.m(this.left, ErrorCode.SYNC_EES, 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MarginsF{left=");
        sb.append(this.left);
        sb.append(",top=");
        sb.append(this.top);
        sb.append(",right=");
        sb.append(this.right);
        sb.append(",bottom=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.bottom);
    }
}
