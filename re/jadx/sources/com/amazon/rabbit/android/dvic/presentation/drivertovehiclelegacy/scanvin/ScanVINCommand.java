package com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.scanvin;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.models.ScannedBarCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.bric.ScanFeedback;
import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanVINInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand;", "", "<init>", "()V", "ProcessBarCode", "Complete", "SetFeedback", "CancelScan", "AttachEnterVIN", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand$AttachEnterVIN;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand$CancelScan;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand$Complete;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand$ProcessBarCode;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand$SetFeedback;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanVINCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ScanVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand$AttachEnterVIN;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachEnterVIN extends ScanVINCommand {
        public static final int $stable = 0;
        public static final AttachEnterVIN INSTANCE = new AttachEnterVIN();

        private AttachEnterVIN() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AttachEnterVIN);
        }

        public int hashCode() {
            return 906887605;
        }

        public String toString() {
            return "AttachEnterVIN";
        }
    }

    /* JADX INFO: compiled from: ScanVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand$CancelScan;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CancelScan extends ScanVINCommand {
        public static final int $stable = 0;
        public static final CancelScan INSTANCE = new CancelScan();

        private CancelScan() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CancelScan);
        }

        public int hashCode() {
            return -1980249916;
        }

        public String toString() {
            return "CancelScan";
        }
    }

    /* JADX INFO: compiled from: ScanVINInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand$Complete;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand;", "result", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "barCode", "Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;)V", "getResult$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "getBarCode", "()Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "component1", "component1$RabbitDriverToVehicle_Android_release", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ScanVINCommand {
        public static final int $stable = 8;
        private final ScannedBarCode barCode;
        private final ScanFeedback result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ScanFeedback result, ScannedBarCode barCode) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            this.result = result;
            this.barCode = barCode;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ScanFeedback scanFeedback, ScannedBarCode scannedBarCode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = complete.result;
            }
            if ((i2 & 2) != 0) {
                scannedBarCode = complete.barCode;
            }
            return complete.copy(scanFeedback, scannedBarCode);
        }

        /* JADX INFO: renamed from: component1$RabbitDriverToVehicle_Android_release, reason: from getter */
        public final ScanFeedback getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public final Complete copy(ScanFeedback result, ScannedBarCode barCode) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            return new Complete(result, barCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Complete)) {
                return false;
            }
            Complete complete = (Complete) other;
            return Intrinsics.areEqual(this.result, complete.result) && Intrinsics.areEqual(this.barCode, complete.barCode);
        }

        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public final ScanFeedback getResult$RabbitDriverToVehicle_Android_release() {
            return this.result;
        }

        public int hashCode() {
            return this.barCode.hashCode() + (this.result.hashCode() * 31);
        }

        public String toString() {
            return "Complete(result=" + this.result + ", barCode=" + this.barCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand$ProcessBarCode;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand;", "barCode", "Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "<init>", "(Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;)V", "getBarCode$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "component1", "component1$RabbitDriverToVehicle_Android_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProcessBarCode extends ScanVINCommand {
        public static final int $stable = 0;
        private final ScannedBarCode barCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProcessBarCode(ScannedBarCode barCode) {
            super(null);
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            this.barCode = barCode;
        }

        public static /* synthetic */ ProcessBarCode copy$default(ProcessBarCode processBarCode, ScannedBarCode scannedBarCode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scannedBarCode = processBarCode.barCode;
            }
            return processBarCode.copy(scannedBarCode);
        }

        /* JADX INFO: renamed from: component1$RabbitDriverToVehicle_Android_release, reason: from getter */
        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public final ProcessBarCode copy(ScannedBarCode barCode) {
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            return new ProcessBarCode(barCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProcessBarCode) && Intrinsics.areEqual(this.barCode, ((ProcessBarCode) other).barCode);
        }

        public final ScannedBarCode getBarCode$RabbitDriverToVehicle_Android_release() {
            return this.barCode;
        }

        public int hashCode() {
            return this.barCode.hashCode();
        }

        public String toString() {
            return "ProcessBarCode(barCode=" + this.barCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanVINInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand$SetFeedback;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINCommand;", Workflow.FEEDBACK, "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getFeedback$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "component1$RabbitDriverToVehicle_Android_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SetFeedback extends ScanVINCommand {
        public static final int $stable = 8;
        private final ScanFeedback feedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetFeedback(ScanFeedback feedback) {
            super(null);
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            this.feedback = feedback;
        }

        public static /* synthetic */ SetFeedback copy$default(SetFeedback setFeedback, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = setFeedback.feedback;
            }
            return setFeedback.copy(scanFeedback);
        }

        /* JADX INFO: renamed from: component1$RabbitDriverToVehicle_Android_release, reason: from getter */
        public final ScanFeedback getFeedback() {
            return this.feedback;
        }

        public final SetFeedback copy(ScanFeedback feedback) {
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            return new SetFeedback(feedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetFeedback) && Intrinsics.areEqual(this.feedback, ((SetFeedback) other).feedback);
        }

        public final ScanFeedback getFeedback$RabbitDriverToVehicle_Android_release() {
            return this.feedback;
        }

        public int hashCode() {
            return this.feedback.hashCode();
        }

        public String toString() {
            return "SetFeedback(feedback=" + this.feedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScanVINCommand() {
    }

    public /* synthetic */ ScanVINCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
