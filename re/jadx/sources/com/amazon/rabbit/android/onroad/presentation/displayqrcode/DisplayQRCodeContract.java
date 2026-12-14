package com.amazon.rabbit.android.onroad.presentation.displayqrcode;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayQRCodeContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0004HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0004HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0004HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\tHÀ\u0003¢\u0006\u0002\b\u001dJA\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0004HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeContract;", "", "qrCodes", "", "", "stopId", DeliveryActivity.STOP_TYPE, "addressId", "resources", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;)V", "getQrCodes$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "getStopId$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getStopType$RabbitAndroidOnRoad_release", "getAddressId$RabbitAndroidOnRoad_release", "getResources$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "component4", "component4$RabbitAndroidOnRoad_release", "component5", "component5$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayQRCodeContract {
    private final String addressId;
    private final List<String> qrCodes;
    private final DisplayQRCodeResources resources;
    private final String stopId;
    private final String stopType;

    public DisplayQRCodeContract(List<String> qrCodes, String stopId, String stopType, String addressId, DisplayQRCodeResources resources) {
        Intrinsics.checkNotNullParameter(qrCodes, "qrCodes");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.qrCodes = qrCodes;
        this.stopId = stopId;
        this.stopType = stopType;
        this.addressId = addressId;
        this.resources = resources;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisplayQRCodeContract copy$default(DisplayQRCodeContract displayQRCodeContract, List list, String str, String str2, String str3, DisplayQRCodeResources displayQRCodeResources, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = displayQRCodeContract.qrCodes;
        }
        if ((i2 & 2) != 0) {
            str = displayQRCodeContract.stopId;
        }
        if ((i2 & 4) != 0) {
            str2 = displayQRCodeContract.stopType;
        }
        if ((i2 & 8) != 0) {
            str3 = displayQRCodeContract.addressId;
        }
        if ((i2 & 16) != 0) {
            displayQRCodeResources = displayQRCodeContract.resources;
        }
        DisplayQRCodeResources displayQRCodeResources2 = displayQRCodeResources;
        String str4 = str2;
        return displayQRCodeContract.copy(list, str, str4, str3, displayQRCodeResources2);
    }

    public final List<String> component1$RabbitAndroidOnRoad_release() {
        return this.qrCodes;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getStopType() {
        return this.stopType;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidOnRoad_release, reason: from getter */
    public final DisplayQRCodeResources getResources() {
        return this.resources;
    }

    public final DisplayQRCodeContract copy(List<String> qrCodes, String stopId, String stopType, String addressId, DisplayQRCodeResources resources) {
        Intrinsics.checkNotNullParameter(qrCodes, "qrCodes");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new DisplayQRCodeContract(qrCodes, stopId, stopType, addressId, resources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayQRCodeContract)) {
            return false;
        }
        DisplayQRCodeContract displayQRCodeContract = (DisplayQRCodeContract) other;
        return Intrinsics.areEqual(this.qrCodes, displayQRCodeContract.qrCodes) && Intrinsics.areEqual(this.stopId, displayQRCodeContract.stopId) && Intrinsics.areEqual(this.stopType, displayQRCodeContract.stopType) && Intrinsics.areEqual(this.addressId, displayQRCodeContract.addressId) && Intrinsics.areEqual(this.resources, displayQRCodeContract.resources);
    }

    public final String getAddressId$RabbitAndroidOnRoad_release() {
        return this.addressId;
    }

    public final List<String> getQrCodes$RabbitAndroidOnRoad_release() {
        return this.qrCodes;
    }

    public final DisplayQRCodeResources getResources$RabbitAndroidOnRoad_release() {
        return this.resources;
    }

    public final String getStopId$RabbitAndroidOnRoad_release() {
        return this.stopId;
    }

    public final String getStopType$RabbitAndroidOnRoad_release() {
        return this.stopType;
    }

    public int hashCode() {
        return this.resources.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.qrCodes.hashCode() * 31, 31, this.stopId), 31, this.stopType), 31, this.addressId);
    }

    public String toString() {
        List<String> list = this.qrCodes;
        String str = this.stopId;
        String str2 = this.stopType;
        String str3 = this.addressId;
        DisplayQRCodeResources displayQRCodeResources = this.resources;
        StringBuilder sbM = DeviceSetting$Builder$$ExternalSyntheticOutline0.m("DisplayQRCodeContract(qrCodes=", ", stopId=", str, ", stopType=", list);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", addressId=", str3, ", resources=");
        sbM.append(displayQRCodeResources);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
