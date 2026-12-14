package com.amazon.rabbit.android.securedelivery.securedeliverylockprogress;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import com.amazon.nebulasdk.utils.FallbackReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliveryLockProgressContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionError;", "", "fallbackReason", "Lcom/amazon/nebulasdk/utils/FallbackReason;", "isRetriable", "", "attemptCount", "", "garageConfirmed", "<init>", "(Lcom/amazon/nebulasdk/utils/FallbackReason;ZIZ)V", "getFallbackReason", "()Lcom/amazon/nebulasdk/utils/FallbackReason;", "()Z", "getAttemptCount", "()I", "getGarageConfirmed", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecureDeliveryLockActionError {
    private final int attemptCount;
    private final FallbackReason fallbackReason;
    private final boolean garageConfirmed;
    private final boolean isRetriable;

    public SecureDeliveryLockActionError(FallbackReason fallbackReason, boolean z2, int i2, boolean z3) {
        Intrinsics.checkNotNullParameter(fallbackReason, "fallbackReason");
        this.fallbackReason = fallbackReason;
        this.isRetriable = z2;
        this.attemptCount = i2;
        this.garageConfirmed = z3;
    }

    public /* synthetic */ SecureDeliveryLockActionError(FallbackReason fallbackReason, boolean z2, int i2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(fallbackReason, z2, i2, (i3 & 8) != 0 ? false : z3);
    }

    public static /* synthetic */ SecureDeliveryLockActionError copy$default(SecureDeliveryLockActionError secureDeliveryLockActionError, FallbackReason fallbackReason, boolean z2, int i2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            fallbackReason = secureDeliveryLockActionError.fallbackReason;
        }
        if ((i3 & 2) != 0) {
            z2 = secureDeliveryLockActionError.isRetriable;
        }
        if ((i3 & 4) != 0) {
            i2 = secureDeliveryLockActionError.attemptCount;
        }
        if ((i3 & 8) != 0) {
            z3 = secureDeliveryLockActionError.garageConfirmed;
        }
        return secureDeliveryLockActionError.copy(fallbackReason, z2, i2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FallbackReason getFallbackReason() {
        return this.fallbackReason;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRetriable() {
        return this.isRetriable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAttemptCount() {
        return this.attemptCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getGarageConfirmed() {
        return this.garageConfirmed;
    }

    public final SecureDeliveryLockActionError copy(FallbackReason fallbackReason, boolean isRetriable, int attemptCount, boolean garageConfirmed) {
        Intrinsics.checkNotNullParameter(fallbackReason, "fallbackReason");
        return new SecureDeliveryLockActionError(fallbackReason, isRetriable, attemptCount, garageConfirmed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecureDeliveryLockActionError)) {
            return false;
        }
        SecureDeliveryLockActionError secureDeliveryLockActionError = (SecureDeliveryLockActionError) other;
        return Intrinsics.areEqual(this.fallbackReason, secureDeliveryLockActionError.fallbackReason) && this.isRetriable == secureDeliveryLockActionError.isRetriable && this.attemptCount == secureDeliveryLockActionError.attemptCount && this.garageConfirmed == secureDeliveryLockActionError.garageConfirmed;
    }

    public final int getAttemptCount() {
        return this.attemptCount;
    }

    public final FallbackReason getFallbackReason() {
        return this.fallbackReason;
    }

    public final boolean getGarageConfirmed() {
        return this.garageConfirmed;
    }

    public int hashCode() {
        return Boolean.hashCode(this.garageConfirmed) + F$$ExternalSyntheticOutline0.m(this.attemptCount, J$$ExternalSyntheticOutline0.m(this.fallbackReason.hashCode() * 31, 31, this.isRetriable), 31);
    }

    public final boolean isRetriable() {
        return this.isRetriable;
    }

    public String toString() {
        return "SecureDeliveryLockActionError(fallbackReason=" + this.fallbackReason + ", isRetriable=" + this.isRetriable + ", attemptCount=" + this.attemptCount + ", garageConfirmed=" + this.garageConfirmed + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
