package com.amazon.rabbit.android.accesspoints.metrics.setapmetricshelper;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SetAPMetricsHelperContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0011J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/metrics/setapmetricshelper/SetAPMetricsHelperContract;", "", "stopId", "", "addressId", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStopId$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getAddressId$RabbitAndroidAccessPoints_release", "getAccessPointId$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SetAPMetricsHelperContract {
    private final String accessPointId;
    private final String addressId;
    private final String stopId;

    public SetAPMetricsHelperContract(String stopId, String addressId, String str) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        this.stopId = stopId;
        this.addressId = addressId;
        this.accessPointId = str;
    }

    public static /* synthetic */ SetAPMetricsHelperContract copy$default(SetAPMetricsHelperContract setAPMetricsHelperContract, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = setAPMetricsHelperContract.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = setAPMetricsHelperContract.addressId;
        }
        if ((i2 & 4) != 0) {
            str3 = setAPMetricsHelperContract.accessPointId;
        }
        return setAPMetricsHelperContract.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final SetAPMetricsHelperContract copy(String stopId, String addressId, String accessPointId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        return new SetAPMetricsHelperContract(stopId, addressId, accessPointId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetAPMetricsHelperContract)) {
            return false;
        }
        SetAPMetricsHelperContract setAPMetricsHelperContract = (SetAPMetricsHelperContract) other;
        return Intrinsics.areEqual(this.stopId, setAPMetricsHelperContract.stopId) && Intrinsics.areEqual(this.addressId, setAPMetricsHelperContract.addressId) && Intrinsics.areEqual(this.accessPointId, setAPMetricsHelperContract.accessPointId);
    }

    public final String getAccessPointId$RabbitAndroidAccessPoints_release() {
        return this.accessPointId;
    }

    public final String getAddressId$RabbitAndroidAccessPoints_release() {
        return this.addressId;
    }

    public final String getStopId$RabbitAndroidAccessPoints_release() {
        return this.stopId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.addressId);
        String str = this.accessPointId;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.addressId;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("SetAPMetricsHelperContract(stopId=", str, ", addressId=", str2, ", accessPointId="), this.accessPointId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
