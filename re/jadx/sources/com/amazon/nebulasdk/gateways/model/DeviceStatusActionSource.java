package com.amazon.nebulasdk.gateways.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DeviceStatusActionSource.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/nebulasdk/gateways/model/DeviceStatusActionSource;", "", "metricName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "UNLOCK_ACTION", "DRIVER_PARKED", "GPS_OVERRIDE", "MANUAL_GROUPING", "getMetricName", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DeviceStatusActionSource {
    UNLOCK_ACTION("unlockAction"),
    DRIVER_PARKED("driverParked"),
    GPS_OVERRIDE("gpsOverride"),
    MANUAL_GROUPING("manualGrouping");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String metricName;

    DeviceStatusActionSource(String str) {
        this.metricName = str;
    }

    public static EnumEntries<DeviceStatusActionSource> getEntries() {
        return $ENTRIES;
    }

    public final String getMetricName() {
        return this.metricName;
    }
}
