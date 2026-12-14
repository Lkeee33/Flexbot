package com.amazonaws.services.kinesis.model;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum MetricsName {
    IncomingBytes("IncomingBytes"),
    IncomingRecords("IncomingRecords"),
    OutgoingBytes("OutgoingBytes"),
    OutgoingRecords("OutgoingRecords"),
    WriteProvisionedThroughputExceeded("WriteProvisionedThroughputExceeded"),
    ReadProvisionedThroughputExceeded("ReadProvisionedThroughputExceeded"),
    IteratorAgeMilliseconds("IteratorAgeMilliseconds"),
    ALL("ALL");

    private static final Map<String, MetricsName> enumMap;
    private String value;

    static {
        MetricsName metricsName = IncomingBytes;
        MetricsName metricsName2 = IncomingRecords;
        MetricsName metricsName3 = OutgoingBytes;
        MetricsName metricsName4 = OutgoingRecords;
        MetricsName metricsName5 = WriteProvisionedThroughputExceeded;
        MetricsName metricsName6 = ReadProvisionedThroughputExceeded;
        MetricsName metricsName7 = IteratorAgeMilliseconds;
        MetricsName metricsName8 = ALL;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("IncomingBytes", metricsName);
        map.put("IncomingRecords", metricsName2);
        map.put("OutgoingBytes", metricsName3);
        map.put("OutgoingRecords", metricsName4);
        map.put("WriteProvisionedThroughputExceeded", metricsName5);
        map.put("ReadProvisionedThroughputExceeded", metricsName6);
        map.put("IteratorAgeMilliseconds", metricsName7);
        map.put("ALL", metricsName8);
    }

    MetricsName(String str) {
        this.value = str;
    }

    public static MetricsName fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, MetricsName> map = enumMap;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Cannot create enum from ", str, " value!"));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
