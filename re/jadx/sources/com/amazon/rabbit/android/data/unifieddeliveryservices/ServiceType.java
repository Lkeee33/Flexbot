package com.amazon.rabbit.android.data.unifieddeliveryservices;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: UnifiedDeliveryServices.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;", "", "serviceName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getServiceName", "()Ljava/lang/String;", "UNPACK", "ASSEMBLY", "DISASSEMBLY", "INSTALLATION", "UNINSTALLATION", "RECYCLING", "ROOM_OF_CHOICE", "INSIDE_ENTRYWAY", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ServiceType {
    UNPACK("Unpack"),
    ASSEMBLY("Assembly"),
    DISASSEMBLY("Disassembly"),
    INSTALLATION("Installation"),
    UNINSTALLATION("Uninstallation"),
    RECYCLING("Recycling"),
    ROOM_OF_CHOICE("RoomOfChoice"),
    INSIDE_ENTRYWAY("InsideEntryway");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String serviceName;

    ServiceType(String str) {
        this.serviceName = str;
    }

    public static EnumEntries<ServiceType> getEntries() {
        return $ENTRIES;
    }

    public final String getServiceName() {
        return this.serviceName;
    }
}
