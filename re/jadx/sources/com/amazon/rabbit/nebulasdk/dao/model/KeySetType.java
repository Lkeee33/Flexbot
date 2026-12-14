package com.amazon.rabbit.nebulasdk.dao.model;

import com.amazon.transportstops.model.TransportVectorInstruction;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: KeySetType.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;", "", "<init>", "(Ljava/lang/String;I)V", "SECURE_ACCESS", TransportVectorInstruction.SECURE_DELIVERY, "nebula-data-layer-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum KeySetType {
    SECURE_ACCESS,
    SECURE_DELIVERY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<KeySetType> getEntries() {
        return $ENTRIES;
    }
}
