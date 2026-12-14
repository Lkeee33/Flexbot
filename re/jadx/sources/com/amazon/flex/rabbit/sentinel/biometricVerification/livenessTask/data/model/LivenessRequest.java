package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.cReturnGuidance.CReturnGuidanceFragment;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.util.FinishPickupUtils;
import com.amazon.rabbit.chat.bric.ChatFailureReason;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessRequest.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \r2\u00020\u0001:\u0005\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest;", "", "type", "", "<init>", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "toString", "GetLivenessSession", "OnLivenessComplete", "OnLivenessError", "GetVerificationStatus", "Companion", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$GetLivenessSession;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$GetVerificationStatus;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessComplete;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LivenessRequest {
    public static final int $stable = 0;
    public static final String TYPE_GET_LIVENESS_SESSION = "GET_LIVENESS_SESSION";
    public static final String TYPE_GET_VERIFICATION_STATUS = "GET_VERIFICATION_STATUS";
    public static final String TYPE_ON_LIVENESS_COMPLETE = "ON_LIVENESS_COMPLETE";
    public static final String TYPE_ON_LIVENESS_ERROR = "ON_LIVENESS_ERROR";
    private final String type;

    /* JADX INFO: compiled from: LivenessRequest.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$GetLivenessSession;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest;", "checkpoint", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;)V", "getCheckpoint", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GetLivenessSession extends LivenessRequest {
        public static final int $stable = 0;
        private final Checkpoint checkpoint;

        /* JADX WARN: Multi-variable type inference failed */
        public GetLivenessSession() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public GetLivenessSession(Checkpoint checkpoint) {
            super(LivenessRequest.TYPE_GET_LIVENESS_SESSION, null);
            this.checkpoint = checkpoint;
        }

        public /* synthetic */ GetLivenessSession(Checkpoint checkpoint, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : checkpoint);
        }

        public static /* synthetic */ GetLivenessSession copy$default(GetLivenessSession getLivenessSession, Checkpoint checkpoint, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                checkpoint = getLivenessSession.checkpoint;
            }
            return getLivenessSession.copy(checkpoint);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Checkpoint getCheckpoint() {
            return this.checkpoint;
        }

        public final GetLivenessSession copy(Checkpoint checkpoint) {
            return new GetLivenessSession(checkpoint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetLivenessSession) && this.checkpoint == ((GetLivenessSession) other).checkpoint;
        }

        public final Checkpoint getCheckpoint() {
            return this.checkpoint;
        }

        public int hashCode() {
            Checkpoint checkpoint = this.checkpoint;
            if (checkpoint == null) {
                return 0;
            }
            return checkpoint.hashCode();
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessRequest
        public String toString() {
            return "GetLivenessSession(checkpoint=" + this.checkpoint + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LivenessRequest.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$GetVerificationStatus;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest;", "checkpoint", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;", "sessionId", "", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;Ljava/lang/String;)V", "getCheckpoint", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Checkpoint;", "getSessionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GetVerificationStatus extends LivenessRequest {
        public static final int $stable = 0;
        private final Checkpoint checkpoint;
        private final String sessionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetVerificationStatus(Checkpoint checkpoint, String sessionId) {
            super(LivenessRequest.TYPE_GET_VERIFICATION_STATUS, null);
            Intrinsics.checkNotNullParameter(checkpoint, "checkpoint");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.checkpoint = checkpoint;
            this.sessionId = sessionId;
        }

        public static /* synthetic */ GetVerificationStatus copy$default(GetVerificationStatus getVerificationStatus, Checkpoint checkpoint, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                checkpoint = getVerificationStatus.checkpoint;
            }
            if ((i2 & 2) != 0) {
                str = getVerificationStatus.sessionId;
            }
            return getVerificationStatus.copy(checkpoint, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Checkpoint getCheckpoint() {
            return this.checkpoint;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final GetVerificationStatus copy(Checkpoint checkpoint, String sessionId) {
            Intrinsics.checkNotNullParameter(checkpoint, "checkpoint");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new GetVerificationStatus(checkpoint, sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetVerificationStatus)) {
                return false;
            }
            GetVerificationStatus getVerificationStatus = (GetVerificationStatus) other;
            return this.checkpoint == getVerificationStatus.checkpoint && Intrinsics.areEqual(this.sessionId, getVerificationStatus.sessionId);
        }

        public final Checkpoint getCheckpoint() {
            return this.checkpoint;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public int hashCode() {
            return this.sessionId.hashCode() + (this.checkpoint.hashCode() * 31);
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessRequest
        public String toString() {
            return "GetVerificationStatus(checkpoint=" + this.checkpoint + ", sessionId=" + this.sessionId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LivenessRequest.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessComplete;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest;", "validationId", "", "<init>", "(Ljava/lang/String;)V", "getValidationId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnLivenessComplete extends LivenessRequest {
        public static final int $stable = 0;
        private final String validationId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnLivenessComplete(String validationId) {
            super(LivenessRequest.TYPE_ON_LIVENESS_COMPLETE, null);
            Intrinsics.checkNotNullParameter(validationId, "validationId");
            this.validationId = validationId;
        }

        public static /* synthetic */ OnLivenessComplete copy$default(OnLivenessComplete onLivenessComplete, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = onLivenessComplete.validationId;
            }
            return onLivenessComplete.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValidationId() {
            return this.validationId;
        }

        public final OnLivenessComplete copy(String validationId) {
            Intrinsics.checkNotNullParameter(validationId, "validationId");
            return new OnLivenessComplete(validationId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnLivenessComplete) && Intrinsics.areEqual(this.validationId, ((OnLivenessComplete) other).validationId);
        }

        public final String getValidationId() {
            return this.validationId;
        }

        public int hashCode() {
            return this.validationId.hashCode();
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessRequest
        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OnLivenessComplete(validationId=", this.validationId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LivenessRequest.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest;", "errorCode", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError$ErrorCode;", "errorSource", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError$ErrorSource;", "reason", "", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError$ErrorCode;Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError$ErrorSource;Ljava/lang/String;)V", "getErrorCode", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError$ErrorCode;", "getErrorSource", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError$ErrorSource;", "getReason", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ErrorCode", "ErrorSource", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnLivenessError extends LivenessRequest {
        public static final int $stable = 0;
        private final ErrorCode errorCode;
        private final ErrorSource errorSource;
        private final String reason;

        /* JADX INFO: compiled from: LivenessRequest.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError$ErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", FinishPickupUtils.ATTRIBUTE_SESSION_INVALID, "ACCESS_DENIED", "USER_CANCELLED", ChatFailureReason.NETWORK_UNAVAILABLE, "CAMERA_NOT_AVAILABLE", "CAMERA_PERMISSION_DENIED", CReturnGuidanceFragment.GENERIC, "SESSION_TIMED_OUT", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum ErrorCode {
            SESSION_INVALID,
            ACCESS_DENIED,
            USER_CANCELLED,
            NETWORK_UNAVAILABLE,
            CAMERA_NOT_AVAILABLE,
            CAMERA_PERMISSION_DENIED,
            GENERIC,
            SESSION_TIMED_OUT;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<ErrorCode> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX INFO: compiled from: LivenessRequest.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError$ErrorSource;", "", "<init>", "(Ljava/lang/String;I)V", "SDK", "APP", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum ErrorSource {
            SDK,
            APP;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<ErrorSource> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnLivenessError(ErrorCode errorCode, ErrorSource errorSource, String reason) {
            super(LivenessRequest.TYPE_ON_LIVENESS_ERROR, null);
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(errorSource, "errorSource");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.errorCode = errorCode;
            this.errorSource = errorSource;
            this.reason = reason;
        }

        public static /* synthetic */ OnLivenessError copy$default(OnLivenessError onLivenessError, ErrorCode errorCode, ErrorSource errorSource, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                errorCode = onLivenessError.errorCode;
            }
            if ((i2 & 2) != 0) {
                errorSource = onLivenessError.errorSource;
            }
            if ((i2 & 4) != 0) {
                str = onLivenessError.reason;
            }
            return onLivenessError.copy(errorCode, errorSource, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ErrorCode getErrorCode() {
            return this.errorCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ErrorSource getErrorSource() {
            return this.errorSource;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final OnLivenessError copy(ErrorCode errorCode, ErrorSource errorSource, String reason) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(errorSource, "errorSource");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new OnLivenessError(errorCode, errorSource, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnLivenessError)) {
                return false;
            }
            OnLivenessError onLivenessError = (OnLivenessError) other;
            return this.errorCode == onLivenessError.errorCode && this.errorSource == onLivenessError.errorSource && Intrinsics.areEqual(this.reason, onLivenessError.reason);
        }

        public final ErrorCode getErrorCode() {
            return this.errorCode;
        }

        public final ErrorSource getErrorSource() {
            return this.errorSource;
        }

        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode() + ((this.errorSource.hashCode() + (this.errorCode.hashCode() * 31)) * 31);
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessRequest
        public String toString() {
            ErrorCode errorCode = this.errorCode;
            ErrorSource errorSource = this.errorSource;
            String str = this.reason;
            StringBuilder sb = new StringBuilder("OnLivenessError(errorCode=");
            sb.append(errorCode);
            sb.append(", errorSource=");
            sb.append(errorSource);
            sb.append(", reason=");
            return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private LivenessRequest(String str) {
        this.type = str;
    }

    public /* synthetic */ LivenessRequest(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getType() {
        return this.type;
    }

    public String toString() {
        return this.type;
    }
}
