package com.amazon.rabbit.returns.business.addreturnpackage;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.scan.FullScreenScanFragment;
import com.amazon.rabbit.android.scanner.bric.ScanFeedback;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddReturnPackageInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand;", "", "<init>", "()V", "CompleteWorkflow", "SetupScanner", "ScanSuccess", "ScanFailure", "ShowExistsInItineraryScanFailure", "ShowBackendDownScanFailure", "ShowBarcodeNotRecognizedScanFailure", "DisplayNetworkConnectivityError", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$CompleteWorkflow;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$DisplayNetworkConnectivityError;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$ScanFailure;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$ScanSuccess;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$SetupScanner;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$ShowBackendDownScanFailure;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$ShowBarcodeNotRecognizedScanFailure;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$ShowExistsInItineraryScanFailure;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AddReturnPackageCommand {

    /* JADX INFO: compiled from: AddReturnPackageInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$CompleteWorkflow;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CompleteWorkflow extends AddReturnPackageCommand {
        public static final CompleteWorkflow INSTANCE = new CompleteWorkflow();

        private CompleteWorkflow() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AddReturnPackageInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$DisplayNetworkConnectivityError;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisplayNetworkConnectivityError extends AddReturnPackageCommand {
        public static final DisplayNetworkConnectivityError INSTANCE = new DisplayNetworkConnectivityError();

        private DisplayNetworkConnectivityError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AddReturnPackageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$ScanFailure;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand;", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getScanFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanFailure extends AddReturnPackageCommand {
        private final ScanFeedback scanFeedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanFailure(ScanFeedback scanFeedback) {
            super(null);
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            this.scanFeedback = scanFeedback;
        }

        public static /* synthetic */ ScanFailure copy$default(ScanFailure scanFailure, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = scanFailure.scanFeedback;
            }
            return scanFailure.copy(scanFeedback);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public final ScanFailure copy(ScanFeedback scanFeedback) {
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            return new ScanFailure(scanFeedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScanFailure) && Intrinsics.areEqual(this.scanFeedback, ((ScanFailure) other).scanFeedback);
        }

        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public int hashCode() {
            return this.scanFeedback.hashCode();
        }

        public String toString() {
            return "ScanFailure(scanFeedback=" + this.scanFeedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AddReturnPackageInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$ScanSuccess;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand;", "packageId", "", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getPackageId", "()Ljava/lang/String;", "getScanFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanSuccess extends AddReturnPackageCommand {
        private final String packageId;
        private final ScanFeedback scanFeedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanSuccess(String packageId, ScanFeedback scanFeedback) {
            super(null);
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            this.packageId = packageId;
            this.scanFeedback = scanFeedback;
        }

        public static /* synthetic */ ScanSuccess copy$default(ScanSuccess scanSuccess, String str, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = scanSuccess.packageId;
            }
            if ((i2 & 2) != 0) {
                scanFeedback = scanSuccess.scanFeedback;
            }
            return scanSuccess.copy(str, scanFeedback);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageId() {
            return this.packageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public final ScanSuccess copy(String packageId, ScanFeedback scanFeedback) {
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            return new ScanSuccess(packageId, scanFeedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScanSuccess)) {
                return false;
            }
            ScanSuccess scanSuccess = (ScanSuccess) other;
            return Intrinsics.areEqual(this.packageId, scanSuccess.packageId) && Intrinsics.areEqual(this.scanFeedback, scanSuccess.scanFeedback);
        }

        public final String getPackageId() {
            return this.packageId;
        }

        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public int hashCode() {
            return this.scanFeedback.hashCode() + (this.packageId.hashCode() * 31);
        }

        public String toString() {
            return "ScanSuccess(packageId=" + this.packageId + ", scanFeedback=" + this.scanFeedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AddReturnPackageInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$SetupScanner;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand;", FullScreenScanFragment.OVERLAY_TEXT, "", "<init>", "(Ljava/lang/String;)V", "getOverlayText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SetupScanner extends AddReturnPackageCommand {
        private final String overlayText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetupScanner(String overlayText) {
            super(null);
            Intrinsics.checkNotNullParameter(overlayText, "overlayText");
            this.overlayText = overlayText;
        }

        public static /* synthetic */ SetupScanner copy$default(SetupScanner setupScanner, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setupScanner.overlayText;
            }
            return setupScanner.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOverlayText() {
            return this.overlayText;
        }

        public final SetupScanner copy(String overlayText) {
            Intrinsics.checkNotNullParameter(overlayText, "overlayText");
            return new SetupScanner(overlayText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetupScanner) && Intrinsics.areEqual(this.overlayText, ((SetupScanner) other).overlayText);
        }

        public final String getOverlayText() {
            return this.overlayText;
        }

        public int hashCode() {
            return this.overlayText.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SetupScanner(overlayText=", this.overlayText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AddReturnPackageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$ShowBackendDownScanFailure;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand;", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getScanFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowBackendDownScanFailure extends AddReturnPackageCommand {
        private final ScanFeedback scanFeedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowBackendDownScanFailure(ScanFeedback scanFeedback) {
            super(null);
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            this.scanFeedback = scanFeedback;
        }

        public static /* synthetic */ ShowBackendDownScanFailure copy$default(ShowBackendDownScanFailure showBackendDownScanFailure, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = showBackendDownScanFailure.scanFeedback;
            }
            return showBackendDownScanFailure.copy(scanFeedback);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public final ShowBackendDownScanFailure copy(ScanFeedback scanFeedback) {
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            return new ShowBackendDownScanFailure(scanFeedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowBackendDownScanFailure) && Intrinsics.areEqual(this.scanFeedback, ((ShowBackendDownScanFailure) other).scanFeedback);
        }

        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public int hashCode() {
            return this.scanFeedback.hashCode();
        }

        public String toString() {
            return "ShowBackendDownScanFailure(scanFeedback=" + this.scanFeedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AddReturnPackageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$ShowBarcodeNotRecognizedScanFailure;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand;", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getScanFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowBarcodeNotRecognizedScanFailure extends AddReturnPackageCommand {
        private final ScanFeedback scanFeedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowBarcodeNotRecognizedScanFailure(ScanFeedback scanFeedback) {
            super(null);
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            this.scanFeedback = scanFeedback;
        }

        public static /* synthetic */ ShowBarcodeNotRecognizedScanFailure copy$default(ShowBarcodeNotRecognizedScanFailure showBarcodeNotRecognizedScanFailure, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = showBarcodeNotRecognizedScanFailure.scanFeedback;
            }
            return showBarcodeNotRecognizedScanFailure.copy(scanFeedback);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public final ShowBarcodeNotRecognizedScanFailure copy(ScanFeedback scanFeedback) {
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            return new ShowBarcodeNotRecognizedScanFailure(scanFeedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowBarcodeNotRecognizedScanFailure) && Intrinsics.areEqual(this.scanFeedback, ((ShowBarcodeNotRecognizedScanFailure) other).scanFeedback);
        }

        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public int hashCode() {
            return this.scanFeedback.hashCode();
        }

        public String toString() {
            return "ShowBarcodeNotRecognizedScanFailure(scanFeedback=" + this.scanFeedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AddReturnPackageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand$ShowExistsInItineraryScanFailure;", "Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageCommand;", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getScanFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowExistsInItineraryScanFailure extends AddReturnPackageCommand {
        private final ScanFeedback scanFeedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowExistsInItineraryScanFailure(ScanFeedback scanFeedback) {
            super(null);
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            this.scanFeedback = scanFeedback;
        }

        public static /* synthetic */ ShowExistsInItineraryScanFailure copy$default(ShowExistsInItineraryScanFailure showExistsInItineraryScanFailure, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = showExistsInItineraryScanFailure.scanFeedback;
            }
            return showExistsInItineraryScanFailure.copy(scanFeedback);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public final ShowExistsInItineraryScanFailure copy(ScanFeedback scanFeedback) {
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            return new ShowExistsInItineraryScanFailure(scanFeedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowExistsInItineraryScanFailure) && Intrinsics.areEqual(this.scanFeedback, ((ShowExistsInItineraryScanFailure) other).scanFeedback);
        }

        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public int hashCode() {
            return this.scanFeedback.hashCode();
        }

        public String toString() {
            return "ShowExistsInItineraryScanFailure(scanFeedback=" + this.scanFeedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private AddReturnPackageCommand() {
    }

    public /* synthetic */ AddReturnPackageCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
