package com.amazon.lastmile.routepause.models;

import com.amazon.rabbit.android.routepause.models.EnforcementNameKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RoutePauseEnrichmentData.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentName;", "", "<init>", "(Ljava/lang/String;I)V", "SAFETY_EVENT", EnforcementNameKt.UNSAFE_DRIVING, EnforcementNameKt.DSP_INITIATED, "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RoutePauseEnrichmentName {
    SAFETY_EVENT,
    UNSAFE_DRIVER_EVENT,
    CORTEX_ROUTE_PAUSE_EVENT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<RoutePauseEnrichmentName> getEntries() {
        return $ENTRIES;
    }
}
