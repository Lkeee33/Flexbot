package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data;

import a.F$$ExternalSyntheticOutline2;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessResponse;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxSdkWrapperImpl;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessSessionResult.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult;", "", CommunicationMetricFailedReason.SUCCESS, CitiboxSdkWrapperImpl.TIMEOUT_REASON, "Error", "Stale", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult$Error;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult$Stale;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult$Success;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult$Timeout;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LivenessSessionResult {

    /* JADX INFO: compiled from: LivenessSessionResult.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult$Error;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult;", "exception", "", "<init>", "(Ljava/lang/Throwable;)V", "getException", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error implements LivenessSessionResult {
        public static final int $stable = 8;
        private final Throwable exception;

        public Error(Throwable exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        public static /* synthetic */ Error copy$default(Error error, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = error.exception;
            }
            return error.copy(th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getException() {
            return this.exception;
        }

        public final Error copy(Throwable exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            return new Error(exception);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.exception, ((Error) other).exception);
        }

        public final Throwable getException() {
            return this.exception;
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        public String toString() {
            return F$$ExternalSyntheticOutline2.m("Error(exception=", this.exception, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LivenessSessionResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult$Stale;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult;", "requestId", "", "response", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;)V", "getRequestId", "()Ljava/lang/String;", "getResponse", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Stale implements LivenessSessionResult {
        public static final int $stable = 0;
        private final String requestId;
        private final LivenessResponse response;

        public Stale(String requestId, LivenessResponse response) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(response, "response");
            this.requestId = requestId;
            this.response = response;
        }

        public static /* synthetic */ Stale copy$default(Stale stale, String str, LivenessResponse livenessResponse, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stale.requestId;
            }
            if ((i2 & 2) != 0) {
                livenessResponse = stale.response;
            }
            return stale.copy(str, livenessResponse);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LivenessResponse getResponse() {
            return this.response;
        }

        public final Stale copy(String requestId, LivenessResponse response) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(response, "response");
            return new Stale(requestId, response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Stale)) {
                return false;
            }
            Stale stale = (Stale) other;
            return Intrinsics.areEqual(this.requestId, stale.requestId) && Intrinsics.areEqual(this.response, stale.response);
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public final LivenessResponse getResponse() {
            return this.response;
        }

        public int hashCode() {
            return this.response.hashCode() + (this.requestId.hashCode() * 31);
        }

        public String toString() {
            return "Stale(requestId=" + this.requestId + ", response=" + this.response + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LivenessSessionResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult$Success;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult;", "requestId", "", "response", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;)V", "getRequestId", "()Ljava/lang/String;", "getResponse", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessResponse;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements LivenessSessionResult {
        public static final int $stable = 0;
        private final String requestId;
        private final LivenessResponse response;

        public Success(String requestId, LivenessResponse response) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(response, "response");
            this.requestId = requestId;
            this.response = response;
        }

        public static /* synthetic */ Success copy$default(Success success, String str, LivenessResponse livenessResponse, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = success.requestId;
            }
            if ((i2 & 2) != 0) {
                livenessResponse = success.response;
            }
            return success.copy(str, livenessResponse);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LivenessResponse getResponse() {
            return this.response;
        }

        public final Success copy(String requestId, LivenessResponse response) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(response, "response");
            return new Success(requestId, response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.requestId, success.requestId) && Intrinsics.areEqual(this.response, success.response);
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public final LivenessResponse getResponse() {
            return this.response;
        }

        public int hashCode() {
            return this.response.hashCode() + (this.requestId.hashCode() * 31);
        }

        public String toString() {
            return "Success(requestId=" + this.requestId + ", response=" + this.response + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LivenessSessionResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult$Timeout;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Timeout implements LivenessSessionResult {
        public static final int $stable = 0;
        public static final Timeout INSTANCE = new Timeout();

        private Timeout() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Timeout);
        }

        public int hashCode() {
            return 411943900;
        }

        public String toString() {
            return CitiboxSdkWrapperImpl.TIMEOUT_REASON;
        }
    }
}
