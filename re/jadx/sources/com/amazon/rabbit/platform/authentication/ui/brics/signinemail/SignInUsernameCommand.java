package com.amazon.rabbit.platform.authentication.ui.brics.signinemail;

import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.authentication.ui.brics.signinemail.models.SignInUsernameOutputWorkflowType;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SignInUsernameInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand;", "", "<init>", "()V", "ValidateContinue", "Continue", "StartSignUp", "AutoLogin", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand$AutoLogin;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand$Continue;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand$StartSignUp;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand$ValidateContinue;", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SignInUsernameCommand {

    /* JADX INFO: compiled from: SignInUsernameInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand$AutoLogin;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand;", "<init>", "()V", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AutoLogin extends SignInUsernameCommand {
        public static final AutoLogin INSTANCE = new AutoLogin();

        private AutoLogin() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SignInUsernameInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand$Continue;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand;", HintConstants.AUTOFILL_HINT_USERNAME, "", "workflowType", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/models/SignInUsernameOutputWorkflowType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/models/SignInUsernameOutputWorkflowType;)V", "getUsername", "()Ljava/lang/String;", "getWorkflowType", "()Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/models/SignInUsernameOutputWorkflowType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Continue extends SignInUsernameCommand {
        private final String username;
        private final SignInUsernameOutputWorkflowType workflowType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Continue(String username, SignInUsernameOutputWorkflowType workflowType) {
            super(null);
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(workflowType, "workflowType");
            this.username = username;
            this.workflowType = workflowType;
        }

        public static /* synthetic */ Continue copy$default(Continue r0, String str, SignInUsernameOutputWorkflowType signInUsernameOutputWorkflowType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = r0.username;
            }
            if ((i2 & 2) != 0) {
                signInUsernameOutputWorkflowType = r0.workflowType;
            }
            return r0.copy(str, signInUsernameOutputWorkflowType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SignInUsernameOutputWorkflowType getWorkflowType() {
            return this.workflowType;
        }

        public final Continue copy(String username, SignInUsernameOutputWorkflowType workflowType) {
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(workflowType, "workflowType");
            return new Continue(username, workflowType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Continue)) {
                return false;
            }
            Continue r5 = (Continue) other;
            return Intrinsics.areEqual(this.username, r5.username) && this.workflowType == r5.workflowType;
        }

        public final String getUsername() {
            return this.username;
        }

        public final SignInUsernameOutputWorkflowType getWorkflowType() {
            return this.workflowType;
        }

        public int hashCode() {
            return this.workflowType.hashCode() + (this.username.hashCode() * 31);
        }

        public String toString() {
            return "Continue(username=" + this.username + ", workflowType=" + this.workflowType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SignInUsernameInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand$StartSignUp;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand;", "<init>", "()V", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartSignUp extends SignInUsernameCommand {
        public static final StartSignUp INSTANCE = new StartSignUp();

        private StartSignUp() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SignInUsernameInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand$ValidateContinue;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/SignInUsernameCommand;", HintConstants.AUTOFILL_HINT_USERNAME, "", "<init>", "(Ljava/lang/String;)V", "getUsername", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ValidateContinue extends SignInUsernameCommand {
        private final String username;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValidateContinue(String username) {
            super(null);
            Intrinsics.checkNotNullParameter(username, "username");
            this.username = username;
        }

        public static /* synthetic */ ValidateContinue copy$default(ValidateContinue validateContinue, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = validateContinue.username;
            }
            return validateContinue.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        public final ValidateContinue copy(String username) {
            Intrinsics.checkNotNullParameter(username, "username");
            return new ValidateContinue(username);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ValidateContinue) && Intrinsics.areEqual(this.username, ((ValidateContinue) other).username);
        }

        public final String getUsername() {
            return this.username;
        }

        public int hashCode() {
            return this.username.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ValidateContinue(username=", this.username, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SignInUsernameCommand() {
    }

    public /* synthetic */ SignInUsernameCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
