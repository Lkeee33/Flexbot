package com.amazon.nebulasdk.gateways.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DeviceAttributeFields.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0013\u001a\u00020\u0003H\u0096\u0080\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0015"}, d2 = {"Lcom/amazon/nebulasdk/gateways/model/DeviceAttributeFields;", "", "fieldName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ACCESS_POINT_ID", "ACCESS_POINT_NAME", "DEVICE_LATITUDE", "DEVICE_LONGITUDE", "DEVICE_NAME", "IMAGE_URL", "SMALL_IMAGE_URL", "DEVICE_INSTALL_LOCATION_IMAGE_URL", "DELIVERY_INSTRUCTIONS", "ACCESS_ONE_CLICK_EXIT", "UNIT_NUMBERS", "ACCESS_POINT_TYPE", "VENDOR_NAME", "toString", "Companion", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DeviceAttributeFields {
    ACCESS_POINT_ID("ACCESS_POINT_ID"),
    ACCESS_POINT_NAME("ACCESS_POINT_NAME"),
    DEVICE_LATITUDE("DEVICE_LATITUDE"),
    DEVICE_LONGITUDE("DEVICE_LONGITUDE"),
    DEVICE_NAME("DEVICE_NAME"),
    IMAGE_URL("IMAGE_URL"),
    SMALL_IMAGE_URL("SMALL_IMAGE_URL"),
    DEVICE_INSTALL_LOCATION_IMAGE_URL("DEVICE_INSTALL_LOCATION_IMAGE_URL"),
    DELIVERY_INSTRUCTIONS("DELIVERY_INSTRUCTIONS"),
    ACCESS_ONE_CLICK_EXIT("ACCESS_ONE_CLICK_EXIT"),
    UNIT_NUMBERS("UNIT_NUMBERS"),
    ACCESS_POINT_TYPE("ACCESS_POINT_TYPE"),
    VENDOR_NAME("VENDOR_NAME");

    public static final String ACCESS_ENABLED = "ACCESS_ENABLED";
    private final String fieldName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    DeviceAttributeFields(String str) {
        this.fieldName = str;
    }

    public static EnumEntries<DeviceAttributeFields> getEntries() {
        return $ENTRIES;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.fieldName;
    }
}
