package com.scandit.datacapture.id.internal.module.data;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeIdCaptureScannerTypeOptions {
    final boolean barcode;
    final boolean machineReadableZone;
    final boolean visualInspectionZone;

    public NativeIdCaptureScannerTypeOptions(boolean z2, boolean z3, boolean z4) {
        this.barcode = z2;
        this.machineReadableZone = z3;
        this.visualInspectionZone = z4;
    }

    public boolean getBarcode() {
        return this.barcode;
    }

    public boolean getMachineReadableZone() {
        return this.machineReadableZone;
    }

    public boolean getVisualInspectionZone() {
        return this.visualInspectionZone;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeIdCaptureScannerTypeOptions{barcode=");
        sb.append(this.barcode);
        sb.append(",machineReadableZone=");
        sb.append(this.machineReadableZone);
        sb.append(",visualInspectionZone=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.visualInspectionZone, VectorFormat.DEFAULT_SUFFIX);
    }
}
