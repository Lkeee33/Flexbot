package com.amazon.rabbit.android.keyforbusiness.lockbox.common;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.lockbox.metrics.LockboxIngressPoint;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryExceptionContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/DeliveryExceptionContract;", "", "reasonCode", "", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/LockboxIngressPoint;", "lockboxDeliveryBundle", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/LockboxIngressPoint;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;)V", "getReasonCode", "()Ljava/lang/String;", "getIngressPoint", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/LockboxIngressPoint;", "getLockboxDeliveryBundle", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryExceptionContract {
    public static final int $stable = 8;
    private final LockboxIngressPoint ingressPoint;
    private final LockboxDeliveryBundle lockboxDeliveryBundle;
    private final String reasonCode;

    public DeliveryExceptionContract(String reasonCode, LockboxIngressPoint ingressPoint, LockboxDeliveryBundle lockboxDeliveryBundle) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        this.reasonCode = reasonCode;
        this.ingressPoint = ingressPoint;
        this.lockboxDeliveryBundle = lockboxDeliveryBundle;
    }

    public static /* synthetic */ DeliveryExceptionContract copy$default(DeliveryExceptionContract deliveryExceptionContract, String str, LockboxIngressPoint lockboxIngressPoint, LockboxDeliveryBundle lockboxDeliveryBundle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deliveryExceptionContract.reasonCode;
        }
        if ((i2 & 2) != 0) {
            lockboxIngressPoint = deliveryExceptionContract.ingressPoint;
        }
        if ((i2 & 4) != 0) {
            lockboxDeliveryBundle = deliveryExceptionContract.lockboxDeliveryBundle;
        }
        return deliveryExceptionContract.copy(str, lockboxIngressPoint, lockboxDeliveryBundle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LockboxIngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    public final DeliveryExceptionContract copy(String reasonCode, LockboxIngressPoint ingressPoint, LockboxDeliveryBundle lockboxDeliveryBundle) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        return new DeliveryExceptionContract(reasonCode, ingressPoint, lockboxDeliveryBundle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryExceptionContract)) {
            return false;
        }
        DeliveryExceptionContract deliveryExceptionContract = (DeliveryExceptionContract) other;
        return Intrinsics.areEqual(this.reasonCode, deliveryExceptionContract.reasonCode) && this.ingressPoint == deliveryExceptionContract.ingressPoint && Intrinsics.areEqual(this.lockboxDeliveryBundle, deliveryExceptionContract.lockboxDeliveryBundle);
    }

    public final LockboxIngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public int hashCode() {
        return this.lockboxDeliveryBundle.hashCode() + ((this.ingressPoint.hashCode() + (this.reasonCode.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "DeliveryExceptionContract(reasonCode=" + this.reasonCode + ", ingressPoint=" + this.ingressPoint + ", lockboxDeliveryBundle=" + this.lockboxDeliveryBundle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
