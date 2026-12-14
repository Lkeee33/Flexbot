package com.amazon.rabbit.android.onroad.pickupalertconfirmation;

import androidx.annotation.StringRes;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand;", "", "<init>", "()V", "ProcessAlert", "CloseAlertConfirmation", "ShowLoadingDialog", "CloseLoadingDialog", "PostErrorNotification", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand$CloseAlertConfirmation;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand$CloseLoadingDialog;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand$PostErrorNotification;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand$ProcessAlert;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand$ShowLoadingDialog;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CubeOutAlertCommand {

    /* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand$CloseAlertConfirmation;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand;", "result", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/AlertConfirmationResult;", "<init>", "(Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/AlertConfirmationResult;)V", "getResult", "()Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/AlertConfirmationResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CloseAlertConfirmation extends CubeOutAlertCommand {
        private final AlertConfirmationResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CloseAlertConfirmation(AlertConfirmationResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ CloseAlertConfirmation copy$default(CloseAlertConfirmation closeAlertConfirmation, AlertConfirmationResult alertConfirmationResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                alertConfirmationResult = closeAlertConfirmation.result;
            }
            return closeAlertConfirmation.copy(alertConfirmationResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AlertConfirmationResult getResult() {
            return this.result;
        }

        public final CloseAlertConfirmation copy(AlertConfirmationResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new CloseAlertConfirmation(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CloseAlertConfirmation) && this.result == ((CloseAlertConfirmation) other).result;
        }

        public final AlertConfirmationResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "CloseAlertConfirmation(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand$CloseLoadingDialog;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseLoadingDialog extends CubeOutAlertCommand {
        public static final CloseLoadingDialog INSTANCE = new CloseLoadingDialog();

        private CloseLoadingDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand$PostErrorNotification;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand;", "errorMessage", "", "<init>", "(I)V", "getErrorMessage", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PostErrorNotification extends CubeOutAlertCommand {
        private final int errorMessage;

        public PostErrorNotification(@StringRes int i2) {
            super(null);
            this.errorMessage = i2;
        }

        public static /* synthetic */ PostErrorNotification copy$default(PostErrorNotification postErrorNotification, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = postErrorNotification.errorMessage;
            }
            return postErrorNotification.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getErrorMessage() {
            return this.errorMessage;
        }

        public final PostErrorNotification copy(@StringRes int errorMessage) {
            return new PostErrorNotification(errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PostErrorNotification) && this.errorMessage == ((PostErrorNotification) other).errorMessage;
        }

        public final int getErrorMessage() {
            return this.errorMessage;
        }

        public int hashCode() {
            return Integer.hashCode(this.errorMessage);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.errorMessage, "PostErrorNotification(errorMessage=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand$ProcessAlert;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ProcessAlert extends CubeOutAlertCommand {
        public static final ProcessAlert INSTANCE = new ProcessAlert();

        private ProcessAlert() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CubeOutAlertConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand$ShowLoadingDialog;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowLoadingDialog extends CubeOutAlertCommand {
        public static final ShowLoadingDialog INSTANCE = new ShowLoadingDialog();

        private ShowLoadingDialog() {
            super(null);
        }
    }

    private CubeOutAlertCommand() {
    }

    public /* synthetic */ CubeOutAlertCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
