package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionResources;", "", "initActionData", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/InitLockActionData;", "retryActionData", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/RetryLockActionData;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/InitLockActionData;Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/RetryLockActionData;)V", "getInitActionData$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/InitLockActionData;", "getRetryActionData$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/RetryLockActionData;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockActionResources {
    private final InitLockActionData initActionData;
    private final RetryLockActionData retryActionData;

    /* JADX WARN: Multi-variable type inference failed */
    public LockActionResources() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public LockActionResources(InitLockActionData initLockActionData, RetryLockActionData retryLockActionData) {
        this.initActionData = initLockActionData;
        this.retryActionData = retryLockActionData;
    }

    public /* synthetic */ LockActionResources(InitLockActionData initLockActionData, RetryLockActionData retryLockActionData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : initLockActionData, (i2 & 2) != 0 ? null : retryLockActionData);
    }

    public static /* synthetic */ LockActionResources copy$default(LockActionResources lockActionResources, InitLockActionData initLockActionData, RetryLockActionData retryLockActionData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            initLockActionData = lockActionResources.initActionData;
        }
        if ((i2 & 2) != 0) {
            retryLockActionData = lockActionResources.retryActionData;
        }
        return lockActionResources.copy(initLockActionData, retryLockActionData);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final InitLockActionData getInitActionData() {
        return this.initActionData;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final RetryLockActionData getRetryActionData() {
        return this.retryActionData;
    }

    public final LockActionResources copy(InitLockActionData initActionData, RetryLockActionData retryActionData) {
        return new LockActionResources(initActionData, retryActionData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockActionResources)) {
            return false;
        }
        LockActionResources lockActionResources = (LockActionResources) other;
        return Intrinsics.areEqual(this.initActionData, lockActionResources.initActionData) && Intrinsics.areEqual(this.retryActionData, lockActionResources.retryActionData);
    }

    public final InitLockActionData getInitActionData$RabbitAndroidSecureDelivery_release() {
        return this.initActionData;
    }

    public final RetryLockActionData getRetryActionData$RabbitAndroidSecureDelivery_release() {
        return this.retryActionData;
    }

    public int hashCode() {
        InitLockActionData initLockActionData = this.initActionData;
        int iHashCode = (initLockActionData == null ? 0 : initLockActionData.hashCode()) * 31;
        RetryLockActionData retryLockActionData = this.retryActionData;
        return iHashCode + (retryLockActionData != null ? retryLockActionData.hashCode() : 0);
    }

    public String toString() {
        return "LockActionResources(initActionData=" + this.initActionData + ", retryActionData=" + this.retryActionData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
