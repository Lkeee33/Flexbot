package com.amazon.rabbit.android.onroad.pickupalertconfirmation;

import androidx.annotation.StringRes;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent;", "", "<init>", "()V", "LaunchScreen", "AlertConfirmButtonClicked", "AlertHandleComplete", "CloseButtonClicked", "AlertHandleFailed", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent$AlertConfirmButtonClicked;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent$AlertHandleComplete;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent$AlertHandleFailed;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent$CloseButtonClicked;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent$LaunchScreen;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CubeOutAlertConfirmationEvent {

    /* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent$AlertConfirmButtonClicked;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AlertConfirmButtonClicked extends CubeOutAlertConfirmationEvent {
        public static final AlertConfirmButtonClicked INSTANCE = new AlertConfirmButtonClicked();

        private AlertConfirmButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent$AlertHandleComplete;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AlertHandleComplete extends CubeOutAlertConfirmationEvent {
        public static final AlertHandleComplete INSTANCE = new AlertHandleComplete();

        private AlertHandleComplete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent$AlertHandleFailed;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent;", "errorMessage", "", "<init>", "(I)V", "getErrorMessage", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AlertHandleFailed extends CubeOutAlertConfirmationEvent {
        private final int errorMessage;

        public AlertHandleFailed(@StringRes int i2) {
            super(null);
            this.errorMessage = i2;
        }

        public static /* synthetic */ AlertHandleFailed copy$default(AlertHandleFailed alertHandleFailed, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = alertHandleFailed.errorMessage;
            }
            return alertHandleFailed.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getErrorMessage() {
            return this.errorMessage;
        }

        public final AlertHandleFailed copy(@StringRes int errorMessage) {
            return new AlertHandleFailed(errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AlertHandleFailed) && this.errorMessage == ((AlertHandleFailed) other).errorMessage;
        }

        public final int getErrorMessage() {
            return this.errorMessage;
        }

        public int hashCode() {
            return Integer.hashCode(this.errorMessage);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.errorMessage, "AlertHandleFailed(errorMessage=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent$CloseButtonClicked;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseButtonClicked extends CubeOutAlertConfirmationEvent {
        public static final CloseButtonClicked INSTANCE = new CloseButtonClicked();

        private CloseButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent$LaunchScreen;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertConfirmationEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchScreen extends CubeOutAlertConfirmationEvent {
        public static final LaunchScreen INSTANCE = new LaunchScreen();

        private LaunchScreen() {
            super(null);
        }
    }

    private CubeOutAlertConfirmationEvent() {
    }

    public /* synthetic */ CubeOutAlertConfirmationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
