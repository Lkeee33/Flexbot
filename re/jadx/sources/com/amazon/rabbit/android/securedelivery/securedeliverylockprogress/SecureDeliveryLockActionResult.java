package com.amazon.rabbit.android.securedelivery.securedeliverylockprogress;

import com.amazon.ags.APStateEnum;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliveryLockProgressContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionResult;", "", "status", "Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionStatus;", "error", "Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionError;", "initialAccessPointState", "Lcom/amazon/ags/APStateEnum;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionStatus;Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionError;Lcom/amazon/ags/APStateEnum;)V", "getStatus", "()Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionStatus;", "getError", "()Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionError;", "getInitialAccessPointState", "()Lcom/amazon/ags/APStateEnum;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecureDeliveryLockActionResult {
    private final SecureDeliveryLockActionError error;
    private final APStateEnum initialAccessPointState;
    private final SecureDeliveryLockActionStatus status;

    public SecureDeliveryLockActionResult(SecureDeliveryLockActionStatus status, SecureDeliveryLockActionError secureDeliveryLockActionError, APStateEnum initialAccessPointState) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(initialAccessPointState, "initialAccessPointState");
        this.status = status;
        this.error = secureDeliveryLockActionError;
        this.initialAccessPointState = initialAccessPointState;
    }

    public static /* synthetic */ SecureDeliveryLockActionResult copy$default(SecureDeliveryLockActionResult secureDeliveryLockActionResult, SecureDeliveryLockActionStatus secureDeliveryLockActionStatus, SecureDeliveryLockActionError secureDeliveryLockActionError, APStateEnum aPStateEnum, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            secureDeliveryLockActionStatus = secureDeliveryLockActionResult.status;
        }
        if ((i2 & 2) != 0) {
            secureDeliveryLockActionError = secureDeliveryLockActionResult.error;
        }
        if ((i2 & 4) != 0) {
            aPStateEnum = secureDeliveryLockActionResult.initialAccessPointState;
        }
        return secureDeliveryLockActionResult.copy(secureDeliveryLockActionStatus, secureDeliveryLockActionError, aPStateEnum);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SecureDeliveryLockActionStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SecureDeliveryLockActionError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final APStateEnum getInitialAccessPointState() {
        return this.initialAccessPointState;
    }

    public final SecureDeliveryLockActionResult copy(SecureDeliveryLockActionStatus status, SecureDeliveryLockActionError error, APStateEnum initialAccessPointState) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(initialAccessPointState, "initialAccessPointState");
        return new SecureDeliveryLockActionResult(status, error, initialAccessPointState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecureDeliveryLockActionResult)) {
            return false;
        }
        SecureDeliveryLockActionResult secureDeliveryLockActionResult = (SecureDeliveryLockActionResult) other;
        return this.status == secureDeliveryLockActionResult.status && Intrinsics.areEqual(this.error, secureDeliveryLockActionResult.error) && this.initialAccessPointState == secureDeliveryLockActionResult.initialAccessPointState;
    }

    public final SecureDeliveryLockActionError getError() {
        return this.error;
    }

    public final APStateEnum getInitialAccessPointState() {
        return this.initialAccessPointState;
    }

    public final SecureDeliveryLockActionStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        SecureDeliveryLockActionError secureDeliveryLockActionError = this.error;
        return this.initialAccessPointState.hashCode() + ((iHashCode + (secureDeliveryLockActionError == null ? 0 : secureDeliveryLockActionError.hashCode())) * 31);
    }

    public String toString() {
        return "SecureDeliveryLockActionResult(status=" + this.status + ", error=" + this.error + ", initialAccessPointState=" + this.initialAccessPointState + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
