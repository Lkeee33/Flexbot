package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessResponse.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u000f2\u00020\u0001:\u0007\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "", "type", "", "<init>", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "toString", "StartLiveness", "UserActionRequired", "TerminalFailure", "FallbackToSelfie", "VerificationComplete", "VerificationStatus", "Companion", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$FallbackToSelfie;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$StartLiveness;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$TerminalFailure;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$UserActionRequired;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$VerificationComplete;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$VerificationStatus;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LivenessResponse {
    public static final int $stable = 0;
    public static final String TYPE_FALLBACK_TO_SELFIE = "FALLBACK_TO_SELFIE";
    public static final String TYPE_START_LIVENESS = "START_LIVENESS";
    public static final String TYPE_TERMINAL_FAILURE = "TERMINAL_FAILURE";
    public static final String TYPE_USER_ACTION_REQUIRED = "USER_ACTION_REQUIRED";
    public static final String TYPE_VERIFICATION_COMPLETE = "VERIFICATION_COMPLETE";
    public static final String TYPE_VERIFICATION_STATUS = "VERIFICATION_STATUS";
    private final String type;

    /* JADX INFO: compiled from: LivenessResponse.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$FallbackToSelfie;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FallbackToSelfie extends LivenessResponse {
        public static final int $stable = 0;
        public static final FallbackToSelfie INSTANCE = new FallbackToSelfie();

        private FallbackToSelfie() {
            super(LivenessResponse.TYPE_FALLBACK_TO_SELFIE, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FallbackToSelfie);
        }

        public int hashCode() {
            return -1363029277;
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessResponse
        public String toString() {
            return "FallbackToSelfie";
        }
    }

    /* JADX INFO: compiled from: LivenessResponse.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$StartLiveness;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "sessionInfo", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/SessionInfo;", OTPStateMachineConstants.ATTEMPTS_REMAINING, "", "maxAttempts", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/SessionInfo;II)V", "getSessionInfo", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/SessionInfo;", "getAttemptsRemaining", "()I", "getMaxAttempts", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartLiveness extends LivenessResponse {
        public static final int $stable = 0;
        private final int attemptsRemaining;
        private final int maxAttempts;
        private final SessionInfo sessionInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartLiveness(SessionInfo sessionInfo, int i2, int i3) {
            super(LivenessResponse.TYPE_START_LIVENESS, null);
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            this.sessionInfo = sessionInfo;
            this.attemptsRemaining = i2;
            this.maxAttempts = i3;
        }

        public static /* synthetic */ StartLiveness copy$default(StartLiveness startLiveness, SessionInfo sessionInfo, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                sessionInfo = startLiveness.sessionInfo;
            }
            if ((i4 & 2) != 0) {
                i2 = startLiveness.attemptsRemaining;
            }
            if ((i4 & 4) != 0) {
                i3 = startLiveness.maxAttempts;
            }
            return startLiveness.copy(sessionInfo, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SessionInfo getSessionInfo() {
            return this.sessionInfo;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAttemptsRemaining() {
            return this.attemptsRemaining;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMaxAttempts() {
            return this.maxAttempts;
        }

        public final StartLiveness copy(SessionInfo sessionInfo, int attemptsRemaining, int maxAttempts) {
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            return new StartLiveness(sessionInfo, attemptsRemaining, maxAttempts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartLiveness)) {
                return false;
            }
            StartLiveness startLiveness = (StartLiveness) other;
            return Intrinsics.areEqual(this.sessionInfo, startLiveness.sessionInfo) && this.attemptsRemaining == startLiveness.attemptsRemaining && this.maxAttempts == startLiveness.maxAttempts;
        }

        public final int getAttemptsRemaining() {
            return this.attemptsRemaining;
        }

        public final int getMaxAttempts() {
            return this.maxAttempts;
        }

        public final SessionInfo getSessionInfo() {
            return this.sessionInfo;
        }

        public int hashCode() {
            return Integer.hashCode(this.maxAttempts) + F$$ExternalSyntheticOutline0.m(this.attemptsRemaining, this.sessionInfo.hashCode() * 31, 31);
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessResponse
        public String toString() {
            SessionInfo sessionInfo = this.sessionInfo;
            int i2 = this.attemptsRemaining;
            int i3 = this.maxAttempts;
            StringBuilder sb = new StringBuilder("StartLiveness(sessionInfo=");
            sb.append(sessionInfo);
            sb.append(", attemptsRemaining=");
            sb.append(i2);
            sb.append(", maxAttempts=");
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i3, sb);
        }
    }

    /* JADX INFO: compiled from: LivenessResponse.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$TerminalFailure;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "blockedUserAction", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$TerminalFailure$BlockedUserAction;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$TerminalFailure$BlockedUserAction;)V", "getBlockedUserAction", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$TerminalFailure$BlockedUserAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "BlockedUserAction", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TerminalFailure extends LivenessResponse {
        public static final int $stable = 0;
        private final BlockedUserAction blockedUserAction;

        /* JADX INFO: compiled from: LivenessResponse.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$TerminalFailure$BlockedUserAction;", "", "<init>", "(Ljava/lang/String;I)V", "CONTACT_SUPPORT", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum BlockedUserAction {
            CONTACT_SUPPORT;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<BlockedUserAction> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TerminalFailure(BlockedUserAction blockedUserAction) {
            super(LivenessResponse.TYPE_TERMINAL_FAILURE, null);
            Intrinsics.checkNotNullParameter(blockedUserAction, "blockedUserAction");
            this.blockedUserAction = blockedUserAction;
        }

        public static /* synthetic */ TerminalFailure copy$default(TerminalFailure terminalFailure, BlockedUserAction blockedUserAction, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                blockedUserAction = terminalFailure.blockedUserAction;
            }
            return terminalFailure.copy(blockedUserAction);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BlockedUserAction getBlockedUserAction() {
            return this.blockedUserAction;
        }

        public final TerminalFailure copy(BlockedUserAction blockedUserAction) {
            Intrinsics.checkNotNullParameter(blockedUserAction, "blockedUserAction");
            return new TerminalFailure(blockedUserAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TerminalFailure) && this.blockedUserAction == ((TerminalFailure) other).blockedUserAction;
        }

        public final BlockedUserAction getBlockedUserAction() {
            return this.blockedUserAction;
        }

        public int hashCode() {
            return this.blockedUserAction.hashCode();
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessResponse
        public String toString() {
            return "TerminalFailure(blockedUserAction=" + this.blockedUserAction + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LivenessResponse.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$UserActionRequired;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "reasonCode", "", "message", "actionGuidanceType", "attemptNumber", "", OTPStateMachineConstants.ATTEMPTS_REMAINING, "maxAttempts", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)V", "getReasonCode", "()Ljava/lang/String;", "getMessage", "getActionGuidanceType", "getAttemptNumber", "()I", "getAttemptsRemaining", "getMaxAttempts", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserActionRequired extends LivenessResponse {
        public static final int $stable = 0;
        private final String actionGuidanceType;
        private final int attemptNumber;
        private final int attemptsRemaining;
        private final int maxAttempts;
        private final String message;
        private final String reasonCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserActionRequired(String reasonCode, String str, String str2, int i2, int i3, int i4) {
            super(LivenessResponse.TYPE_USER_ACTION_REQUIRED, null);
            Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
            this.reasonCode = reasonCode;
            this.message = str;
            this.actionGuidanceType = str2;
            this.attemptNumber = i2;
            this.attemptsRemaining = i3;
            this.maxAttempts = i4;
        }

        public static /* synthetic */ UserActionRequired copy$default(UserActionRequired userActionRequired, String str, String str2, String str3, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = userActionRequired.reasonCode;
            }
            if ((i5 & 2) != 0) {
                str2 = userActionRequired.message;
            }
            if ((i5 & 4) != 0) {
                str3 = userActionRequired.actionGuidanceType;
            }
            if ((i5 & 8) != 0) {
                i2 = userActionRequired.attemptNumber;
            }
            if ((i5 & 16) != 0) {
                i3 = userActionRequired.attemptsRemaining;
            }
            if ((i5 & 32) != 0) {
                i4 = userActionRequired.maxAttempts;
            }
            int i6 = i3;
            int i7 = i4;
            return userActionRequired.copy(str, str2, str3, i2, i6, i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReasonCode() {
            return this.reasonCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getActionGuidanceType() {
            return this.actionGuidanceType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getAttemptNumber() {
            return this.attemptNumber;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getAttemptsRemaining() {
            return this.attemptsRemaining;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getMaxAttempts() {
            return this.maxAttempts;
        }

        public final UserActionRequired copy(String reasonCode, String message, String actionGuidanceType, int attemptNumber, int attemptsRemaining, int maxAttempts) {
            Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
            return new UserActionRequired(reasonCode, message, actionGuidanceType, attemptNumber, attemptsRemaining, maxAttempts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserActionRequired)) {
                return false;
            }
            UserActionRequired userActionRequired = (UserActionRequired) other;
            return Intrinsics.areEqual(this.reasonCode, userActionRequired.reasonCode) && Intrinsics.areEqual(this.message, userActionRequired.message) && Intrinsics.areEqual(this.actionGuidanceType, userActionRequired.actionGuidanceType) && this.attemptNumber == userActionRequired.attemptNumber && this.attemptsRemaining == userActionRequired.attemptsRemaining && this.maxAttempts == userActionRequired.maxAttempts;
        }

        public final String getActionGuidanceType() {
            return this.actionGuidanceType;
        }

        public final int getAttemptNumber() {
            return this.attemptNumber;
        }

        public final int getAttemptsRemaining() {
            return this.attemptsRemaining;
        }

        public final int getMaxAttempts() {
            return this.maxAttempts;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getReasonCode() {
            return this.reasonCode;
        }

        public int hashCode() {
            int iHashCode = this.reasonCode.hashCode() * 31;
            String str = this.message;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.actionGuidanceType;
            return Integer.hashCode(this.maxAttempts) + F$$ExternalSyntheticOutline0.m(this.attemptsRemaining, F$$ExternalSyntheticOutline0.m(this.attemptNumber, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31);
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessResponse
        public String toString() {
            String str = this.reasonCode;
            String str2 = this.message;
            String str3 = this.actionGuidanceType;
            int i2 = this.attemptNumber;
            int i3 = this.attemptsRemaining;
            int i4 = this.maxAttempts;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("UserActionRequired(reasonCode=", str, ", message=", str2, ", actionGuidanceType=");
            F$$ExternalSyntheticOutline3.m(i2, str3, ", attemptNumber=", ", attemptsRemaining=", sbM);
            return BackEventCompat$$ExternalSyntheticOutline3.m(i3, i4, ", maxAttempts=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
        }
    }

    /* JADX INFO: compiled from: LivenessResponse.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$VerificationComplete;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "verificationId", "", "status", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$VerificationComplete$VerificationStatus;", "acknowledgementOnly", "", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$VerificationComplete$VerificationStatus;Z)V", "getVerificationId", "()Ljava/lang/String;", "getStatus", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$VerificationComplete$VerificationStatus;", "getAcknowledgementOnly", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "VerificationStatus", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VerificationComplete extends LivenessResponse {
        public static final int $stable = 0;
        private final boolean acknowledgementOnly;
        private final VerificationStatus status;
        private final String verificationId;

        /* JADX INFO: compiled from: LivenessResponse.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$VerificationComplete$VerificationStatus;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "INCONCLUSIVE", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum VerificationStatus {
            SUCCESS,
            INCONCLUSIVE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<VerificationStatus> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VerificationComplete(String str, VerificationStatus status, boolean z2) {
            super(LivenessResponse.TYPE_VERIFICATION_COMPLETE, null);
            Intrinsics.checkNotNullParameter(status, "status");
            this.verificationId = str;
            this.status = status;
            this.acknowledgementOnly = z2;
        }

        public /* synthetic */ VerificationComplete(String str, VerificationStatus verificationStatus, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, verificationStatus, (i2 & 4) != 0 ? false : z2);
        }

        public static /* synthetic */ VerificationComplete copy$default(VerificationComplete verificationComplete, String str, VerificationStatus verificationStatus, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = verificationComplete.verificationId;
            }
            if ((i2 & 2) != 0) {
                verificationStatus = verificationComplete.status;
            }
            if ((i2 & 4) != 0) {
                z2 = verificationComplete.acknowledgementOnly;
            }
            return verificationComplete.copy(str, verificationStatus, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVerificationId() {
            return this.verificationId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VerificationStatus getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getAcknowledgementOnly() {
            return this.acknowledgementOnly;
        }

        public final VerificationComplete copy(String verificationId, VerificationStatus status, boolean acknowledgementOnly) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new VerificationComplete(verificationId, status, acknowledgementOnly);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerificationComplete)) {
                return false;
            }
            VerificationComplete verificationComplete = (VerificationComplete) other;
            return Intrinsics.areEqual(this.verificationId, verificationComplete.verificationId) && this.status == verificationComplete.status && this.acknowledgementOnly == verificationComplete.acknowledgementOnly;
        }

        public final boolean getAcknowledgementOnly() {
            return this.acknowledgementOnly;
        }

        public final VerificationStatus getStatus() {
            return this.status;
        }

        public final String getVerificationId() {
            return this.verificationId;
        }

        public int hashCode() {
            String str = this.verificationId;
            int iHashCode = str == null ? 0 : str.hashCode();
            return Boolean.hashCode(this.acknowledgementOnly) + ((this.status.hashCode() + (iHashCode * 31)) * 31);
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessResponse
        public String toString() {
            String str = this.verificationId;
            VerificationStatus verificationStatus = this.status;
            boolean z2 = this.acknowledgementOnly;
            StringBuilder sb = new StringBuilder("VerificationComplete(verificationId=");
            sb.append(str);
            sb.append(", status=");
            sb.append(verificationStatus);
            sb.append(", acknowledgementOnly=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LivenessResponse.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse$VerificationStatus;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "verificationRequired", "", "checkpoint", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;", "<init>", "(ZLcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;)V", "getVerificationRequired", "()Z", "getCheckpoint", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VerificationStatus extends LivenessResponse {
        public static final int $stable = 0;
        private final Checkpoint checkpoint;
        private final boolean verificationRequired;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VerificationStatus(boolean z2, Checkpoint checkpoint) {
            super(LivenessResponse.TYPE_VERIFICATION_STATUS, null);
            Intrinsics.checkNotNullParameter(checkpoint, "checkpoint");
            this.verificationRequired = z2;
            this.checkpoint = checkpoint;
        }

        public static /* synthetic */ VerificationStatus copy$default(VerificationStatus verificationStatus, boolean z2, Checkpoint checkpoint, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = verificationStatus.verificationRequired;
            }
            if ((i2 & 2) != 0) {
                checkpoint = verificationStatus.checkpoint;
            }
            return verificationStatus.copy(z2, checkpoint);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getVerificationRequired() {
            return this.verificationRequired;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Checkpoint getCheckpoint() {
            return this.checkpoint;
        }

        public final VerificationStatus copy(boolean verificationRequired, Checkpoint checkpoint) {
            Intrinsics.checkNotNullParameter(checkpoint, "checkpoint");
            return new VerificationStatus(verificationRequired, checkpoint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerificationStatus)) {
                return false;
            }
            VerificationStatus verificationStatus = (VerificationStatus) other;
            return this.verificationRequired == verificationStatus.verificationRequired && this.checkpoint == verificationStatus.checkpoint;
        }

        public final Checkpoint getCheckpoint() {
            return this.checkpoint;
        }

        public final boolean getVerificationRequired() {
            return this.verificationRequired;
        }

        public int hashCode() {
            return this.checkpoint.hashCode() + (Boolean.hashCode(this.verificationRequired) * 31);
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessResponse
        public String toString() {
            return "VerificationStatus(verificationRequired=" + this.verificationRequired + ", checkpoint=" + this.checkpoint + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private LivenessResponse(String str) {
        this.type = str;
    }

    public /* synthetic */ LivenessResponse(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getType() {
        return this.type;
    }

    public String toString() {
        return this.type;
    }
}
