package com.amazon.rabbit.android.scanner;

import com.amazon.rabbit.android.presentation.scan.FullScreenScanFragment;
import com.amazon.rabbit.android.scanner.scannerview.ScannerContract;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScannerViewFactory.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J<\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fH&J\u0014\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerViewFactory;", "", "createView", "Lcom/amazon/rabbit/android/scanner/ScannerView;", "heightType", "Lcom/amazon/rabbit/android/scanner/ScannerViewHeightType;", FullScreenScanFragment.OVERLAY_TEXT, "", "createScannerView", "scannerContract", "Lcom/amazon/rabbit/android/scanner/scannerview/ScannerContract;", "allScanned", "", "useScanditTorchControl", "createCameraView", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScannerViewFactory {

    /* JADX INFO: compiled from: ScannerViewFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ ScannerView createCameraView$default(ScannerViewFactory scannerViewFactory, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCameraView");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        return scannerViewFactory.createCameraView(str);
    }

    static /* synthetic */ ScannerView createScannerView$default(ScannerViewFactory scannerViewFactory, ScannerViewHeightType scannerViewHeightType, String str, ScannerContract scannerContract, boolean z2, boolean z3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createScannerView");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            scannerContract = null;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if ((i2 & 16) != 0) {
            z3 = false;
        }
        return scannerViewFactory.createScannerView(scannerViewHeightType, str, scannerContract, z2, z3);
    }

    static /* synthetic */ ScannerView createView$default(ScannerViewFactory scannerViewFactory, ScannerViewHeightType scannerViewHeightType, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createView");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return scannerViewFactory.createView(scannerViewHeightType, str);
    }

    ScannerView createCameraView(String overlayText);

    ScannerView createScannerView(ScannerViewHeightType heightType, String overlayText, ScannerContract scannerContract, boolean allScanned, boolean useScanditTorchControl);

    ScannerView createView(ScannerViewHeightType heightType, String overlayText);
}
