package com.amazon.rabbit.returns.business.instationscan;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InStationScanInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent;", "", "<init>", "()V", "Init", "BarcodeScanned", "BackPressed", "ExecuteSwipeToFinishActions", "Complete", "ConnectivityDialogClosed", "ShowGuidanceForManuallyScannedInput", "DisplayConnectivityErrorDialog", "ReportAnIssue", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$BackPressed;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$BarcodeScanned;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$Complete;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$ConnectivityDialogClosed;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$DisplayConnectivityErrorDialog;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$ExecuteSwipeToFinishActions;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$Init;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$ReportAnIssue;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$ShowGuidanceForManuallyScannedInput;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class InStationScanEvent {

    /* JADX INFO: compiled from: InStationScanInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$BackPressed;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent;", "default", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getDefault", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BackPressed extends InStationScanEvent {
        private final Function0<Unit> default;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BackPressed(Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(function0, "default");
            this.default = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BackPressed copy$default(BackPressed backPressed, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                function0 = backPressed.default;
            }
            return backPressed.copy(function0);
        }

        public final Function0<Unit> component1() {
            return this.default;
        }

        public final BackPressed copy(Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "default");
            return new BackPressed(function0);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BackPressed) && Intrinsics.areEqual(this.default, ((BackPressed) other).default);
        }

        public final Function0<Unit> getDefault() {
            return this.default;
        }

        public int hashCode() {
            return this.default.hashCode();
        }

        public String toString() {
            return "BackPressed(default=" + this.default + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: InStationScanInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$BarcodeScanned;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent;", OptionalModuleUtils.BARCODE, "", "<init>", "(Ljava/lang/String;)V", "getBarcode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BarcodeScanned extends InStationScanEvent {
        private final String barcode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BarcodeScanned(String barcode) {
            super(null);
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            this.barcode = barcode;
        }

        public static /* synthetic */ BarcodeScanned copy$default(BarcodeScanned barcodeScanned, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = barcodeScanned.barcode;
            }
            return barcodeScanned.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBarcode() {
            return this.barcode;
        }

        public final BarcodeScanned copy(String barcode) {
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            return new BarcodeScanned(barcode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BarcodeScanned) && Intrinsics.areEqual(this.barcode, ((BarcodeScanned) other).barcode);
        }

        public final String getBarcode() {
            return this.barcode;
        }

        public int hashCode() {
            return this.barcode.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("BarcodeScanned(barcode=", this.barcode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: InStationScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$Complete;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Complete extends InStationScanEvent {
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: InStationScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$ConnectivityDialogClosed;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConnectivityDialogClosed extends InStationScanEvent {
        public static final ConnectivityDialogClosed INSTANCE = new ConnectivityDialogClosed();

        private ConnectivityDialogClosed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: InStationScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$DisplayConnectivityErrorDialog;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisplayConnectivityErrorDialog extends InStationScanEvent {
        public static final DisplayConnectivityErrorDialog INSTANCE = new DisplayConnectivityErrorDialog();

        private DisplayConnectivityErrorDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: InStationScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$ExecuteSwipeToFinishActions;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExecuteSwipeToFinishActions extends InStationScanEvent {
        public static final ExecuteSwipeToFinishActions INSTANCE = new ExecuteSwipeToFinishActions();

        private ExecuteSwipeToFinishActions() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: InStationScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$Init;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends InStationScanEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: InStationScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$ReportAnIssue;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReportAnIssue extends InStationScanEvent {
        public static final ReportAnIssue INSTANCE = new ReportAnIssue();

        private ReportAnIssue() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: InStationScanInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent$ShowGuidanceForManuallyScannedInput;", "Lcom/amazon/rabbit/returns/business/instationscan/InStationScanEvent;", "manuallyEnteredId", "", "<init>", "(Ljava/lang/String;)V", "getManuallyEnteredId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowGuidanceForManuallyScannedInput extends InStationScanEvent {
        private final String manuallyEnteredId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowGuidanceForManuallyScannedInput(String manuallyEnteredId) {
            super(null);
            Intrinsics.checkNotNullParameter(manuallyEnteredId, "manuallyEnteredId");
            this.manuallyEnteredId = manuallyEnteredId;
        }

        public static /* synthetic */ ShowGuidanceForManuallyScannedInput copy$default(ShowGuidanceForManuallyScannedInput showGuidanceForManuallyScannedInput, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = showGuidanceForManuallyScannedInput.manuallyEnteredId;
            }
            return showGuidanceForManuallyScannedInput.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getManuallyEnteredId() {
            return this.manuallyEnteredId;
        }

        public final ShowGuidanceForManuallyScannedInput copy(String manuallyEnteredId) {
            Intrinsics.checkNotNullParameter(manuallyEnteredId, "manuallyEnteredId");
            return new ShowGuidanceForManuallyScannedInput(manuallyEnteredId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowGuidanceForManuallyScannedInput) && Intrinsics.areEqual(this.manuallyEnteredId, ((ShowGuidanceForManuallyScannedInput) other).manuallyEnteredId);
        }

        public final String getManuallyEnteredId() {
            return this.manuallyEnteredId;
        }

        public int hashCode() {
            return this.manuallyEnteredId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ShowGuidanceForManuallyScannedInput(manuallyEnteredId=", this.manuallyEnteredId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private InStationScanEvent() {
    }

    public /* synthetic */ InStationScanEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
