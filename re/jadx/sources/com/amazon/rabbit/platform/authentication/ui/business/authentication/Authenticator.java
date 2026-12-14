package com.amazon.rabbit.platform.authentication.ui.business.authentication;

import a.Q$$ExternalSyntheticOutline0;
import android.app.Activity;
import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.platform.authentication.ui.business.authentication.models.Results;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Authenticator.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001:\u000756789:;J\u0010\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H&J,\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H&J\b\u0010\n\u001a\u00020\u0004H&J\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tH¦@¢\u0006\u0002\u0010\rJ&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\tH¦@¢\u0006\u0002\u0010\rJ\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u0019J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\f\u001a\u00020\tH¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u001e\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u0004\u0018\u00010!H¦@¢\u0006\u0002\u0010\u001fJ\u0016\u0010\"\u001a\u00020#2\u0006\u0010\f\u001a\u00020\tH¦@¢\u0006\u0002\u0010\rJ\u0018\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\f\u001a\u00020\tH¦@¢\u0006\u0002\u0010\rJ\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u001cH¦@¢\u0006\u0002\u0010\u001fJ$\u0010'\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\t2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u001cH¦@¢\u0006\u0002\u0010*J,\u0010+\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020)0\u001cH¦@¢\u0006\u0002\u0010-J&\u0010.\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\t2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\tH¦@¢\u0006\u0002\u00102J\u001e\u00103\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\t2\u0006\u0010/\u001a\u000200H¦@¢\u0006\u0002\u00104¨\u0006<À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator;", "", "createNewAccount", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/models/Results$Result;", "", "forgotPassword", "mfaCallback", "Lkotlin/Function0;", "newPasswordCallback", "", "isUserLoggedIn", "isCognitoAuthenticationTreatment", RabbitAuthenticationUIStateMachineActivity.USER_IDENTIFIER, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$LoginResponse;", HintConstants.AUTOFILL_HINT_USERNAME, "password", "activity", "Landroid/app/Activity;", "(Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendResetPasswordCode", "", "confirmForgotPasswordCode", EzetapConstants.CODE, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePassword", "getUserMFAPreference", "", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAOption;", "mfaRequired", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUser", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$User;", "getAuthMethod", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$AuthMethod;", "getUserAccountStatus", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$AccountStatus;", "getSecurityQuestions", "updateSecurityQuestionsAndAnswers", "questionAndAnswers", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$SecurityQuestionAndAnswer;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAccountInfo", "questionsAndAnswers", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmAccountVerificationCode", "type", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "confirmationCode", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resendConfirmationCode", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LoginResponse", "AuthMethod", "AccountStatus", "User", "SecurityQuestionAndAnswer", "MFAType", "MFAOption", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Authenticator {

    /* JADX INFO: compiled from: Authenticator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$AccountStatus;", "", "<init>", "(Ljava/lang/String;I)V", "FORCE_PASSWORD_RESET", "OTHER", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AccountStatus {
        FORCE_PASSWORD_RESET,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AccountStatus> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Authenticator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$AuthMethod;", "", "<init>", "(Ljava/lang/String;I)V", "RETAIL", "COGNITO", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AuthMethod {
        RETAIL,
        COGNITO;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AuthMethod> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Authenticator.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$LoginResponse;", "", "success", "", "mfaRequired", "<init>", "(ZZ)V", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoginResponse {
        private final boolean mfaRequired;
        private final boolean success;

        public LoginResponse(boolean z2, boolean z3) {
            this.success = z2;
            this.mfaRequired = z3;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final boolean getMfaRequired() {
            return this.mfaRequired;
        }

        public static /* synthetic */ LoginResponse copy$default(LoginResponse loginResponse, boolean z2, boolean z3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = loginResponse.success;
            }
            if ((i2 & 2) != 0) {
                z3 = loginResponse.mfaRequired;
            }
            return loginResponse.copy(z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        public final LoginResponse copy(boolean success, boolean mfaRequired) {
            return new LoginResponse(success, mfaRequired);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoginResponse)) {
                return false;
            }
            LoginResponse loginResponse = (LoginResponse) other;
            return this.success == loginResponse.success && this.mfaRequired == loginResponse.mfaRequired;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.mfaRequired) + (Boolean.hashCode(this.success) * 31);
        }

        public String toString() {
            return LMSigParameters$1$$ExternalSyntheticOutline0.m("LoginResponse(success=", ", mfaRequired=", CrashDetailKeys.CLOSED_PARENTHESIS, this.success, this.mfaRequired);
        }
    }

    /* JADX INFO: compiled from: Authenticator.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAOption;", "", "type", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "hint", "", "<init>", "(Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;Ljava/lang/String;)V", "getType", "()Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "getHint", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class MFAOption {
        private final String hint;
        private final MFAType type;

        public MFAOption(MFAType type, String hint) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(hint, "hint");
            this.type = type;
            this.hint = hint;
        }

        public static /* synthetic */ MFAOption copy$default(MFAOption mFAOption, MFAType mFAType, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mFAType = mFAOption.type;
            }
            if ((i2 & 2) != 0) {
                str = mFAOption.hint;
            }
            return mFAOption.copy(mFAType, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MFAType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHint() {
            return this.hint;
        }

        public final MFAOption copy(MFAType type, String hint) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(hint, "hint");
            return new MFAOption(type, hint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MFAOption)) {
                return false;
            }
            MFAOption mFAOption = (MFAOption) other;
            return this.type == mFAOption.type && Intrinsics.areEqual(this.hint, mFAOption.hint);
        }

        public final String getHint() {
            return this.hint;
        }

        public final MFAType getType() {
            return this.type;
        }

        public int hashCode() {
            return this.hint.hashCode() + (this.type.hashCode() * 31);
        }

        public String toString() {
            return "MFAOption(type=" + this.type + ", hint=" + this.hint + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Authenticator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "", "<init>", "(Ljava/lang/String;I)V", "PHONE", "EMAIL", "SECURITY_QUESTION", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum MFAType {
        PHONE,
        EMAIL,
        SECURITY_QUESTION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MFAType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Authenticator.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$SecurityQuestionAndAnswer;", "", "question", "", "answer", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getQuestion", "()Ljava/lang/String;", "getAnswer", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecurityQuestionAndAnswer {
        private final String answer;
        private final String question;

        public SecurityQuestionAndAnswer(String question, String answer) {
            Intrinsics.checkNotNullParameter(question, "question");
            Intrinsics.checkNotNullParameter(answer, "answer");
            this.question = question;
            this.answer = answer;
        }

        public static /* synthetic */ SecurityQuestionAndAnswer copy$default(SecurityQuestionAndAnswer securityQuestionAndAnswer, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = securityQuestionAndAnswer.question;
            }
            if ((i2 & 2) != 0) {
                str2 = securityQuestionAndAnswer.answer;
            }
            return securityQuestionAndAnswer.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getQuestion() {
            return this.question;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAnswer() {
            return this.answer;
        }

        public final SecurityQuestionAndAnswer copy(String question, String answer) {
            Intrinsics.checkNotNullParameter(question, "question");
            Intrinsics.checkNotNullParameter(answer, "answer");
            return new SecurityQuestionAndAnswer(question, answer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecurityQuestionAndAnswer)) {
                return false;
            }
            SecurityQuestionAndAnswer securityQuestionAndAnswer = (SecurityQuestionAndAnswer) other;
            return Intrinsics.areEqual(this.question, securityQuestionAndAnswer.question) && Intrinsics.areEqual(this.answer, securityQuestionAndAnswer.answer);
        }

        public final String getAnswer() {
            return this.answer;
        }

        public final String getQuestion() {
            return this.question;
        }

        public int hashCode() {
            return this.answer.hashCode() + (this.question.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("SecurityQuestionAndAnswer(question=", this.question, ", answer=", this.answer, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Authenticator.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$User;", "", HintConstants.AUTOFILL_HINT_USERNAME, "", "status", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$AccountStatus;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$AccountStatus;)V", "getUsername", "()Ljava/lang/String;", "setUsername", "(Ljava/lang/String;)V", "getStatus", "()Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$AccountStatus;", "setStatus", "(Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$AccountStatus;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class User {
        private AccountStatus status;
        private String username;

        public User(String username, AccountStatus status) {
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(status, "status");
            this.username = username;
            this.status = status;
        }

        public static /* synthetic */ User copy$default(User user, String str, AccountStatus accountStatus, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = user.username;
            }
            if ((i2 & 2) != 0) {
                accountStatus = user.status;
            }
            return user.copy(str, accountStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AccountStatus getStatus() {
            return this.status;
        }

        public final User copy(String username, AccountStatus status) {
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(status, "status");
            return new User(username, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof User)) {
                return false;
            }
            User user = (User) other;
            return Intrinsics.areEqual(this.username, user.username) && this.status == user.status;
        }

        public final AccountStatus getStatus() {
            return this.status;
        }

        public final String getUsername() {
            return this.username;
        }

        public int hashCode() {
            return this.status.hashCode() + (this.username.hashCode() * 31);
        }

        public final void setStatus(AccountStatus accountStatus) {
            Intrinsics.checkNotNullParameter(accountStatus, "<set-?>");
            this.status = accountStatus;
        }

        public final void setUsername(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.username = str;
        }

        public String toString() {
            return "User(username=" + this.username + ", status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    Object confirmAccountVerificationCode(String str, MFAType mFAType, String str2, Continuation<? super Boolean> continuation);

    Object confirmForgotPasswordCode(String str, String str2, Continuation<? super Unit> continuation);

    Results.Result<Boolean> createNewAccount();

    Results.Result<Boolean> forgotPassword(Function0<Boolean> mfaCallback, Function0<String> newPasswordCallback);

    Object getAuthMethod(String str, Continuation<? super AuthMethod> continuation);

    Object getSecurityQuestions(Continuation<? super List<String>> continuation);

    Object getUser(Continuation<? super User> continuation);

    Object getUserAccountStatus(String str, Continuation<? super AccountStatus> continuation);

    Object getUserMFAPreference(String str, Continuation<? super List<MFAOption>> continuation);

    Object isCognitoAuthenticationTreatment(String str, Continuation<? super Boolean> continuation);

    boolean isUserLoggedIn();

    Object login(String str, String str2, Activity activity, Continuation<? super LoginResponse> continuation);

    Object mfaRequired(Continuation<? super Boolean> continuation);

    Object resendConfirmationCode(String str, MFAType mFAType, Continuation<? super Unit> continuation);

    Object sendResetPasswordCode(String str, Continuation<? super Unit> continuation);

    Object updateAccountInfo(String str, String str2, List<SecurityQuestionAndAnswer> list, Continuation<? super Unit> continuation);

    Object updatePassword(String str, String str2, Continuation<? super Unit> continuation);

    Object updateSecurityQuestionsAndAnswers(String str, List<SecurityQuestionAndAnswer> list, Continuation<? super Unit> continuation);
}
