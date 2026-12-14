package com.amazon.rabbit.android.securedelivery.attemptfallbackdelivery;

import com.amazon.nebulasdk.utils.FallbackReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.securedelivery.performlockoperation.PerformLockOperationError;
import com.amazon.rabbit.android.securedelivery.selectfallbackreason.SelectFallbackReasonTaskHandlerResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttemptFallbackDeliveryContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0002\b\u0015J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/attemptfallbackdelivery/AttemptFallbackDeliveryContract;", "", "unlockError", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationError;", "fallbackReasonResult", "Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonTaskHandlerResult;", "fallbackReason", "Lcom/amazon/nebulasdk/utils/FallbackReason;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationError;Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonTaskHandlerResult;Lcom/amazon/nebulasdk/utils/FallbackReason;)V", "getUnlockError$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationError;", "getFallbackReasonResult$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonTaskHandlerResult;", "getFallbackReason$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/nebulasdk/utils/FallbackReason;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AttemptFallbackDeliveryContract {
    private final FallbackReason fallbackReason;
    private final SelectFallbackReasonTaskHandlerResult fallbackReasonResult;
    private final PerformLockOperationError unlockError;

    public AttemptFallbackDeliveryContract(PerformLockOperationError performLockOperationError, SelectFallbackReasonTaskHandlerResult selectFallbackReasonTaskHandlerResult, FallbackReason fallbackReason) {
        this.unlockError = performLockOperationError;
        this.fallbackReasonResult = selectFallbackReasonTaskHandlerResult;
        this.fallbackReason = fallbackReason;
    }

    public static /* synthetic */ AttemptFallbackDeliveryContract copy$default(AttemptFallbackDeliveryContract attemptFallbackDeliveryContract, PerformLockOperationError performLockOperationError, SelectFallbackReasonTaskHandlerResult selectFallbackReasonTaskHandlerResult, FallbackReason fallbackReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            performLockOperationError = attemptFallbackDeliveryContract.unlockError;
        }
        if ((i2 & 2) != 0) {
            selectFallbackReasonTaskHandlerResult = attemptFallbackDeliveryContract.fallbackReasonResult;
        }
        if ((i2 & 4) != 0) {
            fallbackReason = attemptFallbackDeliveryContract.fallbackReason;
        }
        return attemptFallbackDeliveryContract.copy(performLockOperationError, selectFallbackReasonTaskHandlerResult, fallbackReason);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final PerformLockOperationError getUnlockError() {
        return this.unlockError;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final SelectFallbackReasonTaskHandlerResult getFallbackReasonResult() {
        return this.fallbackReasonResult;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final FallbackReason getFallbackReason() {
        return this.fallbackReason;
    }

    public final AttemptFallbackDeliveryContract copy(PerformLockOperationError unlockError, SelectFallbackReasonTaskHandlerResult fallbackReasonResult, FallbackReason fallbackReason) {
        return new AttemptFallbackDeliveryContract(unlockError, fallbackReasonResult, fallbackReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttemptFallbackDeliveryContract)) {
            return false;
        }
        AttemptFallbackDeliveryContract attemptFallbackDeliveryContract = (AttemptFallbackDeliveryContract) other;
        return Intrinsics.areEqual(this.unlockError, attemptFallbackDeliveryContract.unlockError) && Intrinsics.areEqual(this.fallbackReasonResult, attemptFallbackDeliveryContract.fallbackReasonResult) && Intrinsics.areEqual(this.fallbackReason, attemptFallbackDeliveryContract.fallbackReason);
    }

    public final FallbackReason getFallbackReason$RabbitAndroidSecureDelivery_release() {
        return this.fallbackReason;
    }

    public final SelectFallbackReasonTaskHandlerResult getFallbackReasonResult$RabbitAndroidSecureDelivery_release() {
        return this.fallbackReasonResult;
    }

    public final PerformLockOperationError getUnlockError$RabbitAndroidSecureDelivery_release() {
        return this.unlockError;
    }

    public int hashCode() {
        PerformLockOperationError performLockOperationError = this.unlockError;
        int iHashCode = (performLockOperationError == null ? 0 : performLockOperationError.hashCode()) * 31;
        SelectFallbackReasonTaskHandlerResult selectFallbackReasonTaskHandlerResult = this.fallbackReasonResult;
        int iHashCode2 = (iHashCode + (selectFallbackReasonTaskHandlerResult == null ? 0 : selectFallbackReasonTaskHandlerResult.hashCode())) * 31;
        FallbackReason fallbackReason = this.fallbackReason;
        return iHashCode2 + (fallbackReason != null ? fallbackReason.hashCode() : 0);
    }

    public String toString() {
        return "AttemptFallbackDeliveryContract(unlockError=" + this.unlockError + ", fallbackReasonResult=" + this.fallbackReasonResult + ", fallbackReason=" + this.fallbackReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
