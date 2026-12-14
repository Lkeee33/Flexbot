package com.amazon.rabbit.android.securedelivery.performlockoperation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.reason.FallbackReasonCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformLockOperationContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationError;", "", "fallbackReasonCode", "Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "isRetriable", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;Z)V", "getFallbackReasonCode", "()Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerformLockOperationError {
    private final FallbackReasonCode fallbackReasonCode;
    private final boolean isRetriable;

    public PerformLockOperationError(FallbackReasonCode fallbackReasonCode, boolean z2) {
        Intrinsics.checkNotNullParameter(fallbackReasonCode, "fallbackReasonCode");
        this.fallbackReasonCode = fallbackReasonCode;
        this.isRetriable = z2;
    }

    public static /* synthetic */ PerformLockOperationError copy$default(PerformLockOperationError performLockOperationError, FallbackReasonCode fallbackReasonCode, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fallbackReasonCode = performLockOperationError.fallbackReasonCode;
        }
        if ((i2 & 2) != 0) {
            z2 = performLockOperationError.isRetriable;
        }
        return performLockOperationError.copy(fallbackReasonCode, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FallbackReasonCode getFallbackReasonCode() {
        return this.fallbackReasonCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRetriable() {
        return this.isRetriable;
    }

    public final PerformLockOperationError copy(FallbackReasonCode fallbackReasonCode, boolean isRetriable) {
        Intrinsics.checkNotNullParameter(fallbackReasonCode, "fallbackReasonCode");
        return new PerformLockOperationError(fallbackReasonCode, isRetriable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformLockOperationError)) {
            return false;
        }
        PerformLockOperationError performLockOperationError = (PerformLockOperationError) other;
        return this.fallbackReasonCode == performLockOperationError.fallbackReasonCode && this.isRetriable == performLockOperationError.isRetriable;
    }

    public final FallbackReasonCode getFallbackReasonCode() {
        return this.fallbackReasonCode;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isRetriable) + (this.fallbackReasonCode.hashCode() * 31);
    }

    public final boolean isRetriable() {
        return this.isRetriable;
    }

    public String toString() {
        return "PerformLockOperationError(fallbackReasonCode=" + this.fallbackReasonCode + ", isRetriable=" + this.isRetriable + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
