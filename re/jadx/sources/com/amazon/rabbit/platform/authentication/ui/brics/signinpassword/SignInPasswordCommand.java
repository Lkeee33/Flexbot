package com.amazon.rabbit.platform.authentication.ui.brics.signinpassword;

import a.c$$ExternalSyntheticOutline0;
import android.app.Activity;
import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SignInPasswordInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/SignInPasswordCommand;", "", "<init>", "()V", "Continue", "StartPasswordResetFlow", "Login", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/SignInPasswordCommand$Continue;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/SignInPasswordCommand$Login;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/SignInPasswordCommand$StartPasswordResetFlow;", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SignInPasswordCommand {

    /* JADX INFO: compiled from: SignInPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/SignInPasswordCommand$Continue;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/SignInPasswordCommand;", "<init>", "()V", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Continue extends SignInPasswordCommand {
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SignInPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/SignInPasswordCommand$Login;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/SignInPasswordCommand;", HintConstants.AUTOFILL_HINT_USERNAME, "", "password", "activity", "Landroid/app/Activity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;)V", "getUsername", "()Ljava/lang/String;", "getPassword", "getActivity", "()Landroid/app/Activity;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Login extends SignInPasswordCommand {
        private final Activity activity;
        private final String password;
        private final String username;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Login(String username, String password, Activity activity) {
            super(null);
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.username = username;
            this.password = password;
            this.activity = activity;
        }

        public static /* synthetic */ Login copy$default(Login login, String str, String str2, Activity activity, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = login.username;
            }
            if ((i2 & 2) != 0) {
                str2 = login.password;
            }
            if ((i2 & 4) != 0) {
                activity = login.activity;
            }
            return login.copy(str, str2, activity);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Activity getActivity() {
            return this.activity;
        }

        public final Login copy(String username, String password, Activity activity) {
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(activity, "activity");
            return new Login(username, password, activity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Login)) {
                return false;
            }
            Login login = (Login) other;
            return Intrinsics.areEqual(this.username, login.username) && Intrinsics.areEqual(this.password, login.password) && Intrinsics.areEqual(this.activity, login.activity);
        }

        public final Activity getActivity() {
            return this.activity;
        }

        public final String getPassword() {
            return this.password;
        }

        public final String getUsername() {
            return this.username;
        }

        public int hashCode() {
            return this.activity.hashCode() + c$$ExternalSyntheticOutline0.m(this.username.hashCode() * 31, 31, this.password);
        }

        public String toString() {
            String str = this.username;
            String str2 = this.password;
            Activity activity = this.activity;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Login(username=", str, ", password=", str2, ", activity=");
            sbM.append(activity);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: SignInPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/SignInPasswordCommand$StartPasswordResetFlow;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/SignInPasswordCommand;", "<init>", "()V", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartPasswordResetFlow extends SignInPasswordCommand {
        public static final StartPasswordResetFlow INSTANCE = new StartPasswordResetFlow();

        private StartPasswordResetFlow() {
            super(null);
        }
    }

    private SignInPasswordCommand() {
    }

    public /* synthetic */ SignInPasswordCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
