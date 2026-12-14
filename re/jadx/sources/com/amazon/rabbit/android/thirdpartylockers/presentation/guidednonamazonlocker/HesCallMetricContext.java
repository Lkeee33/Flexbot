package com.amazon.rabbit.android.thirdpartylockers.presentation.guidednonamazonlocker;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuidedNonAmazonLockerShimCommandHandler.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/HesCallMetricContext;", "", DeliveryActivity.STOP_TYPE, "", "addressId", "stopId", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStopType", "()Ljava/lang/String;", "getAddressId", "getStopId", "getAccessPointId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class HesCallMetricContext {
    private final String accessPointId;
    private final String addressId;
    private final String stopId;
    private final String stopType;

    public HesCallMetricContext(String stopType, String addressId, String stopId, String accessPointId) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        this.stopType = stopType;
        this.addressId = addressId;
        this.stopId = stopId;
        this.accessPointId = accessPointId;
    }

    public static /* synthetic */ HesCallMetricContext copy$default(HesCallMetricContext hesCallMetricContext, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hesCallMetricContext.stopType;
        }
        if ((i2 & 2) != 0) {
            str2 = hesCallMetricContext.addressId;
        }
        if ((i2 & 4) != 0) {
            str3 = hesCallMetricContext.stopId;
        }
        if ((i2 & 8) != 0) {
            str4 = hesCallMetricContext.accessPointId;
        }
        return hesCallMetricContext.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopType() {
        return this.stopType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final HesCallMetricContext copy(String stopType, String addressId, String stopId, String accessPointId) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        return new HesCallMetricContext(stopType, addressId, stopId, accessPointId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HesCallMetricContext)) {
            return false;
        }
        HesCallMetricContext hesCallMetricContext = (HesCallMetricContext) other;
        return Intrinsics.areEqual(this.stopType, hesCallMetricContext.stopType) && Intrinsics.areEqual(this.addressId, hesCallMetricContext.addressId) && Intrinsics.areEqual(this.stopId, hesCallMetricContext.stopId) && Intrinsics.areEqual(this.accessPointId, hesCallMetricContext.accessPointId);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getStopType() {
        return this.stopType;
    }

    public int hashCode() {
        return this.accessPointId.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stopType.hashCode() * 31, 31, this.addressId), 31, this.stopId);
    }

    public String toString() {
        String str = this.stopType;
        String str2 = this.addressId;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("HesCallMetricContext(stopType=", str, ", addressId=", str2, ", stopId="), this.stopId, ", accessPointId=", this.accessPointId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
