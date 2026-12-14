package com.amazon.rabbit.android.data.scan;

import com.amazon.rabbit.android.data.simpleData.model.DataTypeKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ScanContextType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/data/scan/ScanContextType;", "", "dataTypeKey", "Lcom/amazon/rabbit/android/data/simpleData/model/DataTypeKey;", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/android/data/simpleData/model/DataTypeKey;)V", "getDataTypeKey", "()Lcom/amazon/rabbit/android/data/simpleData/model/DataTypeKey;", "PACKAGE_PICKUP_SCAN", "PACKAGE_DELIVERY_SCAN", "CUBE_OUT_SCAN", "PACKAGE_SPOO_SCAN", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ScanContextType {
    PACKAGE_PICKUP_SCAN(DataTypeKey.SCAN_CONTEXT_PICKUP_SCAN),
    PACKAGE_DELIVERY_SCAN(DataTypeKey.SCAN_CONTEXT_DELIVERY_SCAN),
    CUBE_OUT_SCAN(DataTypeKey.SCAN_CONTEXT_CUBE_OUT_SCAN),
    PACKAGE_SPOO_SCAN(DataTypeKey.SCAN_CONTEXT_SPOO_SCAN);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final DataTypeKey dataTypeKey;

    ScanContextType(DataTypeKey dataTypeKey) {
        this.dataTypeKey = dataTypeKey;
    }

    public static EnumEntries<ScanContextType> getEntries() {
        return $ENTRIES;
    }

    public final DataTypeKey getDataTypeKey() {
        return this.dataTypeKey;
    }
}
