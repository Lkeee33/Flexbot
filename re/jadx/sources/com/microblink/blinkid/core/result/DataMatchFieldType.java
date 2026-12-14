package com.microblink.blinkid.core.result;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/microblink/blinkid/core/result/DataMatchFieldType;", "", "(Ljava/lang/String;I)V", "DateOfBirth", "DateOfExpiry", "DocumentNumber", "DocumentAdditionalNumber", "DocumentOptionalAdditionalNumber", "PersonalIdNumber", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum DataMatchFieldType {
    DateOfBirth,
    DateOfExpiry,
    DocumentNumber,
    DocumentAdditionalNumber,
    DocumentOptionalAdditionalNumber,
    PersonalIdNumber;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<DataMatchFieldType> getEntries() {
        return $ENTRIES;
    }
}
