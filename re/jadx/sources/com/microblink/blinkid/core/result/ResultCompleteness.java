package com.microblink.blinkid.core.result;

import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import com.microblink.blinkid.core.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class ResultCompleteness {
    public final boolean barcodeExtracted;
    public final boolean documentImageExtracted;
    public final boolean faceImageExtracted;
    public final boolean mrzExtracted;
    public final ScanningStatus scanningStatus;
    public final boolean signatureImageExtracted;
    public final boolean vizExtracted;

    public ResultCompleteness(ScanningStatus scanningStatus, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(scanningStatus, "scanningStatus");
        this.scanningStatus = scanningStatus;
        this.vizExtracted = z2;
        this.mrzExtracted = z3;
        this.barcodeExtracted = z4;
        this.documentImageExtracted = z5;
        this.faceImageExtracted = z6;
        this.signatureImageExtracted = z7;
    }

    public static ResultCompleteness copy$default(ResultCompleteness resultCompleteness, ScanningStatus scanningStatus, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scanningStatus = resultCompleteness.scanningStatus;
        }
        if ((i2 & 2) != 0) {
            z2 = resultCompleteness.vizExtracted;
        }
        if ((i2 & 4) != 0) {
            z3 = resultCompleteness.mrzExtracted;
        }
        if ((i2 & 8) != 0) {
            z4 = resultCompleteness.barcodeExtracted;
        }
        if ((i2 & 16) != 0) {
            z5 = resultCompleteness.documentImageExtracted;
        }
        if ((i2 & 32) != 0) {
            z6 = resultCompleteness.faceImageExtracted;
        }
        if ((i2 & 64) != 0) {
            z7 = resultCompleteness.signatureImageExtracted;
        }
        boolean z8 = z7;
        resultCompleteness.getClass();
        Intrinsics.checkNotNullParameter(scanningStatus, "scanningStatus");
        boolean z9 = z6;
        boolean z10 = z5;
        boolean z11 = z3;
        return new ResultCompleteness(scanningStatus, z2, z11, z4, z10, z9, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResultCompleteness)) {
            return false;
        }
        ResultCompleteness resultCompleteness = (ResultCompleteness) obj;
        return this.scanningStatus == resultCompleteness.scanningStatus && this.vizExtracted == resultCompleteness.vizExtracted && this.mrzExtracted == resultCompleteness.mrzExtracted && this.barcodeExtracted == resultCompleteness.barcodeExtracted && this.documentImageExtracted == resultCompleteness.documentImageExtracted && this.faceImageExtracted == resultCompleteness.faceImageExtracted && this.signatureImageExtracted == resultCompleteness.signatureImageExtracted;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.signatureImageExtracted) + b.a(this.faceImageExtracted, b.a(this.documentImageExtracted, b.a(this.barcodeExtracted, b.a(this.mrzExtracted, b.a(this.vizExtracted, this.scanningStatus.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResultCompleteness(scanningStatus=");
        sb.append(this.scanningStatus);
        sb.append(", vizExtracted=");
        sb.append(this.vizExtracted);
        sb.append(", mrzExtracted=");
        sb.append(this.mrzExtracted);
        sb.append(", barcodeExtracted=");
        sb.append(this.barcodeExtracted);
        sb.append(", documentImageExtracted=");
        sb.append(this.documentImageExtracted);
        sb.append(", faceImageExtracted=");
        sb.append(this.faceImageExtracted);
        sb.append(", signatureImageExtracted=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.signatureImageExtracted);
    }
}
