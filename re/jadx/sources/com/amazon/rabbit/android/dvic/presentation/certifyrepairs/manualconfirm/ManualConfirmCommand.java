package com.amazon.rabbit.android.dvic.presentation.certifyrepairs.manualconfirm;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.dialog.modal.ModalContract;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualConfirmContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand;", "", "<init>", "()V", "InitializeNaviDialog", "AttachNaviDialog", "ShowConfirmDialog", "DismissConfirmDialog", "DetachNaviDialog", "DispatchOptions", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$DismissConfirmDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$DispatchOptions;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$InitializeNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$ShowConfirmDialog;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ManualConfirmCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachNaviDialog extends ManualConfirmCommand {
        public static final int $stable = 0;
        public static final AttachNaviDialog INSTANCE = new AttachNaviDialog();

        private AttachNaviDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachNaviDialog extends ManualConfirmCommand {
        public static final int $stable = 0;
        public static final DetachNaviDialog INSTANCE = new DetachNaviDialog();

        private DetachNaviDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$DismissConfirmDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DismissConfirmDialog extends ManualConfirmCommand {
        public static final int $stable = 0;
        public static final DismissConfirmDialog INSTANCE = new DismissConfirmDialog();

        private DismissConfirmDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0007HÆ\u0003J1\u0010\u0010\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R%\u0010\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$DispatchOptions;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand;", "checkListResult", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "taskStatus", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/TaskStatus;", "<init>", "(Ljava/util/ArrayList;Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/TaskStatus;)V", "getCheckListResult", "()Ljava/util/ArrayList;", "getTaskStatus", "()Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/TaskStatus;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DispatchOptions extends ManualConfirmCommand {
        public static final int $stable = 8;
        private final ArrayList<Boolean> checkListResult;
        private final TaskStatus taskStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DispatchOptions(ArrayList<Boolean> checkListResult, TaskStatus taskStatus) {
            super(null);
            Intrinsics.checkNotNullParameter(checkListResult, "checkListResult");
            Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
            this.checkListResult = checkListResult;
            this.taskStatus = taskStatus;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DispatchOptions copy$default(DispatchOptions dispatchOptions, ArrayList arrayList, TaskStatus taskStatus, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                arrayList = dispatchOptions.checkListResult;
            }
            if ((i2 & 2) != 0) {
                taskStatus = dispatchOptions.taskStatus;
            }
            return dispatchOptions.copy(arrayList, taskStatus);
        }

        public final ArrayList<Boolean> component1() {
            return this.checkListResult;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TaskStatus getTaskStatus() {
            return this.taskStatus;
        }

        public final DispatchOptions copy(ArrayList<Boolean> checkListResult, TaskStatus taskStatus) {
            Intrinsics.checkNotNullParameter(checkListResult, "checkListResult");
            Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
            return new DispatchOptions(checkListResult, taskStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DispatchOptions)) {
                return false;
            }
            DispatchOptions dispatchOptions = (DispatchOptions) other;
            return Intrinsics.areEqual(this.checkListResult, dispatchOptions.checkListResult) && this.taskStatus == dispatchOptions.taskStatus;
        }

        public final ArrayList<Boolean> getCheckListResult() {
            return this.checkListResult;
        }

        public final TaskStatus getTaskStatus() {
            return this.taskStatus;
        }

        public int hashCode() {
            return this.taskStatus.hashCode() + (this.checkListResult.hashCode() * 31);
        }

        public String toString() {
            return "DispatchOptions(checkListResult=" + this.checkListResult + ", taskStatus=" + this.taskStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$InitializeNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InitializeNaviDialog extends ManualConfirmCommand {
        public static final int $stable = 0;
        public static final InitializeNaviDialog INSTANCE = new InitializeNaviDialog();

        private InitializeNaviDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand$ShowConfirmDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmCommand;", "modalContract", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalContract;)V", "getModalContract", "()Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowConfirmDialog extends ManualConfirmCommand {
        public static final int $stable = ModalContract.$stable;
        private final ModalContract modalContract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowConfirmDialog(ModalContract modalContract) {
            super(null);
            Intrinsics.checkNotNullParameter(modalContract, "modalContract");
            this.modalContract = modalContract;
        }

        public static /* synthetic */ ShowConfirmDialog copy$default(ShowConfirmDialog showConfirmDialog, ModalContract modalContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                modalContract = showConfirmDialog.modalContract;
            }
            return showConfirmDialog.copy(modalContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ModalContract getModalContract() {
            return this.modalContract;
        }

        public final ShowConfirmDialog copy(ModalContract modalContract) {
            Intrinsics.checkNotNullParameter(modalContract, "modalContract");
            return new ShowConfirmDialog(modalContract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowConfirmDialog) && Intrinsics.areEqual(this.modalContract, ((ShowConfirmDialog) other).modalContract);
        }

        public final ModalContract getModalContract() {
            return this.modalContract;
        }

        public int hashCode() {
            return this.modalContract.hashCode();
        }

        public String toString() {
            return "ShowConfirmDialog(modalContract=" + this.modalContract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ManualConfirmCommand() {
    }

    public /* synthetic */ ManualConfirmCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
