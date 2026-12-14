package com.withpersona.sdk2.inquiry.governmentid;

import com.withpersona.sdk2.camera.BarcodeInfo;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RawExtraction.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RawExtractionKt {
    public static final RawExtraction to(BarcodeInfo barcodeInfo) {
        Intrinsics.checkNotNullParameter(barcodeInfo, "<this>");
        if (barcodeInfo instanceof BarcodeInfo.MrzBarcodeInfo) {
            return new RawExtraction("mrz", ((BarcodeInfo.MrzBarcodeInfo) barcodeInfo).extractionRawPayload);
        }
        if (barcodeInfo instanceof BarcodeInfo.Pdf417BarcodeInfo) {
            return new RawExtraction("pdf417", ((BarcodeInfo.Pdf417BarcodeInfo) barcodeInfo).extractionRawPayload);
        }
        throw new NoWhenBranchMatchedException();
    }
}
