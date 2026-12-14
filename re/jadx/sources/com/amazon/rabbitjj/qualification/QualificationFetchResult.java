package com.amazon.rabbitjj.qualification;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmartGlassesQualificationGateway.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/qualification/QualificationFetchResult;", "", CommunicationMetricFailedReason.SUCCESS, "Failure", "Lcom/amazon/rabbitjj/qualification/QualificationFetchResult$Failure;", "Lcom/amazon/rabbitjj/qualification/QualificationFetchResult$Success;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface QualificationFetchResult {

    /* JADX INFO: compiled from: SmartGlassesQualificationGateway.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbitjj/qualification/QualificationFetchResult$Failure;", "Lcom/amazon/rabbitjj/qualification/QualificationFetchResult;", "reason", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getReason", "()Ljava/lang/String;", "getCause", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure implements QualificationFetchResult {
        private final Throwable cause;
        private final String reason;

        public Failure(String reason, Throwable th) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.cause = th;
        }

        public /* synthetic */ Failure(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : th);
        }

        public static /* synthetic */ Failure copy$default(Failure failure, String str, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = failure.reason;
            }
            if ((i2 & 2) != 0) {
                th = failure.cause;
            }
            return failure.copy(str, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getCause() {
            return this.cause;
        }

        public final Failure copy(String reason, Throwable cause) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failure(reason, cause);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.reason, failure.reason) && Intrinsics.areEqual(this.cause, failure.cause);
        }

        public final Throwable getCause() {
            return this.cause;
        }

        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            int iHashCode = this.reason.hashCode() * 31;
            Throwable th = this.cause;
            return iHashCode + (th == null ? 0 : th.hashCode());
        }

        public String toString() {
            return "Failure(reason=" + this.reason + ", cause=" + this.cause + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SmartGlassesQualificationGateway.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbitjj/qualification/QualificationFetchResult$Success;", "Lcom/amazon/rabbitjj/qualification/QualificationFetchResult;", "status", "Lcom/amazon/rabbitjj/qualification/TrainingQualificationStatus;", "detail", "", "<init>", "(Lcom/amazon/rabbitjj/qualification/TrainingQualificationStatus;Ljava/lang/String;)V", "getStatus", "()Lcom/amazon/rabbitjj/qualification/TrainingQualificationStatus;", "getDetail", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements QualificationFetchResult {
        private final String detail;
        private final TrainingQualificationStatus status;

        public Success(TrainingQualificationStatus status, String detail) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.status = status;
            this.detail = detail;
        }

        public static /* synthetic */ Success copy$default(Success success, TrainingQualificationStatus trainingQualificationStatus, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                trainingQualificationStatus = success.status;
            }
            if ((i2 & 2) != 0) {
                str = success.detail;
            }
            return success.copy(trainingQualificationStatus, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TrainingQualificationStatus getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final Success copy(TrainingQualificationStatus status, String detail) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Success(status, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return this.status == success.status && Intrinsics.areEqual(this.detail, success.detail);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final TrainingQualificationStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.detail.hashCode() + (this.status.hashCode() * 31);
        }

        public String toString() {
            return "Success(status=" + this.status + ", detail=" + this.detail + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
