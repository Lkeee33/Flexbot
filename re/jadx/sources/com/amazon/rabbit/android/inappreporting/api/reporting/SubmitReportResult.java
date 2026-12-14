package com.amazon.rabbit.android.inappreporting.api.reporting;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReportingRemoteDataSource.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitReportResult;", "", "Stored", "Queued", "Failed", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitReportResult$Failed;", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitReportResult$Queued;", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitReportResult$Stored;", "RabbitAndroidInAppReporting-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SubmitReportResult {

    /* JADX INFO: compiled from: ReportingRemoteDataSource.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitReportResult$Failed;", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitReportResult;", "reason", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitFailureReason;", "cause", "", "<init>", "(Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitFailureReason;Ljava/lang/Throwable;)V", "getReason", "()Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitFailureReason;", "getCause", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidInAppReporting-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed implements SubmitReportResult {
        private final Throwable cause;
        private final SubmitFailureReason reason;

        public Failed(SubmitFailureReason reason, Throwable th) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.cause = th;
        }

        public /* synthetic */ Failed(SubmitFailureReason submitFailureReason, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(submitFailureReason, (i2 & 2) != 0 ? null : th);
        }

        public static /* synthetic */ Failed copy$default(Failed failed, SubmitFailureReason submitFailureReason, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                submitFailureReason = failed.reason;
            }
            if ((i2 & 2) != 0) {
                th = failed.cause;
            }
            return failed.copy(submitFailureReason, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SubmitFailureReason getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getCause() {
            return this.cause;
        }

        public final Failed copy(SubmitFailureReason reason, Throwable cause) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failed(reason, cause);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.reason == failed.reason && Intrinsics.areEqual(this.cause, failed.cause);
        }

        public final Throwable getCause() {
            return this.cause;
        }

        public final SubmitFailureReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            int iHashCode = this.reason.hashCode() * 31;
            Throwable th = this.cause;
            return iHashCode + (th == null ? 0 : th.hashCode());
        }

        public String toString() {
            return "Failed(reason=" + this.reason + ", cause=" + this.cause + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ReportingRemoteDataSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitReportResult$Queued;", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitReportResult;", "<init>", "()V", "RabbitAndroidInAppReporting-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Queued implements SubmitReportResult {
        public static final Queued INSTANCE = new Queued();

        private Queued() {
        }
    }

    /* JADX INFO: compiled from: ReportingRemoteDataSource.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitReportResult$Stored;", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitReportResult;", "report", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/Report;", "<init>", "(Lcom/amazon/rabbit/android/inappreporting/api/reporting/Report;)V", "getReport", "()Lcom/amazon/rabbit/android/inappreporting/api/reporting/Report;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidInAppReporting-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Stored implements SubmitReportResult {
        private final Report report;

        public Stored(Report report) {
            Intrinsics.checkNotNullParameter(report, "report");
            this.report = report;
        }

        public static /* synthetic */ Stored copy$default(Stored stored, Report report, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                report = stored.report;
            }
            return stored.copy(report);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Report getReport() {
            return this.report;
        }

        public final Stored copy(Report report) {
            Intrinsics.checkNotNullParameter(report, "report");
            return new Stored(report);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Stored) && Intrinsics.areEqual(this.report, ((Stored) other).report);
        }

        public final Report getReport() {
            return this.report;
        }

        public int hashCode() {
            return this.report.hashCode();
        }

        public String toString() {
            return "Stored(report=" + this.report + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
