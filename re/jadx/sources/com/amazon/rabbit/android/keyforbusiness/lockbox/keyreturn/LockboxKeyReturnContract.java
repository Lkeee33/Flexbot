package com.amazon.rabbit.android.keyforbusiness.lockbox.keyreturn;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.LockboxDeliveryBundle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxKeyReturnContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/keyreturn/LockboxKeyReturnContract;", "", "lockboxDeliveryBundle", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/keyreturn/LockboxKeyReturnContract$IngressPoint;", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/keyreturn/LockboxKeyReturnContract$IngressPoint;)V", "getLockboxDeliveryBundle", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", "getIngressPoint", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/keyreturn/LockboxKeyReturnContract$IngressPoint;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IngressPoint", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockboxKeyReturnContract {
    public static final int $stable = 8;
    private final IngressPoint ingressPoint;
    private final LockboxDeliveryBundle lockboxDeliveryBundle;

    /* JADX INFO: compiled from: LockboxKeyReturnContract.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/keyreturn/LockboxKeyReturnContract$IngressPoint;", "", "metricAttributeValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMetricAttributeValue", "()Ljava/lang/String;", "PACKAGE_PLACEMENT", "UNABLE_TO_DELIVER", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum IngressPoint {
        PACKAGE_PLACEMENT("package_placement"),
        UNABLE_TO_DELIVER("unable_to_deliver");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String metricAttributeValue;

        IngressPoint(String str) {
            this.metricAttributeValue = str;
        }

        public static EnumEntries<IngressPoint> getEntries() {
            return $ENTRIES;
        }

        public final String getMetricAttributeValue() {
            return this.metricAttributeValue;
        }
    }

    public LockboxKeyReturnContract(LockboxDeliveryBundle lockboxDeliveryBundle, IngressPoint ingressPoint) {
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        this.lockboxDeliveryBundle = lockboxDeliveryBundle;
        this.ingressPoint = ingressPoint;
    }

    public static /* synthetic */ LockboxKeyReturnContract copy$default(LockboxKeyReturnContract lockboxKeyReturnContract, LockboxDeliveryBundle lockboxDeliveryBundle, IngressPoint ingressPoint, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lockboxDeliveryBundle = lockboxKeyReturnContract.lockboxDeliveryBundle;
        }
        if ((i2 & 2) != 0) {
            ingressPoint = lockboxKeyReturnContract.ingressPoint;
        }
        return lockboxKeyReturnContract.copy(lockboxDeliveryBundle, ingressPoint);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public final LockboxKeyReturnContract copy(LockboxDeliveryBundle lockboxDeliveryBundle, IngressPoint ingressPoint) {
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        return new LockboxKeyReturnContract(lockboxDeliveryBundle, ingressPoint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockboxKeyReturnContract)) {
            return false;
        }
        LockboxKeyReturnContract lockboxKeyReturnContract = (LockboxKeyReturnContract) other;
        return Intrinsics.areEqual(this.lockboxDeliveryBundle, lockboxKeyReturnContract.lockboxDeliveryBundle) && this.ingressPoint == lockboxKeyReturnContract.ingressPoint;
    }

    public final IngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    public int hashCode() {
        return this.ingressPoint.hashCode() + (this.lockboxDeliveryBundle.hashCode() * 31);
    }

    public String toString() {
        return "LockboxKeyReturnContract(lockboxDeliveryBundle=" + this.lockboxDeliveryBundle + ", ingressPoint=" + this.ingressPoint + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
