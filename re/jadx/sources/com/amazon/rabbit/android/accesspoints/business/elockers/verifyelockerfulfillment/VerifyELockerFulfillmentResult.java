package com.amazon.rabbit.android.accesspoints.business.elockers.verifyelockerfulfillment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerifyELockerFulfillmentContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentResult;", "", "status", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentStatus;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentStatus;)V", "getStatus$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentStatus;", "component1", "component1$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VerifyELockerFulfillmentResult {
    private final VerifyELockerFulfillmentStatus status;

    public VerifyELockerFulfillmentResult(VerifyELockerFulfillmentStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
    }

    public static /* synthetic */ VerifyELockerFulfillmentResult copy$default(VerifyELockerFulfillmentResult verifyELockerFulfillmentResult, VerifyELockerFulfillmentStatus verifyELockerFulfillmentStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            verifyELockerFulfillmentStatus = verifyELockerFulfillmentResult.status;
        }
        return verifyELockerFulfillmentResult.copy(verifyELockerFulfillmentStatus);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final VerifyELockerFulfillmentStatus getStatus() {
        return this.status;
    }

    public final VerifyELockerFulfillmentResult copy(VerifyELockerFulfillmentStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new VerifyELockerFulfillmentResult(status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VerifyELockerFulfillmentResult) && this.status == ((VerifyELockerFulfillmentResult) other).status;
    }

    public final VerifyELockerFulfillmentStatus getStatus$RabbitAndroidAccessPoints_release() {
        return this.status;
    }

    public int hashCode() {
        return this.status.hashCode();
    }

    public String toString() {
        return "VerifyELockerFulfillmentResult(status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
