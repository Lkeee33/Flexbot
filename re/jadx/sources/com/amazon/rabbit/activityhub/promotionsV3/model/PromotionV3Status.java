package com.amazon.rabbit.activityhub.promotionsV3.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PromotionV3Status.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/activityhub/promotionsV3/model/PromotionV3Status;", "", "<init>", "(Ljava/lang/String;I)V", "UPCOMING", "IN_PROGRESS", "COMPLETED", "EXPIRED", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PromotionV3Status {
    UPCOMING,
    IN_PROGRESS,
    COMPLETED,
    EXPIRED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<PromotionV3Status> getEntries() {
        return $ENTRIES;
    }
}
