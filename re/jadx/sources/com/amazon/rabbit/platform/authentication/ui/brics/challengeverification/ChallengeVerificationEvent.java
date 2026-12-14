package com.amazon.rabbit.platform.authentication.ui.brics.challengeverification;

import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.delivery.OVDIDPinActivity;
import com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengeVerificationInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent;", "", "<init>", "()V", "VerifyCode", "CodeVerified", "ResendVerificationCode", "VerificationCodeSent", "VerificationCodeSentProcessed", "ErrorProcessed", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$CodeVerified;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$ErrorProcessed;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$ResendVerificationCode;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$VerificationCodeSent;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$VerificationCodeSentProcessed;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$VerifyCode;", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ChallengeVerificationEvent {

    /* JADX INFO: compiled from: ChallengeVerificationInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$CodeVerified;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent;", "error", "", "errorMessage", "", "<init>", "(ZLjava/lang/String;)V", "getError", "()Z", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CodeVerified extends ChallengeVerificationEvent {
        private final boolean error;
        private final String errorMessage;

        public CodeVerified(boolean z2, String str) {
            super(null);
            this.error = z2;
            this.errorMessage = str;
        }

        public static /* synthetic */ CodeVerified copy$default(CodeVerified codeVerified, boolean z2, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = codeVerified.error;
            }
            if ((i2 & 2) != 0) {
                str = codeVerified.errorMessage;
            }
            return codeVerified.copy(z2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final CodeVerified copy(boolean error, String errorMessage) {
            return new CodeVerified(error, errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CodeVerified)) {
                return false;
            }
            CodeVerified codeVerified = (CodeVerified) other;
            return this.error == codeVerified.error && Intrinsics.areEqual(this.errorMessage, codeVerified.errorMessage);
        }

        public final boolean getError() {
            return this.error;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.error) * 31;
            String str = this.errorMessage;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "CodeVerified(error=" + this.error + ", errorMessage=" + this.errorMessage + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ChallengeVerificationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$ErrorProcessed;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent;", "<init>", "()V", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ErrorProcessed extends ChallengeVerificationEvent {
        public static final ErrorProcessed INSTANCE = new ErrorProcessed();

        private ErrorProcessed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChallengeVerificationInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$ResendVerificationCode;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent;", HintConstants.AUTOFILL_HINT_USERNAME, "", "challengeType", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;)V", "getUsername", "()Ljava/lang/String;", "getChallengeType", "()Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ResendVerificationCode extends ChallengeVerificationEvent {
        private final Authenticator.MFAType challengeType;
        private final String username;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResendVerificationCode(String username, Authenticator.MFAType challengeType) {
            super(null);
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(challengeType, "challengeType");
            this.username = username;
            this.challengeType = challengeType;
        }

        public static /* synthetic */ ResendVerificationCode copy$default(ResendVerificationCode resendVerificationCode, String str, Authenticator.MFAType mFAType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = resendVerificationCode.username;
            }
            if ((i2 & 2) != 0) {
                mFAType = resendVerificationCode.challengeType;
            }
            return resendVerificationCode.copy(str, mFAType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Authenticator.MFAType getChallengeType() {
            return this.challengeType;
        }

        public final ResendVerificationCode copy(String username, Authenticator.MFAType challengeType) {
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(challengeType, "challengeType");
            return new ResendVerificationCode(username, challengeType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResendVerificationCode)) {
                return false;
            }
            ResendVerificationCode resendVerificationCode = (ResendVerificationCode) other;
            return Intrinsics.areEqual(this.username, resendVerificationCode.username) && this.challengeType == resendVerificationCode.challengeType;
        }

        public final Authenticator.MFAType getChallengeType() {
            return this.challengeType;
        }

        public final String getUsername() {
            return this.username;
        }

        public int hashCode() {
            return this.challengeType.hashCode() + (this.username.hashCode() * 31);
        }

        public String toString() {
            return "ResendVerificationCode(username=" + this.username + ", challengeType=" + this.challengeType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ChallengeVerificationInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$VerificationCodeSent;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent;", "error", "", "errorMessage", "", "<init>", "(ZLjava/lang/String;)V", "getError", "()Z", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VerificationCodeSent extends ChallengeVerificationEvent {
        private final boolean error;
        private final String errorMessage;

        public VerificationCodeSent(boolean z2, String str) {
            super(null);
            this.error = z2;
            this.errorMessage = str;
        }

        public static /* synthetic */ VerificationCodeSent copy$default(VerificationCodeSent verificationCodeSent, boolean z2, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = verificationCodeSent.error;
            }
            if ((i2 & 2) != 0) {
                str = verificationCodeSent.errorMessage;
            }
            return verificationCodeSent.copy(z2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final VerificationCodeSent copy(boolean error, String errorMessage) {
            return new VerificationCodeSent(error, errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerificationCodeSent)) {
                return false;
            }
            VerificationCodeSent verificationCodeSent = (VerificationCodeSent) other;
            return this.error == verificationCodeSent.error && Intrinsics.areEqual(this.errorMessage, verificationCodeSent.errorMessage);
        }

        public final boolean getError() {
            return this.error;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.error) * 31;
            String str = this.errorMessage;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "VerificationCodeSent(error=" + this.error + ", errorMessage=" + this.errorMessage + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ChallengeVerificationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$VerificationCodeSentProcessed;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent;", "<init>", "()V", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class VerificationCodeSentProcessed extends ChallengeVerificationEvent {
        public static final VerificationCodeSentProcessed INSTANCE = new VerificationCodeSentProcessed();

        private VerificationCodeSentProcessed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChallengeVerificationInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent$VerifyCode;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/challengeverification/ChallengeVerificationEvent;", OVDIDPinActivity.VERIFICATION_CODE, "", "<init>", "(Ljava/lang/String;)V", "getVerificationCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VerifyCode extends ChallengeVerificationEvent {
        private final String verificationCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VerifyCode(String verificationCode) {
            super(null);
            Intrinsics.checkNotNullParameter(verificationCode, "verificationCode");
            this.verificationCode = verificationCode;
        }

        public static /* synthetic */ VerifyCode copy$default(VerifyCode verifyCode, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = verifyCode.verificationCode;
            }
            return verifyCode.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVerificationCode() {
            return this.verificationCode;
        }

        public final VerifyCode copy(String verificationCode) {
            Intrinsics.checkNotNullParameter(verificationCode, "verificationCode");
            return new VerifyCode(verificationCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VerifyCode) && Intrinsics.areEqual(this.verificationCode, ((VerifyCode) other).verificationCode);
        }

        public final String getVerificationCode() {
            return this.verificationCode;
        }

        public int hashCode() {
            return this.verificationCode.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("VerifyCode(verificationCode=", this.verificationCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ChallengeVerificationEvent() {
    }

    public /* synthetic */ ChallengeVerificationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
