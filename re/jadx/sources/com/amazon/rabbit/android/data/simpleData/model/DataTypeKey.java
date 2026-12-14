package com.amazon.rabbit.android.data.simpleData.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DataTypeKey.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/data/simpleData/model/DataTypeKey;", "", "<init>", "(Ljava/lang/String;I)V", "TRANSPORTER", "SESSION", "CDA_DISCRIMINATORS", "SCAN_CONTEXT_PICKUP_SCAN", "SCAN_CONTEXT_DELIVERY_SCAN", "SCAN_CONTEXT_CUBE_OUT_SCAN", "SCAN_CONTEXT_SPOO_SCAN", "SHIPPER_PICKUP_CONTAINER_DATA", "PROVIDER_DETAILS_DOCUMENT", "SCAN_EVIDENCE", "OFF_ROUTE_SCAN_RECORD", "OFF_ROUTE_PACKAGE_TRANSFER", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DataTypeKey {
    TRANSPORTER,
    SESSION,
    CDA_DISCRIMINATORS,
    SCAN_CONTEXT_PICKUP_SCAN,
    SCAN_CONTEXT_DELIVERY_SCAN,
    SCAN_CONTEXT_CUBE_OUT_SCAN,
    SCAN_CONTEXT_SPOO_SCAN,
    SHIPPER_PICKUP_CONTAINER_DATA,
    PROVIDER_DETAILS_DOCUMENT,
    SCAN_EVIDENCE,
    OFF_ROUTE_SCAN_RECORD,
    OFF_ROUTE_PACKAGE_TRANSFER;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<DataTypeKey> getEntries() {
        return $ENTRIES;
    }
}
