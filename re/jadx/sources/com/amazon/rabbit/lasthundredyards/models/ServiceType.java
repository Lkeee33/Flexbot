package com.amazon.rabbit.lasthundredyards.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Parcel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ServiceType;", "", "<init>", "(Ljava/lang/String;I)V", "UNPACK", "ASSEMBLY", "DISASSEMBLY", "INSTALLATION", "UNINSTALLATION", "RECYCLING", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ServiceType {
    UNPACK,
    ASSEMBLY,
    DISASSEMBLY,
    INSTALLATION,
    UNINSTALLATION,
    RECYCLING;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ServiceType> getEntries() {
        return $ENTRIES;
    }
}
