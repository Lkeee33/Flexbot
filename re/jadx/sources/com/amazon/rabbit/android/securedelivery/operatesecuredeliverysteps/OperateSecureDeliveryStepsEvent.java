package com.amazon.rabbit.android.securedelivery.operatesecuredeliverysteps;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperateSecureDeliveryStepsInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/operatesecuredeliverysteps/OperateSecureDeliveryStepsEvent;", "", "<init>", "()V", "ButtonClicked", "Lcom/amazon/rabbit/android/securedelivery/operatesecuredeliverysteps/OperateSecureDeliveryStepsEvent$ButtonClicked;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OperateSecureDeliveryStepsEvent {

    /* JADX INFO: compiled from: OperateSecureDeliveryStepsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/operatesecuredeliverysteps/OperateSecureDeliveryStepsEvent$ButtonClicked;", "Lcom/amazon/rabbit/android/securedelivery/operatesecuredeliverysteps/OperateSecureDeliveryStepsEvent;", "selectedAction", "Lcom/amazon/rabbit/android/securedelivery/operatesecuredeliverysteps/SelectedAction;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/operatesecuredeliverysteps/SelectedAction;)V", "getSelectedAction", "()Lcom/amazon/rabbit/android/securedelivery/operatesecuredeliverysteps/SelectedAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ButtonClicked extends OperateSecureDeliveryStepsEvent {
        private final SelectedAction selectedAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ButtonClicked(SelectedAction selectedAction) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedAction, "selectedAction");
            this.selectedAction = selectedAction;
        }

        public static /* synthetic */ ButtonClicked copy$default(ButtonClicked buttonClicked, SelectedAction selectedAction, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectedAction = buttonClicked.selectedAction;
            }
            return buttonClicked.copy(selectedAction);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SelectedAction getSelectedAction() {
            return this.selectedAction;
        }

        public final ButtonClicked copy(SelectedAction selectedAction) {
            Intrinsics.checkNotNullParameter(selectedAction, "selectedAction");
            return new ButtonClicked(selectedAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ButtonClicked) && this.selectedAction == ((ButtonClicked) other).selectedAction;
        }

        public final SelectedAction getSelectedAction() {
            return this.selectedAction;
        }

        public int hashCode() {
            return this.selectedAction.hashCode();
        }

        public String toString() {
            return "ButtonClicked(selectedAction=" + this.selectedAction + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private OperateSecureDeliveryStepsEvent() {
    }

    public /* synthetic */ OperateSecureDeliveryStepsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
