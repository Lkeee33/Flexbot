package com.amazon.rabbit.android.forwardnode.presentation.scanroute;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.bric.ScanFeedback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand;", "", "<init>", "()V", "Complete", "ShowAssignmentErrorToaster", "ShowNetworkOfflineToaster", "ShowRouteAlreadyAssignedToaster", "ShowInvalidRouteIdToaster", "UpdateScanner", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$Complete;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$ShowAssignmentErrorToaster;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$ShowInvalidRouteIdToaster;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$ShowNetworkOfflineToaster;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$ShowRouteAlreadyAssignedToaster;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$UpdateScanner;", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanRouteQRCodeCommand {

    /* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$Complete;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand;", "result", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeResult;", "<init>", "(Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeResult;)V", "getResult", "()Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ScanRouteQRCodeCommand {
        private final ScanRouteQRCodeResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ScanRouteQRCodeResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ScanRouteQRCodeResult scanRouteQRCodeResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanRouteQRCodeResult = complete.result;
            }
            return complete.copy(scanRouteQRCodeResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanRouteQRCodeResult getResult() {
            return this.result;
        }

        public final Complete copy(ScanRouteQRCodeResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final ScanRouteQRCodeResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$ShowAssignmentErrorToaster;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowAssignmentErrorToaster extends ScanRouteQRCodeCommand {
        public static final ShowAssignmentErrorToaster INSTANCE = new ShowAssignmentErrorToaster();

        private ShowAssignmentErrorToaster() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$ShowInvalidRouteIdToaster;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowInvalidRouteIdToaster extends ScanRouteQRCodeCommand {
        public static final ShowInvalidRouteIdToaster INSTANCE = new ShowInvalidRouteIdToaster();

        private ShowInvalidRouteIdToaster() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$ShowNetworkOfflineToaster;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowNetworkOfflineToaster extends ScanRouteQRCodeCommand {
        public static final ShowNetworkOfflineToaster INSTANCE = new ShowNetworkOfflineToaster();

        private ShowNetworkOfflineToaster() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$ShowRouteAlreadyAssignedToaster;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowRouteAlreadyAssignedToaster extends ScanRouteQRCodeCommand {
        public static final ShowRouteAlreadyAssignedToaster INSTANCE = new ShowRouteAlreadyAssignedToaster();

        private ShowRouteAlreadyAssignedToaster() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand$UpdateScanner;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeCommand;", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getScanFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateScanner extends ScanRouteQRCodeCommand {
        private final ScanFeedback scanFeedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateScanner(ScanFeedback scanFeedback) {
            super(null);
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            this.scanFeedback = scanFeedback;
        }

        public static /* synthetic */ UpdateScanner copy$default(UpdateScanner updateScanner, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = updateScanner.scanFeedback;
            }
            return updateScanner.copy(scanFeedback);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public final UpdateScanner copy(ScanFeedback scanFeedback) {
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            return new UpdateScanner(scanFeedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateScanner) && Intrinsics.areEqual(this.scanFeedback, ((UpdateScanner) other).scanFeedback);
        }

        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public int hashCode() {
            return this.scanFeedback.hashCode();
        }

        public String toString() {
            return "UpdateScanner(scanFeedback=" + this.scanFeedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScanRouteQRCodeCommand() {
    }

    public /* synthetic */ ScanRouteQRCodeCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
