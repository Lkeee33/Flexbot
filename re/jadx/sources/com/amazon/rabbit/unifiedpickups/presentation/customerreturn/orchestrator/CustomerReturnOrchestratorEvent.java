package com.amazon.rabbit.unifiedpickups.presentation.customerreturn.orchestrator;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.selectexceptionreason.SelectExceptionReasonResult;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.SinglePackageScanResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "", "<init>", "()V", "Initialize", "PackageScanCompleted", "PhotoCaptureCompleted", "PhotoCaptureFailed", "PhotoCaptureBackedOut", "InstructionPrimaryClicked", "InstructionSecondaryClicked", "ReasonSelected", "NoReasonSelected", "BackPressed", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$BackPressed;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$Initialize;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$InstructionPrimaryClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$InstructionSecondaryClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$NoReasonSelected;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$PackageScanCompleted;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$PhotoCaptureBackedOut;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$PhotoCaptureCompleted;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$PhotoCaptureFailed;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$ReasonSelected;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CustomerReturnOrchestratorEvent {

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$BackPressed;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BackPressed extends CustomerReturnOrchestratorEvent {
        public static final BackPressed INSTANCE = new BackPressed();

        private BackPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BackPressed);
        }

        public int hashCode() {
            return -1852604631;
        }

        public String toString() {
            return "BackPressed";
        }
    }

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$Initialize;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends CustomerReturnOrchestratorEvent {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialize);
        }

        public int hashCode() {
            return 585536482;
        }

        public String toString() {
            return "Initialize";
        }
    }

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$InstructionPrimaryClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InstructionPrimaryClicked extends CustomerReturnOrchestratorEvent {
        public static final InstructionPrimaryClicked INSTANCE = new InstructionPrimaryClicked();

        private InstructionPrimaryClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof InstructionPrimaryClicked);
        }

        public int hashCode() {
            return 815375713;
        }

        public String toString() {
            return "InstructionPrimaryClicked";
        }
    }

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$InstructionSecondaryClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InstructionSecondaryClicked extends CustomerReturnOrchestratorEvent {
        public static final InstructionSecondaryClicked INSTANCE = new InstructionSecondaryClicked();

        private InstructionSecondaryClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof InstructionSecondaryClicked);
        }

        public int hashCode() {
            return 601679535;
        }

        public String toString() {
            return "InstructionSecondaryClicked";
        }
    }

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$NoReasonSelected;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NoReasonSelected extends CustomerReturnOrchestratorEvent {
        public static final NoReasonSelected INSTANCE = new NoReasonSelected();

        private NoReasonSelected() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NoReasonSelected);
        }

        public int hashCode() {
            return 708598770;
        }

        public String toString() {
            return "NoReasonSelected";
        }
    }

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$PackageScanCompleted;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "singlePackageScanResult", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult;", "<init>", "(Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult;)V", "getSinglePackageScanResult", "()Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PackageScanCompleted extends CustomerReturnOrchestratorEvent {
        private final SinglePackageScanResult singlePackageScanResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageScanCompleted(SinglePackageScanResult singlePackageScanResult) {
            super(null);
            Intrinsics.checkNotNullParameter(singlePackageScanResult, "singlePackageScanResult");
            this.singlePackageScanResult = singlePackageScanResult;
        }

        public static /* synthetic */ PackageScanCompleted copy$default(PackageScanCompleted packageScanCompleted, SinglePackageScanResult singlePackageScanResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                singlePackageScanResult = packageScanCompleted.singlePackageScanResult;
            }
            return packageScanCompleted.copy(singlePackageScanResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SinglePackageScanResult getSinglePackageScanResult() {
            return this.singlePackageScanResult;
        }

        public final PackageScanCompleted copy(SinglePackageScanResult singlePackageScanResult) {
            Intrinsics.checkNotNullParameter(singlePackageScanResult, "singlePackageScanResult");
            return new PackageScanCompleted(singlePackageScanResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageScanCompleted) && Intrinsics.areEqual(this.singlePackageScanResult, ((PackageScanCompleted) other).singlePackageScanResult);
        }

        public final SinglePackageScanResult getSinglePackageScanResult() {
            return this.singlePackageScanResult;
        }

        public int hashCode() {
            return this.singlePackageScanResult.hashCode();
        }

        public String toString() {
            return "PackageScanCompleted(singlePackageScanResult=" + this.singlePackageScanResult + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$PhotoCaptureBackedOut;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "scanResults", "", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult;", "<init>", "(Ljava/util/List;)V", "getScanResults", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PhotoCaptureBackedOut extends CustomerReturnOrchestratorEvent {
        private final List<SinglePackageScanResult> scanResults;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoCaptureBackedOut(List<SinglePackageScanResult> scanResults) {
            super(null);
            Intrinsics.checkNotNullParameter(scanResults, "scanResults");
            this.scanResults = scanResults;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PhotoCaptureBackedOut copy$default(PhotoCaptureBackedOut photoCaptureBackedOut, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = photoCaptureBackedOut.scanResults;
            }
            return photoCaptureBackedOut.copy(list);
        }

        public final List<SinglePackageScanResult> component1() {
            return this.scanResults;
        }

        public final PhotoCaptureBackedOut copy(List<SinglePackageScanResult> scanResults) {
            Intrinsics.checkNotNullParameter(scanResults, "scanResults");
            return new PhotoCaptureBackedOut(scanResults);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoCaptureBackedOut) && Intrinsics.areEqual(this.scanResults, ((PhotoCaptureBackedOut) other).scanResults);
        }

        public final List<SinglePackageScanResult> getScanResults() {
            return this.scanResults;
        }

        public int hashCode() {
            return this.scanResults.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("PhotoCaptureBackedOut(scanResults=", CrashDetailKeys.CLOSED_PARENTHESIS, this.scanResults);
        }
    }

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$PhotoCaptureCompleted;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "scanResults", "", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult;", "<init>", "(Ljava/util/List;)V", "getScanResults", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PhotoCaptureCompleted extends CustomerReturnOrchestratorEvent {
        private final List<SinglePackageScanResult> scanResults;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoCaptureCompleted(List<SinglePackageScanResult> scanResults) {
            super(null);
            Intrinsics.checkNotNullParameter(scanResults, "scanResults");
            this.scanResults = scanResults;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PhotoCaptureCompleted copy$default(PhotoCaptureCompleted photoCaptureCompleted, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = photoCaptureCompleted.scanResults;
            }
            return photoCaptureCompleted.copy(list);
        }

        public final List<SinglePackageScanResult> component1() {
            return this.scanResults;
        }

        public final PhotoCaptureCompleted copy(List<SinglePackageScanResult> scanResults) {
            Intrinsics.checkNotNullParameter(scanResults, "scanResults");
            return new PhotoCaptureCompleted(scanResults);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoCaptureCompleted) && Intrinsics.areEqual(this.scanResults, ((PhotoCaptureCompleted) other).scanResults);
        }

        public final List<SinglePackageScanResult> getScanResults() {
            return this.scanResults;
        }

        public int hashCode() {
            return this.scanResults.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("PhotoCaptureCompleted(scanResults=", CrashDetailKeys.CLOSED_PARENTHESIS, this.scanResults);
        }
    }

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$PhotoCaptureFailed;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "scanResults", "", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult;", "<init>", "(Ljava/util/List;)V", "getScanResults", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PhotoCaptureFailed extends CustomerReturnOrchestratorEvent {
        private final List<SinglePackageScanResult> scanResults;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoCaptureFailed(List<SinglePackageScanResult> scanResults) {
            super(null);
            Intrinsics.checkNotNullParameter(scanResults, "scanResults");
            this.scanResults = scanResults;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PhotoCaptureFailed copy$default(PhotoCaptureFailed photoCaptureFailed, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = photoCaptureFailed.scanResults;
            }
            return photoCaptureFailed.copy(list);
        }

        public final List<SinglePackageScanResult> component1() {
            return this.scanResults;
        }

        public final PhotoCaptureFailed copy(List<SinglePackageScanResult> scanResults) {
            Intrinsics.checkNotNullParameter(scanResults, "scanResults");
            return new PhotoCaptureFailed(scanResults);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoCaptureFailed) && Intrinsics.areEqual(this.scanResults, ((PhotoCaptureFailed) other).scanResults);
        }

        public final List<SinglePackageScanResult> getScanResults() {
            return this.scanResults;
        }

        public int hashCode() {
            return this.scanResults.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("PhotoCaptureFailed(scanResults=", CrashDetailKeys.CLOSED_PARENTHESIS, this.scanResults);
        }
    }

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent$ReasonSelected;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorEvent;", "result", "Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonResult;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonResult;)V", "getResult", "()Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReasonSelected extends CustomerReturnOrchestratorEvent {
        private final SelectExceptionReasonResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReasonSelected(SelectExceptionReasonResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ ReasonSelected copy$default(ReasonSelected reasonSelected, SelectExceptionReasonResult selectExceptionReasonResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectExceptionReasonResult = reasonSelected.result;
            }
            return reasonSelected.copy(selectExceptionReasonResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SelectExceptionReasonResult getResult() {
            return this.result;
        }

        public final ReasonSelected copy(SelectExceptionReasonResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new ReasonSelected(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReasonSelected) && Intrinsics.areEqual(this.result, ((ReasonSelected) other).result);
        }

        public final SelectExceptionReasonResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "ReasonSelected(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private CustomerReturnOrchestratorEvent() {
    }

    public /* synthetic */ CustomerReturnOrchestratorEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
