package com.amazon.rabbit.android.securedelivery.performsecuredeliverystep;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformSecureDeliveryStepInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepCommand$Complete;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformSecureDeliveryStepCommand {

    /* JADX INFO: compiled from: PerformSecureDeliveryStepInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepCommand$Complete;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepCommand;", "selectedAction", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepSelectedAction;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepSelectedAction;)V", "getSelectedAction$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepSelectedAction;", "component1", "component1$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends PerformSecureDeliveryStepCommand {
        private final PerformSecureDeliveryStepSelectedAction selectedAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(PerformSecureDeliveryStepSelectedAction selectedAction) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedAction, "selectedAction");
            this.selectedAction = selectedAction;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, PerformSecureDeliveryStepSelectedAction performSecureDeliveryStepSelectedAction, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                performSecureDeliveryStepSelectedAction = complete.selectedAction;
            }
            return complete.copy(performSecureDeliveryStepSelectedAction);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final PerformSecureDeliveryStepSelectedAction getSelectedAction() {
            return this.selectedAction;
        }

        public final Complete copy(PerformSecureDeliveryStepSelectedAction selectedAction) {
            Intrinsics.checkNotNullParameter(selectedAction, "selectedAction");
            return new Complete(selectedAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.selectedAction == ((Complete) other).selectedAction;
        }

        public final PerformSecureDeliveryStepSelectedAction getSelectedAction$RabbitAndroidSecureDelivery_release() {
            return this.selectedAction;
        }

        public int hashCode() {
            return this.selectedAction.hashCode();
        }

        public String toString() {
            return "Complete(selectedAction=" + this.selectedAction + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PerformSecureDeliveryStepCommand() {
    }

    public /* synthetic */ PerformSecureDeliveryStepCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
