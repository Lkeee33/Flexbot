package com.scandit.datacapture.core.internal.module.device;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeBatteryData {
    final int percentage;

    public NativeBatteryData(int i2) {
        this.percentage = i2;
    }

    public int getPercentage() {
        return this.percentage;
    }

    public String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.percentage, new StringBuilder("NativeBatteryData{percentage="));
    }
}
