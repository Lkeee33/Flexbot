package com.scandit.datacapture.core.internal.sdk.ui.style;

import a.D$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeColor;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeBrush {
    final NativeColor fillColor;
    final NativeColor strokeColor;
    final float strokeWidth;

    public NativeBrush(NativeColor nativeColor, NativeColor nativeColor2, float f2) {
        this.fillColor = nativeColor;
        this.strokeColor = nativeColor2;
        this.strokeWidth = f2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NativeBrush)) {
            return false;
        }
        NativeBrush nativeBrush = (NativeBrush) obj;
        return this.fillColor.equals(nativeBrush.fillColor) && this.strokeColor.equals(nativeBrush.strokeColor) && this.strokeWidth == nativeBrush.strokeWidth;
    }

    public NativeColor getFillColor() {
        return this.fillColor;
    }

    public NativeColor getStrokeColor() {
        return this.strokeColor;
    }

    public float getStrokeWidth() {
        return this.strokeWidth;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.strokeWidth) + ((this.strokeColor.hashCode() + ((this.fillColor.hashCode() + ErrorCode.SYNC_EES) * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeBrush{fillColor=");
        sb.append(this.fillColor);
        sb.append(",strokeColor=");
        sb.append(this.strokeColor);
        sb.append(",strokeWidth=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.strokeWidth);
    }
}
