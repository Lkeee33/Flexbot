package com.scandit.datacapture.id.capture;

import com.scandit.datacapture.id.internal.module.data.NativeIdCaptureScannerType;
import com.scandit.datacapture.id.internal.module.data.NativeIdCaptureScannerTypeOptions;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdCaptureScanner.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class IdCaptureScannerKt {
    public static final NativeIdCaptureScannerType toNativeImpl(IdCaptureScanner idCaptureScanner) {
        Intrinsics.checkNotNullParameter(idCaptureScanner, "<this>");
        if (idCaptureScanner instanceof FullDocumentScanner) {
            NativeIdCaptureScannerType nativeIdCaptureScannerTypeFull = NativeIdCaptureScannerType.full();
            Intrinsics.checkNotNullExpressionValue(nativeIdCaptureScannerTypeFull, "full(...)");
            return nativeIdCaptureScannerTypeFull;
        }
        if (!(idCaptureScanner instanceof SingleSideScanner)) {
            throw new NoWhenBranchMatchedException();
        }
        SingleSideScanner singleSideScanner = (SingleSideScanner) idCaptureScanner;
        NativeIdCaptureScannerType nativeIdCaptureScannerTypeSimple = NativeIdCaptureScannerType.simple(new NativeIdCaptureScannerTypeOptions(singleSideScanner.barcode, singleSideScanner.machineReadableZone, singleSideScanner.visualInspectionZone));
        Intrinsics.checkNotNullExpressionValue(nativeIdCaptureScannerTypeSimple, "simple(...)");
        return nativeIdCaptureScannerTypeSimple;
    }

    public static final IdCaptureScanner toPublicImpl(NativeIdCaptureScannerType nativeIdCaptureScannerType) {
        Intrinsics.checkNotNullParameter(nativeIdCaptureScannerType, "<this>");
        return nativeIdCaptureScannerType.isFull() ? new FullDocumentScanner() : new SingleSideScanner(nativeIdCaptureScannerType.isBarcodeEnabled(), nativeIdCaptureScannerType.isMrzEnabled(), nativeIdCaptureScannerType.isVizEnabled());
    }
}
