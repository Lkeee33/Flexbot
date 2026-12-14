package com.amazon.rabbit.android.accesspoints.business.elockers.validatereconnect;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: ValidateReconnectContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/validatereconnect/ValidateReconnectContract;", "", "currCount", "", "maxAttempts", "<init>", "(II)V", "getCurrCount$RabbitAndroidAccessPoints_release", "()I", "getMaxAttempts$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidateReconnectContract {
    private final int currCount;
    private final int maxAttempts;

    public ValidateReconnectContract(int i2, int i3) {
        this.currCount = i2;
        this.maxAttempts = i3;
    }

    public static /* synthetic */ ValidateReconnectContract copy$default(ValidateReconnectContract validateReconnectContract, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = validateReconnectContract.currCount;
        }
        if ((i4 & 2) != 0) {
            i3 = validateReconnectContract.maxAttempts;
        }
        return validateReconnectContract.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final int getCurrCount() {
        return this.currCount;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public final ValidateReconnectContract copy(int currCount, int maxAttempts) {
        return new ValidateReconnectContract(currCount, maxAttempts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateReconnectContract)) {
            return false;
        }
        ValidateReconnectContract validateReconnectContract = (ValidateReconnectContract) other;
        return this.currCount == validateReconnectContract.currCount && this.maxAttempts == validateReconnectContract.maxAttempts;
    }

    public final int getCurrCount$RabbitAndroidAccessPoints_release() {
        return this.currCount;
    }

    public final int getMaxAttempts$RabbitAndroidAccessPoints_release() {
        return this.maxAttempts;
    }

    public int hashCode() {
        return Integer.hashCode(this.maxAttempts) + (Integer.hashCode(this.currCount) * 31);
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("ValidateReconnectContract(currCount=", this.currCount, ", maxAttempts=", this.maxAttempts, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
