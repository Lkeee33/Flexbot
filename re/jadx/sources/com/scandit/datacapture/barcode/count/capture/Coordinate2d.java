package com.scandit.datacapture.barcode.count.capture;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class Coordinate2d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f3840x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final int f3841y;

    public Coordinate2d(int i2, int i3) {
        this.f3840x = i2;
        this.f3841y = i3;
    }

    public int getX() {
        return this.f3840x;
    }

    public int getY() {
        return this.f3841y;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Coordinate2d{x=");
        sb.append(this.f3840x);
        sb.append(",y=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.f3841y, sb);
    }
}
