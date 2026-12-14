package com.amazon.rabbit.android.thirdpartylockers.presentation.guidednonamazonlocker;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.stops.model.StopType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuidedNonAmazonLockerShimContract.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/GuidedNonAmazonLockerShimContract;", "", "stopId", "", "addressId", DeliveryActivity.STOP_TYPE, "Lcom/amazon/rabbit/android/data/stops/model/StopType;", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/stops/model/StopType;Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;)V", "getStopId", "()Ljava/lang/String;", "getAddressId", "getStopType", "()Lcom/amazon/rabbit/android/data/stops/model/StopType;", "getStopKeysAndSubstopKeys", "()Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GuidedNonAmazonLockerShimContract {
    private final String addressId;
    private final String stopId;
    private final StopKeysAndSubstopKeys stopKeysAndSubstopKeys;
    private final StopType stopType;

    public GuidedNonAmazonLockerShimContract(String stopId, String addressId, StopType stopType, StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        this.stopId = stopId;
        this.addressId = addressId;
        this.stopType = stopType;
        this.stopKeysAndSubstopKeys = stopKeysAndSubstopKeys;
    }

    public static /* synthetic */ GuidedNonAmazonLockerShimContract copy$default(GuidedNonAmazonLockerShimContract guidedNonAmazonLockerShimContract, String str, String str2, StopType stopType, StopKeysAndSubstopKeys stopKeysAndSubstopKeys, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = guidedNonAmazonLockerShimContract.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = guidedNonAmazonLockerShimContract.addressId;
        }
        if ((i2 & 4) != 0) {
            stopType = guidedNonAmazonLockerShimContract.stopType;
        }
        if ((i2 & 8) != 0) {
            stopKeysAndSubstopKeys = guidedNonAmazonLockerShimContract.stopKeysAndSubstopKeys;
        }
        return guidedNonAmazonLockerShimContract.copy(str, str2, stopType, stopKeysAndSubstopKeys);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StopType getStopType() {
        return this.stopType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
        return this.stopKeysAndSubstopKeys;
    }

    public final GuidedNonAmazonLockerShimContract copy(String stopId, String addressId, StopType stopType, StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        return new GuidedNonAmazonLockerShimContract(stopId, addressId, stopType, stopKeysAndSubstopKeys);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuidedNonAmazonLockerShimContract)) {
            return false;
        }
        GuidedNonAmazonLockerShimContract guidedNonAmazonLockerShimContract = (GuidedNonAmazonLockerShimContract) other;
        return Intrinsics.areEqual(this.stopId, guidedNonAmazonLockerShimContract.stopId) && Intrinsics.areEqual(this.addressId, guidedNonAmazonLockerShimContract.addressId) && this.stopType == guidedNonAmazonLockerShimContract.stopType && Intrinsics.areEqual(this.stopKeysAndSubstopKeys, guidedNonAmazonLockerShimContract.stopKeysAndSubstopKeys);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
        return this.stopKeysAndSubstopKeys;
    }

    public final StopType getStopType() {
        return this.stopType;
    }

    public int hashCode() {
        return this.stopKeysAndSubstopKeys.hashCode() + ((this.stopType.hashCode() + c$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.addressId)) * 31);
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.addressId;
        StopType stopType = this.stopType;
        StopKeysAndSubstopKeys stopKeysAndSubstopKeys = this.stopKeysAndSubstopKeys;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("GuidedNonAmazonLockerShimContract(stopId=", str, ", addressId=", str2, ", stopType=");
        sbM.append(stopType);
        sbM.append(", stopKeysAndSubstopKeys=");
        sbM.append(stopKeysAndSubstopKeys);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
