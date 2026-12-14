package com.amazon.rabbit.android.securedelivery.performlockoperation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformLockOperationContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationResult;", "", "status", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationStatus;", "error", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationError;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationStatus;Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationError;)V", "getStatus", "()Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationStatus;", "getError", "()Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationError;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerformLockOperationResult {
    private final PerformLockOperationError error;
    private final PerformLockOperationStatus status;

    public PerformLockOperationResult(PerformLockOperationStatus status, PerformLockOperationError performLockOperationError) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.error = performLockOperationError;
    }

    public static /* synthetic */ PerformLockOperationResult copy$default(PerformLockOperationResult performLockOperationResult, PerformLockOperationStatus performLockOperationStatus, PerformLockOperationError performLockOperationError, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            performLockOperationStatus = performLockOperationResult.status;
        }
        if ((i2 & 2) != 0) {
            performLockOperationError = performLockOperationResult.error;
        }
        return performLockOperationResult.copy(performLockOperationStatus, performLockOperationError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PerformLockOperationStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PerformLockOperationError getError() {
        return this.error;
    }

    public final PerformLockOperationResult copy(PerformLockOperationStatus status, PerformLockOperationError error) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new PerformLockOperationResult(status, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformLockOperationResult)) {
            return false;
        }
        PerformLockOperationResult performLockOperationResult = (PerformLockOperationResult) other;
        return this.status == performLockOperationResult.status && Intrinsics.areEqual(this.error, performLockOperationResult.error);
    }

    public final PerformLockOperationError getError() {
        return this.error;
    }

    public final PerformLockOperationStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        PerformLockOperationError performLockOperationError = this.error;
        return iHashCode + (performLockOperationError == null ? 0 : performLockOperationError.hashCode());
    }

    public String toString() {
        return "PerformLockOperationResult(status=" + this.status + ", error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
