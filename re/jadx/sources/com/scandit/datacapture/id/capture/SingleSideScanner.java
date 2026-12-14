package com.scandit.datacapture.id.capture;

import a.J$$ExternalSyntheticOutline0;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import kotlin.Metadata;

/* JADX INFO: compiled from: IdCaptureScanner.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/scandit/datacapture/id/capture/SingleSideScanner;", "Lcom/scandit/datacapture/id/capture/IdCaptureScanner;", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SingleSideScanner implements IdCaptureScanner {
    public final boolean barcode;
    public final boolean machineReadableZone;
    public final boolean visualInspectionZone;

    public SingleSideScanner() {
        this(false, false, false);
    }

    public SingleSideScanner(boolean z2, boolean z3, boolean z4) {
        this.barcode = z2;
        this.machineReadableZone = z3;
        this.visualInspectionZone = z4;
    }

    public static SingleSideScanner copy$default(SingleSideScanner singleSideScanner, boolean z2, boolean z3, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = singleSideScanner.barcode;
        }
        if ((i2 & 2) != 0) {
            z3 = singleSideScanner.machineReadableZone;
        }
        if ((i2 & 4) != 0) {
            z4 = singleSideScanner.visualInspectionZone;
        }
        singleSideScanner.getClass();
        return new SingleSideScanner(z2, z3, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleSideScanner)) {
            return false;
        }
        SingleSideScanner singleSideScanner = (SingleSideScanner) obj;
        return this.barcode == singleSideScanner.barcode && this.machineReadableZone == singleSideScanner.machineReadableZone && this.visualInspectionZone == singleSideScanner.visualInspectionZone;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.visualInspectionZone) + J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.barcode) * 31, 31, this.machineReadableZone);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SingleSideScanner(barcode=");
        sb.append(this.barcode);
        sb.append(", machineReadableZone=");
        sb.append(this.machineReadableZone);
        sb.append(", visualInspectionZone=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.visualInspectionZone);
    }
}
