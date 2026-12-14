package com.amazon.rabbit.android.presentation.autoassign.confirmscan;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.bric.ScanFeedback;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignConfirmScanInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand;", "", "<init>", "()V", "ProcessBarCode", "Complete", "RejectScan", "AttachManualEntryScreen", "LaunchMissingCartReport", "RouteOverridden", "AttachRouteUnassignedScreen", "PickupBlocked", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$AttachManualEntryScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$AttachRouteUnassignedScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$LaunchMissingCartReport;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$PickupBlocked;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$ProcessBarCode;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$RejectScan;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$RouteOverridden;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AutoAssignConfirmScanCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AutoAssignConfirmScanInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$AttachManualEntryScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachManualEntryScreen extends AutoAssignConfirmScanCommand {
        public static final int $stable = 0;
        public static final AttachManualEntryScreen INSTANCE = new AttachManualEntryScreen();

        private AttachManualEntryScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignConfirmScanInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$AttachRouteUnassignedScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachRouteUnassignedScreen extends AutoAssignConfirmScanCommand {
        public static final int $stable = 0;
        public static final AttachRouteUnassignedScreen INSTANCE = new AttachRouteUnassignedScreen();

        private AttachRouteUnassignedScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignConfirmScanInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand;", "result", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getResult$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "component1$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends AutoAssignConfirmScanCommand {
        public static final int $stable = 8;
        private final ScanFeedback result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ScanFeedback result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = complete.result;
            }
            return complete.copy(scanFeedback);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final ScanFeedback getResult() {
            return this.result;
        }

        public final Complete copy(ScanFeedback result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final ScanFeedback getResult$app_StandaloneDefaultPermProdRelease() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AutoAssignConfirmScanInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$LaunchMissingCartReport;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchMissingCartReport extends AutoAssignConfirmScanCommand {
        public static final int $stable = 0;
        public static final LaunchMissingCartReport INSTANCE = new LaunchMissingCartReport();

        private LaunchMissingCartReport() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignConfirmScanInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$PickupBlocked;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PickupBlocked extends AutoAssignConfirmScanCommand {
        public static final int $stable = 0;
        public static final PickupBlocked INSTANCE = new PickupBlocked();

        private PickupBlocked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignConfirmScanInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$ProcessBarCode;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand;", "barCode", "", "<init>", "(Ljava/lang/String;)V", "getBarCode$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "component1", "component1$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProcessBarCode extends AutoAssignConfirmScanCommand {
        public static final int $stable = 0;
        private final String barCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProcessBarCode(String barCode) {
            super(null);
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            this.barCode = barCode;
        }

        public static /* synthetic */ ProcessBarCode copy$default(ProcessBarCode processBarCode, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = processBarCode.barCode;
            }
            return processBarCode.copy(str);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getBarCode() {
            return this.barCode;
        }

        public final ProcessBarCode copy(String barCode) {
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            return new ProcessBarCode(barCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProcessBarCode) && Intrinsics.areEqual(this.barCode, ((ProcessBarCode) other).barCode);
        }

        public final String getBarCode$app_StandaloneDefaultPermProdRelease() {
            return this.barCode;
        }

        public int hashCode() {
            return this.barCode.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ProcessBarCode(barCode=", this.barCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AutoAssignConfirmScanInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$RejectScan;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand;", "result", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", OptionalModuleUtils.BARCODE, "", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;Ljava/lang/String;)V", "getResult$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "getBarcode", "()Ljava/lang/String;", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RejectScan extends AutoAssignConfirmScanCommand {
        public static final int $stable = 8;
        private final String barcode;
        private final ScanFeedback result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RejectScan(ScanFeedback result, String barcode) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            this.result = result;
            this.barcode = barcode;
        }

        public static /* synthetic */ RejectScan copy$default(RejectScan rejectScan, ScanFeedback scanFeedback, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = rejectScan.result;
            }
            if ((i2 & 2) != 0) {
                str = rejectScan.barcode;
            }
            return rejectScan.copy(scanFeedback, str);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final ScanFeedback getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBarcode() {
            return this.barcode;
        }

        public final RejectScan copy(ScanFeedback result, String barcode) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            return new RejectScan(result, barcode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RejectScan)) {
                return false;
            }
            RejectScan rejectScan = (RejectScan) other;
            return Intrinsics.areEqual(this.result, rejectScan.result) && Intrinsics.areEqual(this.barcode, rejectScan.barcode);
        }

        public final String getBarcode() {
            return this.barcode;
        }

        public final ScanFeedback getResult$app_StandaloneDefaultPermProdRelease() {
            return this.result;
        }

        public int hashCode() {
            return this.barcode.hashCode() + (this.result.hashCode() * 31);
        }

        public String toString() {
            return "RejectScan(result=" + this.result + ", barcode=" + this.barcode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AutoAssignConfirmScanInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand$RouteOverridden;", "Lcom/amazon/rabbit/android/presentation/autoassign/confirmscan/AutoAssignConfirmScanCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RouteOverridden extends AutoAssignConfirmScanCommand {
        public static final int $stable = 0;
        public static final RouteOverridden INSTANCE = new RouteOverridden();

        private RouteOverridden() {
            super(null);
        }
    }

    private AutoAssignConfirmScanCommand() {
    }

    public /* synthetic */ AutoAssignConfirmScanCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
