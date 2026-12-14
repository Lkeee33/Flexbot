package com.amazon.rabbit.android.business.arrivalscan;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.ScannerState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrivalScanValidator.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/business/arrivalscan/ScannerStateWithReason;", "", "scannerState", "Lcom/amazon/rabbit/android/scanner/ScannerState;", "reason", "Lcom/amazon/rabbit/android/business/arrivalscan/BarcodeValidationFailureReason;", "<init>", "(Lcom/amazon/rabbit/android/scanner/ScannerState;Lcom/amazon/rabbit/android/business/arrivalscan/BarcodeValidationFailureReason;)V", "getScannerState", "()Lcom/amazon/rabbit/android/scanner/ScannerState;", "getReason", "()Lcom/amazon/rabbit/android/business/arrivalscan/BarcodeValidationFailureReason;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannerStateWithReason {
    public static final int $stable = 8;
    private final BarcodeValidationFailureReason reason;
    private final ScannerState scannerState;

    public ScannerStateWithReason(ScannerState scannerState, BarcodeValidationFailureReason barcodeValidationFailureReason) {
        Intrinsics.checkNotNullParameter(scannerState, "scannerState");
        this.scannerState = scannerState;
        this.reason = barcodeValidationFailureReason;
    }

    public static /* synthetic */ ScannerStateWithReason copy$default(ScannerStateWithReason scannerStateWithReason, ScannerState scannerState, BarcodeValidationFailureReason barcodeValidationFailureReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scannerState = scannerStateWithReason.scannerState;
        }
        if ((i2 & 2) != 0) {
            barcodeValidationFailureReason = scannerStateWithReason.reason;
        }
        return scannerStateWithReason.copy(scannerState, barcodeValidationFailureReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScannerState getScannerState() {
        return this.scannerState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BarcodeValidationFailureReason getReason() {
        return this.reason;
    }

    public final ScannerStateWithReason copy(ScannerState scannerState, BarcodeValidationFailureReason reason) {
        Intrinsics.checkNotNullParameter(scannerState, "scannerState");
        return new ScannerStateWithReason(scannerState, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannerStateWithReason)) {
            return false;
        }
        ScannerStateWithReason scannerStateWithReason = (ScannerStateWithReason) other;
        return Intrinsics.areEqual(this.scannerState, scannerStateWithReason.scannerState) && this.reason == scannerStateWithReason.reason;
    }

    public final BarcodeValidationFailureReason getReason() {
        return this.reason;
    }

    public final ScannerState getScannerState() {
        return this.scannerState;
    }

    public int hashCode() {
        int iHashCode = this.scannerState.hashCode() * 31;
        BarcodeValidationFailureReason barcodeValidationFailureReason = this.reason;
        return iHashCode + (barcodeValidationFailureReason == null ? 0 : barcodeValidationFailureReason.hashCode());
    }

    public String toString() {
        return "ScannerStateWithReason(scannerState=" + this.scannerState + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
