package com.amazon.rabbit.android.onroad.presentation.viewembeddedguide;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewEmbeddedGuideContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u0017J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideContract;", "", "stopId", "", DeliveryActivity.STOP_TYPE, "addressId", "resources", "Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideResources;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideResources;)V", "getStopId$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getStopType$RabbitAndroidOnRoad_release", "getAddressId$RabbitAndroidOnRoad_release", "getResources$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideResources;", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "component4", "component4$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewEmbeddedGuideContract {
    private final String addressId;
    private final ViewEmbeddedGuideResources resources;
    private final String stopId;
    private final String stopType;

    public ViewEmbeddedGuideContract(String stopId, String stopType, String addressId, ViewEmbeddedGuideResources resources) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.stopId = stopId;
        this.stopType = stopType;
        this.addressId = addressId;
        this.resources = resources;
    }

    public static /* synthetic */ ViewEmbeddedGuideContract copy$default(ViewEmbeddedGuideContract viewEmbeddedGuideContract, String str, String str2, String str3, ViewEmbeddedGuideResources viewEmbeddedGuideResources, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = viewEmbeddedGuideContract.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = viewEmbeddedGuideContract.stopType;
        }
        if ((i2 & 4) != 0) {
            str3 = viewEmbeddedGuideContract.addressId;
        }
        if ((i2 & 8) != 0) {
            viewEmbeddedGuideResources = viewEmbeddedGuideContract.resources;
        }
        return viewEmbeddedGuideContract.copy(str, str2, str3, viewEmbeddedGuideResources);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getStopType() {
        return this.stopType;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidOnRoad_release, reason: from getter */
    public final ViewEmbeddedGuideResources getResources() {
        return this.resources;
    }

    public final ViewEmbeddedGuideContract copy(String stopId, String stopType, String addressId, ViewEmbeddedGuideResources resources) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new ViewEmbeddedGuideContract(stopId, stopType, addressId, resources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewEmbeddedGuideContract)) {
            return false;
        }
        ViewEmbeddedGuideContract viewEmbeddedGuideContract = (ViewEmbeddedGuideContract) other;
        return Intrinsics.areEqual(this.stopId, viewEmbeddedGuideContract.stopId) && Intrinsics.areEqual(this.stopType, viewEmbeddedGuideContract.stopType) && Intrinsics.areEqual(this.addressId, viewEmbeddedGuideContract.addressId) && Intrinsics.areEqual(this.resources, viewEmbeddedGuideContract.resources);
    }

    public final String getAddressId$RabbitAndroidOnRoad_release() {
        return this.addressId;
    }

    public final ViewEmbeddedGuideResources getResources$RabbitAndroidOnRoad_release() {
        return this.resources;
    }

    public final String getStopId$RabbitAndroidOnRoad_release() {
        return this.stopId;
    }

    public final String getStopType$RabbitAndroidOnRoad_release() {
        return this.stopType;
    }

    public int hashCode() {
        return this.resources.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.stopType), 31, this.addressId);
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.stopType;
        String str3 = this.addressId;
        ViewEmbeddedGuideResources viewEmbeddedGuideResources = this.resources;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ViewEmbeddedGuideContract(stopId=", str, ", stopType=", str2, ", addressId=");
        sbM.append(str3);
        sbM.append(", resources=");
        sbM.append(viewEmbeddedGuideResources);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
