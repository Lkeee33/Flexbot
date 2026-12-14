package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.aviavailable;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.business.avi.utils.ScanStateAVI;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.AVIInspectionTaskStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AviAvailableContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand;", "", "<init>", "()V", "UserBackPressed", "StartManualInspection", "RestartInspection", "InitializeNaviDialog", "AttachNaviDialog", "DetachNaviDialog", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$InitializeNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$RestartInspection;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$StartManualInspection;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$UserBackPressed;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AviAvailableCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachNaviDialog extends AviAvailableCommand {
        public static final int $stable = 0;
        public static final AttachNaviDialog INSTANCE = new AttachNaviDialog();

        private AttachNaviDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AttachNaviDialog);
        }

        public int hashCode() {
            return 1969221390;
        }

        public String toString() {
            return "AttachNaviDialog";
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DetachNaviDialog extends AviAvailableCommand {
        public static final int $stable = 0;
        public static final DetachNaviDialog INSTANCE = new DetachNaviDialog();

        private DetachNaviDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DetachNaviDialog);
        }

        public int hashCode() {
            return -700821796;
        }

        public String toString() {
            return "DetachNaviDialog";
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$InitializeNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitializeNaviDialog extends AviAvailableCommand {
        public static final int $stable = 0;
        public static final InitializeNaviDialog INSTANCE = new InitializeNaviDialog();

        private InitializeNaviDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof InitializeNaviDialog);
        }

        public int hashCode() {
            return -568572647;
        }

        public String toString() {
            return "InitializeNaviDialog";
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$RestartInspection;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand;", "aviInspectionTaskStatus", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/AVIInspectionTaskStatus;", "scanState", "Lcom/amazon/rabbit/android/dvic/business/avi/utils/ScanStateAVI;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/AVIInspectionTaskStatus;Lcom/amazon/rabbit/android/dvic/business/avi/utils/ScanStateAVI;)V", "getAviInspectionTaskStatus", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/AVIInspectionTaskStatus;", "getScanState", "()Lcom/amazon/rabbit/android/dvic/business/avi/utils/ScanStateAVI;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RestartInspection extends AviAvailableCommand {
        public static final int $stable = 0;
        private final AVIInspectionTaskStatus aviInspectionTaskStatus;
        private final ScanStateAVI scanState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RestartInspection(AVIInspectionTaskStatus aviInspectionTaskStatus, ScanStateAVI scanState) {
            super(null);
            Intrinsics.checkNotNullParameter(aviInspectionTaskStatus, "aviInspectionTaskStatus");
            Intrinsics.checkNotNullParameter(scanState, "scanState");
            this.aviInspectionTaskStatus = aviInspectionTaskStatus;
            this.scanState = scanState;
        }

        public static /* synthetic */ RestartInspection copy$default(RestartInspection restartInspection, AVIInspectionTaskStatus aVIInspectionTaskStatus, ScanStateAVI scanStateAVI, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                aVIInspectionTaskStatus = restartInspection.aviInspectionTaskStatus;
            }
            if ((i2 & 2) != 0) {
                scanStateAVI = restartInspection.scanState;
            }
            return restartInspection.copy(aVIInspectionTaskStatus, scanStateAVI);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AVIInspectionTaskStatus getAviInspectionTaskStatus() {
            return this.aviInspectionTaskStatus;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ScanStateAVI getScanState() {
            return this.scanState;
        }

        public final RestartInspection copy(AVIInspectionTaskStatus aviInspectionTaskStatus, ScanStateAVI scanState) {
            Intrinsics.checkNotNullParameter(aviInspectionTaskStatus, "aviInspectionTaskStatus");
            Intrinsics.checkNotNullParameter(scanState, "scanState");
            return new RestartInspection(aviInspectionTaskStatus, scanState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RestartInspection)) {
                return false;
            }
            RestartInspection restartInspection = (RestartInspection) other;
            return this.aviInspectionTaskStatus == restartInspection.aviInspectionTaskStatus && this.scanState == restartInspection.scanState;
        }

        public final AVIInspectionTaskStatus getAviInspectionTaskStatus() {
            return this.aviInspectionTaskStatus;
        }

        public final ScanStateAVI getScanState() {
            return this.scanState;
        }

        public int hashCode() {
            return this.scanState.hashCode() + (this.aviInspectionTaskStatus.hashCode() * 31);
        }

        public String toString() {
            return "RestartInspection(aviInspectionTaskStatus=" + this.aviInspectionTaskStatus + ", scanState=" + this.scanState + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$StartManualInspection;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartManualInspection extends AviAvailableCommand {
        public static final int $stable = 0;
        public static final StartManualInspection INSTANCE = new StartManualInspection();

        private StartManualInspection() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof StartManualInspection);
        }

        public int hashCode() {
            return -2119946015;
        }

        public String toString() {
            return "StartManualInspection";
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand$UserBackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserBackPressed extends AviAvailableCommand {
        public static final int $stable = 0;
        public static final UserBackPressed INSTANCE = new UserBackPressed();

        private UserBackPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UserBackPressed);
        }

        public int hashCode() {
            return -1418092875;
        }

        public String toString() {
            return "UserBackPressed";
        }
    }

    private AviAvailableCommand() {
    }

    public /* synthetic */ AviAvailableCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
