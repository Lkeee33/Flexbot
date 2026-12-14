package com.amazon.flex.scheduling.data.offer;

import com.amazon.flex.scheduling.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OfferTabs.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/OfferTabs;", "", "titleId", "", "<init>", "(Ljava/lang/String;II)V", "getTitleId", "()I", "ReserveNow", "Request", "ScheduleAhead", "ScheduleNow", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfferTabs {
    ReserveNow(R.string.offer_reserve_offer_title),
    Request(R.string.offer_request_offer_title),
    ScheduleAhead(R.string.scheduling_tab_schedule_ahead),
    ScheduleNow(R.string.scheduling_tab_start_soon);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int titleId;

    OfferTabs(int i2) {
        this.titleId = i2;
    }

    public static EnumEntries<OfferTabs> getEntries() {
        return $ENTRIES;
    }

    public final int getTitleId() {
        return this.titleId;
    }
}
