package com.amazon.rabbit.android.securedelivery.displayaccesspointdetails;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.securedelivery.DeliveryMethod;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayAccessPointDetailsContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0019J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0006HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/displayaccesspointdetails/DisplayAccessPointDetailsContract;", "", "deliveryMethod", "Lcom/amazon/rabbit/android/onroad/core/securedelivery/DeliveryMethod;", "deviceAttributesMap", "", "", "addressName", "addressFirstLine", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/securedelivery/DeliveryMethod;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getDeliveryMethod$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/onroad/core/securedelivery/DeliveryMethod;", "getDeviceAttributesMap$RabbitAndroidSecureDelivery_release", "()Ljava/util/Map;", "getAddressName$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getAddressFirstLine$RabbitAndroidSecureDelivery_release", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "component4", "component4$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayAccessPointDetailsContract {
    private final String addressFirstLine;
    private final String addressName;
    private final DeliveryMethod deliveryMethod;
    private final Map<String, String> deviceAttributesMap;

    public DisplayAccessPointDetailsContract(DeliveryMethod deliveryMethod, Map<String, String> deviceAttributesMap, String addressName, String addressFirstLine) {
        Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
        Intrinsics.checkNotNullParameter(deviceAttributesMap, "deviceAttributesMap");
        Intrinsics.checkNotNullParameter(addressName, "addressName");
        Intrinsics.checkNotNullParameter(addressFirstLine, "addressFirstLine");
        this.deliveryMethod = deliveryMethod;
        this.deviceAttributesMap = deviceAttributesMap;
        this.addressName = addressName;
        this.addressFirstLine = addressFirstLine;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisplayAccessPointDetailsContract copy$default(DisplayAccessPointDetailsContract displayAccessPointDetailsContract, DeliveryMethod deliveryMethod, Map map, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            deliveryMethod = displayAccessPointDetailsContract.deliveryMethod;
        }
        if ((i2 & 2) != 0) {
            map = displayAccessPointDetailsContract.deviceAttributesMap;
        }
        if ((i2 & 4) != 0) {
            str = displayAccessPointDetailsContract.addressName;
        }
        if ((i2 & 8) != 0) {
            str2 = displayAccessPointDetailsContract.addressFirstLine;
        }
        return displayAccessPointDetailsContract.copy(deliveryMethod, map, str, str2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final DeliveryMethod getDeliveryMethod() {
        return this.deliveryMethod;
    }

    public final Map<String, String> component2$RabbitAndroidSecureDelivery_release() {
        return this.deviceAttributesMap;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getAddressName() {
        return this.addressName;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getAddressFirstLine() {
        return this.addressFirstLine;
    }

    public final DisplayAccessPointDetailsContract copy(DeliveryMethod deliveryMethod, Map<String, String> deviceAttributesMap, String addressName, String addressFirstLine) {
        Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
        Intrinsics.checkNotNullParameter(deviceAttributesMap, "deviceAttributesMap");
        Intrinsics.checkNotNullParameter(addressName, "addressName");
        Intrinsics.checkNotNullParameter(addressFirstLine, "addressFirstLine");
        return new DisplayAccessPointDetailsContract(deliveryMethod, deviceAttributesMap, addressName, addressFirstLine);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayAccessPointDetailsContract)) {
            return false;
        }
        DisplayAccessPointDetailsContract displayAccessPointDetailsContract = (DisplayAccessPointDetailsContract) other;
        return this.deliveryMethod == displayAccessPointDetailsContract.deliveryMethod && Intrinsics.areEqual(this.deviceAttributesMap, displayAccessPointDetailsContract.deviceAttributesMap) && Intrinsics.areEqual(this.addressName, displayAccessPointDetailsContract.addressName) && Intrinsics.areEqual(this.addressFirstLine, displayAccessPointDetailsContract.addressFirstLine);
    }

    public final String getAddressFirstLine$RabbitAndroidSecureDelivery_release() {
        return this.addressFirstLine;
    }

    public final String getAddressName$RabbitAndroidSecureDelivery_release() {
        return this.addressName;
    }

    public final DeliveryMethod getDeliveryMethod$RabbitAndroidSecureDelivery_release() {
        return this.deliveryMethod;
    }

    public final Map<String, String> getDeviceAttributesMap$RabbitAndroidSecureDelivery_release() {
        return this.deviceAttributesMap;
    }

    public int hashCode() {
        return this.addressFirstLine.hashCode() + c$$ExternalSyntheticOutline0.m(DoubleList$$ExternalSyntheticOutline0.m(this.deviceAttributesMap, this.deliveryMethod.hashCode() * 31, 31), 31, this.addressName);
    }

    public String toString() {
        DeliveryMethod deliveryMethod = this.deliveryMethod;
        Map<String, String> map = this.deviceAttributesMap;
        String str = this.addressName;
        String str2 = this.addressFirstLine;
        StringBuilder sb = new StringBuilder("DisplayAccessPointDetailsContract(deliveryMethod=");
        sb.append(deliveryMethod);
        sb.append(", deviceAttributesMap=");
        sb.append(map);
        sb.append(", addressName=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str, ", addressFirstLine=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
