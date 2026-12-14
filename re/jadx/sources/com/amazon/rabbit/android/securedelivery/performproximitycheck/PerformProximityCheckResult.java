package com.amazon.rabbit.android.securedelivery.performproximitycheck;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformProximityCheckContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckResult;", "", "status", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckResultStatus;", "error", "", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckResultStatus;Ljava/lang/String;)V", "getStatus", "()Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckResultStatus;", "getError", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerformProximityCheckResult {
    private final String error;
    private final PerformProximityCheckResultStatus status;

    public PerformProximityCheckResult(PerformProximityCheckResultStatus status, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.error = str;
    }

    public /* synthetic */ PerformProximityCheckResult(PerformProximityCheckResultStatus performProximityCheckResultStatus, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(performProximityCheckResultStatus, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ PerformProximityCheckResult copy$default(PerformProximityCheckResult performProximityCheckResult, PerformProximityCheckResultStatus performProximityCheckResultStatus, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            performProximityCheckResultStatus = performProximityCheckResult.status;
        }
        if ((i2 & 2) != 0) {
            str = performProximityCheckResult.error;
        }
        return performProximityCheckResult.copy(performProximityCheckResultStatus, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PerformProximityCheckResultStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final PerformProximityCheckResult copy(PerformProximityCheckResultStatus status, String error) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new PerformProximityCheckResult(status, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformProximityCheckResult)) {
            return false;
        }
        PerformProximityCheckResult performProximityCheckResult = (PerformProximityCheckResult) other;
        return this.status == performProximityCheckResult.status && Intrinsics.areEqual(this.error, performProximityCheckResult.error);
    }

    public final String getError() {
        return this.error;
    }

    public final PerformProximityCheckResultStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.error;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PerformProximityCheckResult(status=" + this.status + ", error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
