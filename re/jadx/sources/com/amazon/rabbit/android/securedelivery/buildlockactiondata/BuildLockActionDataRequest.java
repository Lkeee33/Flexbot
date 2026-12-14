package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/BuildLockActionDataRequest;", "", "isRetry", "", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionInput;", "<init>", "(ZLcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionInput;)V", "isRetry$RabbitAndroidSecureDelivery_release", "()Z", "getInput$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionInput;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BuildLockActionDataRequest {
    private final LockActionInput input;
    private final boolean isRetry;

    /* JADX WARN: Multi-variable type inference failed */
    public BuildLockActionDataRequest() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public BuildLockActionDataRequest(boolean z2, LockActionInput lockActionInput) {
        this.isRetry = z2;
        this.input = lockActionInput;
    }

    public /* synthetic */ BuildLockActionDataRequest(boolean z2, LockActionInput lockActionInput, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? null : lockActionInput);
    }

    public static /* synthetic */ BuildLockActionDataRequest copy$default(BuildLockActionDataRequest buildLockActionDataRequest, boolean z2, LockActionInput lockActionInput, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = buildLockActionDataRequest.isRetry;
        }
        if ((i2 & 2) != 0) {
            lockActionInput = buildLockActionDataRequest.input;
        }
        return buildLockActionDataRequest.copy(z2, lockActionInput);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getIsRetry() {
        return this.isRetry;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final LockActionInput getInput() {
        return this.input;
    }

    public final BuildLockActionDataRequest copy(boolean isRetry, LockActionInput input) {
        return new BuildLockActionDataRequest(isRetry, input);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildLockActionDataRequest)) {
            return false;
        }
        BuildLockActionDataRequest buildLockActionDataRequest = (BuildLockActionDataRequest) other;
        return this.isRetry == buildLockActionDataRequest.isRetry && Intrinsics.areEqual(this.input, buildLockActionDataRequest.input);
    }

    public final LockActionInput getInput$RabbitAndroidSecureDelivery_release() {
        return this.input;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isRetry) * 31;
        LockActionInput lockActionInput = this.input;
        return iHashCode + (lockActionInput == null ? 0 : lockActionInput.hashCode());
    }

    public final boolean isRetry$RabbitAndroidSecureDelivery_release() {
        return this.isRetry;
    }

    public String toString() {
        return "BuildLockActionDataRequest(isRetry=" + this.isRetry + ", input=" + this.input + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
