package com.amazon.rabbit.platform.authentication.ui.brics.securityquestions;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.authentication.ui.brics.securityquestions.models.SecurityQuestionAndAnswer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecurityQuestionsInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsCommand;", "", "<init>", "()V", "ValidateSecurityQuestionsAndAnswers", "Save", "Complete", "Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsCommand$Complete;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsCommand$Save;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsCommand$ValidateSecurityQuestionsAndAnswers;", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SecurityQuestionsCommand {

    /* JADX INFO: compiled from: SecurityQuestionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsCommand$Complete;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsCommand;", "<init>", "()V", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Complete extends SecurityQuestionsCommand {
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SecurityQuestionsInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsCommand$Save;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsCommand;", "password", "", "securityQuestionsAndAnswers", "", "Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/models/SecurityQuestionAndAnswer;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPassword", "()Ljava/lang/String;", "getSecurityQuestionsAndAnswers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Save extends SecurityQuestionsCommand {
        private final String password;
        private final List<SecurityQuestionAndAnswer> securityQuestionsAndAnswers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Save(String password, List<SecurityQuestionAndAnswer> securityQuestionsAndAnswers) {
            super(null);
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(securityQuestionsAndAnswers, "securityQuestionsAndAnswers");
            this.password = password;
            this.securityQuestionsAndAnswers = securityQuestionsAndAnswers;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Save copy$default(Save save, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = save.password;
            }
            if ((i2 & 2) != 0) {
                list = save.securityQuestionsAndAnswers;
            }
            return save.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        public final List<SecurityQuestionAndAnswer> component2() {
            return this.securityQuestionsAndAnswers;
        }

        public final Save copy(String password, List<SecurityQuestionAndAnswer> securityQuestionsAndAnswers) {
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(securityQuestionsAndAnswers, "securityQuestionsAndAnswers");
            return new Save(password, securityQuestionsAndAnswers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Save)) {
                return false;
            }
            Save save = (Save) other;
            return Intrinsics.areEqual(this.password, save.password) && Intrinsics.areEqual(this.securityQuestionsAndAnswers, save.securityQuestionsAndAnswers);
        }

        public final String getPassword() {
            return this.password;
        }

        public final List<SecurityQuestionAndAnswer> getSecurityQuestionsAndAnswers() {
            return this.securityQuestionsAndAnswers;
        }

        public int hashCode() {
            return this.securityQuestionsAndAnswers.hashCode() + (this.password.hashCode() * 31);
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("Save(password=", this.password, ", securityQuestionsAndAnswers=", CrashDetailKeys.CLOSED_PARENTHESIS, this.securityQuestionsAndAnswers);
        }
    }

    /* JADX INFO: compiled from: SecurityQuestionsInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsCommand$ValidateSecurityQuestionsAndAnswers;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsCommand;", "securityQuestionsAndAnswers", "", "Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/models/SecurityQuestionAndAnswer;", "<init>", "(Ljava/util/List;)V", "getSecurityQuestionsAndAnswers", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ValidateSecurityQuestionsAndAnswers extends SecurityQuestionsCommand {
        private final List<SecurityQuestionAndAnswer> securityQuestionsAndAnswers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValidateSecurityQuestionsAndAnswers(List<SecurityQuestionAndAnswer> securityQuestionsAndAnswers) {
            super(null);
            Intrinsics.checkNotNullParameter(securityQuestionsAndAnswers, "securityQuestionsAndAnswers");
            this.securityQuestionsAndAnswers = securityQuestionsAndAnswers;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ValidateSecurityQuestionsAndAnswers copy$default(ValidateSecurityQuestionsAndAnswers validateSecurityQuestionsAndAnswers, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = validateSecurityQuestionsAndAnswers.securityQuestionsAndAnswers;
            }
            return validateSecurityQuestionsAndAnswers.copy(list);
        }

        public final List<SecurityQuestionAndAnswer> component1() {
            return this.securityQuestionsAndAnswers;
        }

        public final ValidateSecurityQuestionsAndAnswers copy(List<SecurityQuestionAndAnswer> securityQuestionsAndAnswers) {
            Intrinsics.checkNotNullParameter(securityQuestionsAndAnswers, "securityQuestionsAndAnswers");
            return new ValidateSecurityQuestionsAndAnswers(securityQuestionsAndAnswers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ValidateSecurityQuestionsAndAnswers) && Intrinsics.areEqual(this.securityQuestionsAndAnswers, ((ValidateSecurityQuestionsAndAnswers) other).securityQuestionsAndAnswers);
        }

        public final List<SecurityQuestionAndAnswer> getSecurityQuestionsAndAnswers() {
            return this.securityQuestionsAndAnswers;
        }

        public int hashCode() {
            return this.securityQuestionsAndAnswers.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("ValidateSecurityQuestionsAndAnswers(securityQuestionsAndAnswers=", CrashDetailKeys.CLOSED_PARENTHESIS, this.securityQuestionsAndAnswers);
        }
    }

    private SecurityQuestionsCommand() {
    }

    public /* synthetic */ SecurityQuestionsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
