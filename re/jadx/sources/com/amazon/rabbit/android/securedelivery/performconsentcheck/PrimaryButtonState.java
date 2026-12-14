package com.amazon.rabbit.android.securedelivery.performconsentcheck;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: PerformConsentCheckInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PrimaryButtonState;", "", "acknowledged", "", "waitingForGarageUnlock", "<init>", "(ZZ)V", "getAcknowledged", "()Z", "getWaitingForGarageUnlock", "isEnabled", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PrimaryButtonState {
    private final boolean acknowledged;
    private final boolean waitingForGarageUnlock;

    public PrimaryButtonState(boolean z2, boolean z3) {
        this.acknowledged = z2;
        this.waitingForGarageUnlock = z3;
    }

    public static /* synthetic */ PrimaryButtonState copy$default(PrimaryButtonState primaryButtonState, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = primaryButtonState.acknowledged;
        }
        if ((i2 & 2) != 0) {
            z3 = primaryButtonState.waitingForGarageUnlock;
        }
        return primaryButtonState.copy(z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAcknowledged() {
        return this.acknowledged;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getWaitingForGarageUnlock() {
        return this.waitingForGarageUnlock;
    }

    public final PrimaryButtonState copy(boolean acknowledged, boolean waitingForGarageUnlock) {
        return new PrimaryButtonState(acknowledged, waitingForGarageUnlock);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryButtonState)) {
            return false;
        }
        PrimaryButtonState primaryButtonState = (PrimaryButtonState) other;
        return this.acknowledged == primaryButtonState.acknowledged && this.waitingForGarageUnlock == primaryButtonState.waitingForGarageUnlock;
    }

    public final boolean getAcknowledged() {
        return this.acknowledged;
    }

    public final boolean getWaitingForGarageUnlock() {
        return this.waitingForGarageUnlock;
    }

    public int hashCode() {
        return Boolean.hashCode(this.waitingForGarageUnlock) + (Boolean.hashCode(this.acknowledged) * 31);
    }

    public final boolean isEnabled() {
        return this.acknowledged && !this.waitingForGarageUnlock;
    }

    public String toString() {
        return LMSigParameters$1$$ExternalSyntheticOutline0.m("PrimaryButtonState(acknowledged=", ", waitingForGarageUnlock=", CrashDetailKeys.CLOSED_PARENTHESIS, this.acknowledged, this.waitingForGarageUnlock);
    }
}
