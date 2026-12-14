package com.amazon.rabbit.activityhub.standingsV3.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ImpactType.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/model/ImpactType;", "", "<init>", "(Ljava/lang/String;I)V", "MAJOR_IMPACT", "MINOR_IMPACT", "MAJOR_OPPORTUNITY", "MINOR_OPPORTUNITY", "UNKNOWN", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ImpactType {
    MAJOR_IMPACT,
    MINOR_IMPACT,
    MAJOR_OPPORTUNITY,
    MINOR_OPPORTUNITY,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ImpactType> getEntries() {
        return $ENTRIES;
    }
}
