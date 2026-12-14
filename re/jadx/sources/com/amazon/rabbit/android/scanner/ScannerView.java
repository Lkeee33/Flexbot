package com.amazon.rabbit.android.scanner;

import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.performance.TtidLifecycleHandler;
import com.amazon.rabbit.android.scanner.scannerview.ScannerContract;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScannerView.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u0012J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerView;", "", TtidLifecycleHandler.COMPONENT_FRAGMENT, "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "processManualBarcode", "", OptionalModuleUtils.BARCODE, "", "updateOverlayText", "text", "updateScannerContract", "contract", "Lcom/amazon/rabbit/android/scanner/scannerview/ScannerContract;", "showAllScannedFeedback", "resetAllScannedFeedback", "resetScannerState", "BarcodeObserverProvider", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScannerView {

    /* JADX INFO: compiled from: ScannerView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerView$BarcodeObserverProvider;", "", "provideBarcodeObserver", "Lcom/amazon/rabbit/android/scanner/BarcodeObserver;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface BarcodeObserverProvider {
        BarcodeObserver provideBarcodeObserver();
    }

    /* JADX INFO: compiled from: ScannerView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Fragment getFragment(ScannerView scannerView) {
            return ScannerView.super.getFragment();
        }

        @Deprecated
        public static void resetAllScannedFeedback(ScannerView scannerView) {
            ScannerView.super.resetAllScannedFeedback();
        }

        @Deprecated
        public static void resetScannerState(ScannerView scannerView) {
            ScannerView.super.resetScannerState();
        }

        @Deprecated
        public static void showAllScannedFeedback(ScannerView scannerView) {
            ScannerView.super.showAllScannedFeedback();
        }

        @Deprecated
        public static void updateScannerContract(ScannerView scannerView, ScannerContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            ScannerView.super.updateScannerContract(contract);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    default Fragment getFragment() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        return (Fragment) this;
    }

    void processManualBarcode(String barcode);

    default void resetAllScannedFeedback() {
    }

    default void resetScannerState() {
    }

    default void showAllScannedFeedback() {
    }

    void updateOverlayText(String text);

    default void updateScannerContract(ScannerContract contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
    }
}
