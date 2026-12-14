package com.citibox.common.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LocationIdentificationMethods.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/common/domain/LocationIdentificationMethods;", "", "(Ljava/lang/String;I)V", "CONTROL_CODE", "QR_CODE", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum LocationIdentificationMethods {
    CONTROL_CODE,
    QR_CODE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<LocationIdentificationMethods> getEntries() {
        return $ENTRIES;
    }
}
