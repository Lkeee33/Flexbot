package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionSubstop;", "", "addressBundle", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionAddressBundle;", "substop", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionSubstopInfo;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionAddressBundle;Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionSubstopInfo;)V", "getAddressBundle$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionAddressBundle;", "getSubstop$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionSubstopInfo;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockActionSubstop {
    private final LockActionAddressBundle addressBundle;
    private final LockActionSubstopInfo substop;

    /* JADX WARN: Multi-variable type inference failed */
    public LockActionSubstop() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public LockActionSubstop(LockActionAddressBundle lockActionAddressBundle, LockActionSubstopInfo lockActionSubstopInfo) {
        this.addressBundle = lockActionAddressBundle;
        this.substop = lockActionSubstopInfo;
    }

    public /* synthetic */ LockActionSubstop(LockActionAddressBundle lockActionAddressBundle, LockActionSubstopInfo lockActionSubstopInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : lockActionAddressBundle, (i2 & 2) != 0 ? null : lockActionSubstopInfo);
    }

    public static /* synthetic */ LockActionSubstop copy$default(LockActionSubstop lockActionSubstop, LockActionAddressBundle lockActionAddressBundle, LockActionSubstopInfo lockActionSubstopInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lockActionAddressBundle = lockActionSubstop.addressBundle;
        }
        if ((i2 & 2) != 0) {
            lockActionSubstopInfo = lockActionSubstop.substop;
        }
        return lockActionSubstop.copy(lockActionAddressBundle, lockActionSubstopInfo);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final LockActionAddressBundle getAddressBundle() {
        return this.addressBundle;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final LockActionSubstopInfo getSubstop() {
        return this.substop;
    }

    public final LockActionSubstop copy(LockActionAddressBundle addressBundle, LockActionSubstopInfo substop) {
        return new LockActionSubstop(addressBundle, substop);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockActionSubstop)) {
            return false;
        }
        LockActionSubstop lockActionSubstop = (LockActionSubstop) other;
        return Intrinsics.areEqual(this.addressBundle, lockActionSubstop.addressBundle) && Intrinsics.areEqual(this.substop, lockActionSubstop.substop);
    }

    public final LockActionAddressBundle getAddressBundle$RabbitAndroidSecureDelivery_release() {
        return this.addressBundle;
    }

    public final LockActionSubstopInfo getSubstop$RabbitAndroidSecureDelivery_release() {
        return this.substop;
    }

    public int hashCode() {
        LockActionAddressBundle lockActionAddressBundle = this.addressBundle;
        int iHashCode = (lockActionAddressBundle == null ? 0 : lockActionAddressBundle.hashCode()) * 31;
        LockActionSubstopInfo lockActionSubstopInfo = this.substop;
        return iHashCode + (lockActionSubstopInfo != null ? lockActionSubstopInfo.hashCode() : 0);
    }

    public String toString() {
        return "LockActionSubstop(addressBundle=" + this.addressBundle + ", substop=" + this.substop + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
