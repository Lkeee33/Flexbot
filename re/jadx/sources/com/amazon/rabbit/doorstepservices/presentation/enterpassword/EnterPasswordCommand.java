package com.amazon.rabbit.doorstepservices.presentation.enterpassword;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.otp.EnterPasswordResult;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterPasswordInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand;", "", "<init>", "()V", "ResendPassword", "ShowPasswordSent", "EnableResendButton", "StartTimer", "ShowNoNetworkModal", "Complete", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$Complete;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$EnableResendButton;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$ResendPassword;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$ShowNoNetworkModal;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$ShowPasswordSent;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$StartTimer;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EnterPasswordCommand {

    /* JADX INFO: compiled from: EnterPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$Complete;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand;", "result", "Lcom/amazon/rabbit/doorstepservices/business/otp/EnterPasswordResult;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/business/otp/EnterPasswordResult;)V", "getResult", "()Lcom/amazon/rabbit/doorstepservices/business/otp/EnterPasswordResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends EnterPasswordCommand {
        private final EnterPasswordResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(EnterPasswordResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, EnterPasswordResult enterPasswordResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                enterPasswordResult = complete.result;
            }
            return complete.copy(enterPasswordResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EnterPasswordResult getResult() {
            return this.result;
        }

        public final Complete copy(EnterPasswordResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.result == ((Complete) other).result;
        }

        public final EnterPasswordResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EnterPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$EnableResendButton;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EnableResendButton extends EnterPasswordCommand {
        public static final EnableResendButton INSTANCE = new EnableResendButton();

        private EnableResendButton() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$ResendPassword;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand;", "message", "Lcom/google/gson/JsonElement;", "<init>", "(Lcom/google/gson/JsonElement;)V", "getMessage", "()Lcom/google/gson/JsonElement;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ResendPassword extends EnterPasswordCommand {
        private final JsonElement message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResendPassword(JsonElement message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ ResendPassword copy$default(ResendPassword resendPassword, JsonElement jsonElement, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                jsonElement = resendPassword.message;
            }
            return resendPassword.copy(jsonElement);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JsonElement getMessage() {
            return this.message;
        }

        public final ResendPassword copy(JsonElement message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ResendPassword(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResendPassword) && Intrinsics.areEqual(this.message, ((ResendPassword) other).message);
        }

        public final JsonElement getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "ResendPassword(message=" + this.message + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EnterPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$ShowNoNetworkModal;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowNoNetworkModal extends EnterPasswordCommand {
        public static final ShowNoNetworkModal INSTANCE = new ShowNoNetworkModal();

        private ShowNoNetworkModal() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$ShowPasswordSent;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowPasswordSent extends EnterPasswordCommand {
        public static final ShowPasswordSent INSTANCE = new ShowPasswordSent();

        private ShowPasswordSent() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand$StartTimer;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordCommand;", "disableOnFinish", "", "duration", "", "<init>", "(ZJ)V", "getDisableOnFinish", "()Z", "getDuration", "()J", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartTimer extends EnterPasswordCommand {
        private final boolean disableOnFinish;
        private final long duration;

        public StartTimer(boolean z2, long j2) {
            super(null);
            this.disableOnFinish = z2;
            this.duration = j2;
        }

        public /* synthetic */ StartTimer(boolean z2, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(z2, (i2 & 2) != 0 ? 60000L : j2);
        }

        public static /* synthetic */ StartTimer copy$default(StartTimer startTimer, boolean z2, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = startTimer.disableOnFinish;
            }
            if ((i2 & 2) != 0) {
                j2 = startTimer.duration;
            }
            return startTimer.copy(z2, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getDisableOnFinish() {
            return this.disableOnFinish;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        public final StartTimer copy(boolean disableOnFinish, long duration) {
            return new StartTimer(disableOnFinish, duration);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartTimer)) {
                return false;
            }
            StartTimer startTimer = (StartTimer) other;
            return this.disableOnFinish == startTimer.disableOnFinish && this.duration == startTimer.duration;
        }

        public final boolean getDisableOnFinish() {
            return this.disableOnFinish;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration) + (Boolean.hashCode(this.disableOnFinish) * 31);
        }

        public String toString() {
            return "StartTimer(disableOnFinish=" + this.disableOnFinish + ", duration=" + this.duration + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private EnterPasswordCommand() {
    }

    public /* synthetic */ EnterPasswordCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
