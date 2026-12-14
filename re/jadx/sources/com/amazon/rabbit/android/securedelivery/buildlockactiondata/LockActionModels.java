package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0002\b\u0015J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionModels;", "", "accessPointData", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionAccessPointData;", "metricValues", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionMetricValues;", "deliveryData", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionDeliveryData;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionAccessPointData;Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionMetricValues;Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionDeliveryData;)V", "getAccessPointData$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionAccessPointData;", "getMetricValues$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionMetricValues;", "getDeliveryData$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionDeliveryData;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockActionModels {
    private final LockActionAccessPointData accessPointData;
    private final LockActionDeliveryData deliveryData;
    private final LockActionMetricValues metricValues;

    public LockActionModels() {
        this(null, null, null, 7, null);
    }

    public LockActionModels(LockActionAccessPointData lockActionAccessPointData, LockActionMetricValues lockActionMetricValues, LockActionDeliveryData lockActionDeliveryData) {
        this.accessPointData = lockActionAccessPointData;
        this.metricValues = lockActionMetricValues;
        this.deliveryData = lockActionDeliveryData;
    }

    public /* synthetic */ LockActionModels(LockActionAccessPointData lockActionAccessPointData, LockActionMetricValues lockActionMetricValues, LockActionDeliveryData lockActionDeliveryData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : lockActionAccessPointData, (i2 & 2) != 0 ? null : lockActionMetricValues, (i2 & 4) != 0 ? null : lockActionDeliveryData);
    }

    public static /* synthetic */ LockActionModels copy$default(LockActionModels lockActionModels, LockActionAccessPointData lockActionAccessPointData, LockActionMetricValues lockActionMetricValues, LockActionDeliveryData lockActionDeliveryData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lockActionAccessPointData = lockActionModels.accessPointData;
        }
        if ((i2 & 2) != 0) {
            lockActionMetricValues = lockActionModels.metricValues;
        }
        if ((i2 & 4) != 0) {
            lockActionDeliveryData = lockActionModels.deliveryData;
        }
        return lockActionModels.copy(lockActionAccessPointData, lockActionMetricValues, lockActionDeliveryData);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final LockActionAccessPointData getAccessPointData() {
        return this.accessPointData;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final LockActionMetricValues getMetricValues() {
        return this.metricValues;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final LockActionDeliveryData getDeliveryData() {
        return this.deliveryData;
    }

    public final LockActionModels copy(LockActionAccessPointData accessPointData, LockActionMetricValues metricValues, LockActionDeliveryData deliveryData) {
        return new LockActionModels(accessPointData, metricValues, deliveryData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockActionModels)) {
            return false;
        }
        LockActionModels lockActionModels = (LockActionModels) other;
        return Intrinsics.areEqual(this.accessPointData, lockActionModels.accessPointData) && Intrinsics.areEqual(this.metricValues, lockActionModels.metricValues) && Intrinsics.areEqual(this.deliveryData, lockActionModels.deliveryData);
    }

    public final LockActionAccessPointData getAccessPointData$RabbitAndroidSecureDelivery_release() {
        return this.accessPointData;
    }

    public final LockActionDeliveryData getDeliveryData$RabbitAndroidSecureDelivery_release() {
        return this.deliveryData;
    }

    public final LockActionMetricValues getMetricValues$RabbitAndroidSecureDelivery_release() {
        return this.metricValues;
    }

    public int hashCode() {
        LockActionAccessPointData lockActionAccessPointData = this.accessPointData;
        int iHashCode = (lockActionAccessPointData == null ? 0 : lockActionAccessPointData.hashCode()) * 31;
        LockActionMetricValues lockActionMetricValues = this.metricValues;
        int iHashCode2 = (iHashCode + (lockActionMetricValues == null ? 0 : lockActionMetricValues.hashCode())) * 31;
        LockActionDeliveryData lockActionDeliveryData = this.deliveryData;
        return iHashCode2 + (lockActionDeliveryData != null ? lockActionDeliveryData.hashCode() : 0);
    }

    public String toString() {
        return "LockActionModels(accessPointData=" + this.accessPointData + ", metricValues=" + this.metricValues + ", deliveryData=" + this.deliveryData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
