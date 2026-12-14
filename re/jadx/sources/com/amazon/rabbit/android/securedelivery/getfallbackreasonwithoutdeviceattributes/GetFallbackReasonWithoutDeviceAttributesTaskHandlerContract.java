package com.amazon.rabbit.android.securedelivery.getfallbackreasonwithoutdeviceattributes;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/getfallbackreasonwithoutdeviceattributes/GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract;", "", "addressId", "", "stopId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddressId$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getStopId$RabbitAndroidSecureDelivery_release", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract {
    private final String addressId;
    private final String stopId;

    public GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract(String addressId, String stopId) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.addressId = addressId;
        this.stopId = stopId;
    }

    public static /* synthetic */ GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract copy$default(GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract getFallbackReasonWithoutDeviceAttributesTaskHandlerContract, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getFallbackReasonWithoutDeviceAttributesTaskHandlerContract.addressId;
        }
        if ((i2 & 2) != 0) {
            str2 = getFallbackReasonWithoutDeviceAttributesTaskHandlerContract.stopId;
        }
        return getFallbackReasonWithoutDeviceAttributesTaskHandlerContract.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract copy(String addressId, String stopId) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract(addressId, stopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract)) {
            return false;
        }
        GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract getFallbackReasonWithoutDeviceAttributesTaskHandlerContract = (GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract) other;
        return Intrinsics.areEqual(this.addressId, getFallbackReasonWithoutDeviceAttributesTaskHandlerContract.addressId) && Intrinsics.areEqual(this.stopId, getFallbackReasonWithoutDeviceAttributesTaskHandlerContract.stopId);
    }

    public final String getAddressId$RabbitAndroidSecureDelivery_release() {
        return this.addressId;
    }

    public final String getStopId$RabbitAndroidSecureDelivery_release() {
        return this.stopId;
    }

    public int hashCode() {
        return this.stopId.hashCode() + (this.addressId.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("GetFallbackReasonWithoutDeviceAttributesTaskHandlerContract(addressId=", this.addressId, ", stopId=", this.stopId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
