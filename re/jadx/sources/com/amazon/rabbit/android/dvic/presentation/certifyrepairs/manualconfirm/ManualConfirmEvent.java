package com.amazon.rabbit.android.dvic.presentation.certifyrepairs.manualconfirm;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualConfirmContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent;", "", "<init>", "()V", "ViewResumed", "ViewInitialized", "ConfirmModalAcknowledged", "ConfirmModalCanceled", "NaviDialogConfirmed", "OptionsSubmitted", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$ConfirmModalAcknowledged;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$ConfirmModalCanceled;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$NaviDialogConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$OptionsSubmitted;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$ViewInitialized;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$ViewResumed;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ManualConfirmEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$ConfirmModalAcknowledged;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConfirmModalAcknowledged extends ManualConfirmEvent {
        public static final int $stable = 0;
        public static final ConfirmModalAcknowledged INSTANCE = new ConfirmModalAcknowledged();

        private ConfirmModalAcknowledged() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$ConfirmModalCanceled;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConfirmModalCanceled extends ManualConfirmEvent {
        public static final int $stable = 0;
        public static final ConfirmModalCanceled INSTANCE = new ConfirmModalCanceled();

        private ConfirmModalCanceled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$NaviDialogConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NaviDialogConfirmed extends ManualConfirmEvent {
        public static final int $stable = 0;
        public static final NaviDialogConfirmed INSTANCE = new NaviDialogConfirmed();

        private NaviDialogConfirmed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u0005HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u0005HÆ\u0001J\u0014\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R%\u0010\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$OptionsSubmitted;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent;", "checkListResult", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getCheckListResult", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OptionsSubmitted extends ManualConfirmEvent {
        public static final int $stable = 8;
        private final ArrayList<Boolean> checkListResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptionsSubmitted(ArrayList<Boolean> checkListResult) {
            super(null);
            Intrinsics.checkNotNullParameter(checkListResult, "checkListResult");
            this.checkListResult = checkListResult;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OptionsSubmitted copy$default(OptionsSubmitted optionsSubmitted, ArrayList arrayList, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                arrayList = optionsSubmitted.checkListResult;
            }
            return optionsSubmitted.copy(arrayList);
        }

        public final ArrayList<Boolean> component1() {
            return this.checkListResult;
        }

        public final OptionsSubmitted copy(ArrayList<Boolean> checkListResult) {
            Intrinsics.checkNotNullParameter(checkListResult, "checkListResult");
            return new OptionsSubmitted(checkListResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OptionsSubmitted) && Intrinsics.areEqual(this.checkListResult, ((OptionsSubmitted) other).checkListResult);
        }

        public final ArrayList<Boolean> getCheckListResult() {
            return this.checkListResult;
        }

        public int hashCode() {
            return this.checkListResult.hashCode();
        }

        public String toString() {
            return "OptionsSubmitted(checkListResult=" + this.checkListResult + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$ViewInitialized;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewInitialized extends ManualConfirmEvent {
        public static final int $stable = 0;
        public static final ViewInitialized INSTANCE = new ViewInitialized();

        private ViewInitialized() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent$ViewResumed;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewResumed extends ManualConfirmEvent {
        public static final int $stable = 0;
        public static final ViewResumed INSTANCE = new ViewResumed();

        private ViewResumed() {
            super(null);
        }
    }

    private ManualConfirmEvent() {
    }

    public /* synthetic */ ManualConfirmEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
