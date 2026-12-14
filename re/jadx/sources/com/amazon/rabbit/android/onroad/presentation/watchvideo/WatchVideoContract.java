package com.amazon.rabbit.android.onroad.presentation.watchvideo;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WatchVideoContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u0017J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoContract;", "", "stopId", "", "addressId", DeliveryActivity.STOP_TYPE, "resources", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoResources;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoResources;)V", "getStopId$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getAddressId$RabbitAndroidOnRoad_release", "getStopType$RabbitAndroidOnRoad_release", "getResources$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoResources;", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "component4", "component4$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WatchVideoContract {
    private final String addressId;
    private final WatchVideoResources resources;
    private final String stopId;
    private final String stopType;

    public WatchVideoContract(String stopId, String addressId, String stopType, WatchVideoResources resources) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.stopId = stopId;
        this.addressId = addressId;
        this.stopType = stopType;
        this.resources = resources;
    }

    public static /* synthetic */ WatchVideoContract copy$default(WatchVideoContract watchVideoContract, String str, String str2, String str3, WatchVideoResources watchVideoResources, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = watchVideoContract.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = watchVideoContract.addressId;
        }
        if ((i2 & 4) != 0) {
            str3 = watchVideoContract.stopType;
        }
        if ((i2 & 8) != 0) {
            watchVideoResources = watchVideoContract.resources;
        }
        return watchVideoContract.copy(str, str2, str3, watchVideoResources);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getStopType() {
        return this.stopType;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidOnRoad_release, reason: from getter */
    public final WatchVideoResources getResources() {
        return this.resources;
    }

    public final WatchVideoContract copy(String stopId, String addressId, String stopType, WatchVideoResources resources) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new WatchVideoContract(stopId, addressId, stopType, resources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchVideoContract)) {
            return false;
        }
        WatchVideoContract watchVideoContract = (WatchVideoContract) other;
        return Intrinsics.areEqual(this.stopId, watchVideoContract.stopId) && Intrinsics.areEqual(this.addressId, watchVideoContract.addressId) && Intrinsics.areEqual(this.stopType, watchVideoContract.stopType) && Intrinsics.areEqual(this.resources, watchVideoContract.resources);
    }

    public final String getAddressId$RabbitAndroidOnRoad_release() {
        return this.addressId;
    }

    public final WatchVideoResources getResources$RabbitAndroidOnRoad_release() {
        return this.resources;
    }

    public final String getStopId$RabbitAndroidOnRoad_release() {
        return this.stopId;
    }

    public final String getStopType$RabbitAndroidOnRoad_release() {
        return this.stopType;
    }

    public int hashCode() {
        return this.resources.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.addressId), 31, this.stopType);
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.addressId;
        String str3 = this.stopType;
        WatchVideoResources watchVideoResources = this.resources;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("WatchVideoContract(stopId=", str, ", addressId=", str2, ", stopType=");
        sbM.append(str3);
        sbM.append(", resources=");
        sbM.append(watchVideoResources);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
