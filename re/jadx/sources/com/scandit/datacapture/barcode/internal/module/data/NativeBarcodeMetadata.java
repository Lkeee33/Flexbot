package com.scandit.datacapture.barcode.internal.module.data;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeBarcodeMetadata {
    final int errorCorrection;
    final int moduleCountX;
    final int moduleCountY;

    public NativeBarcodeMetadata(int i2, int i3, int i4) {
        this.errorCorrection = i2;
        this.moduleCountX = i3;
        this.moduleCountY = i4;
    }

    public int getErrorCorrection() {
        return this.errorCorrection;
    }

    public int getModuleCountX() {
        return this.moduleCountX;
    }

    public int getModuleCountY() {
        return this.moduleCountY;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeBarcodeMetadata{errorCorrection=");
        sb.append(this.errorCorrection);
        sb.append(",moduleCountX=");
        sb.append(this.moduleCountX);
        sb.append(",moduleCountY=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.moduleCountY, sb);
    }
}
