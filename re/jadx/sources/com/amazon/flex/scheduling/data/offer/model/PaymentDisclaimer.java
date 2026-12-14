package com.amazon.flex.scheduling.data.offer.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/PaymentDisclaimer;", "", "<init>", "(Ljava/lang/String;I)V", "AMAZON_CONTRIBUTION_FOR_BLOCK", "AMAZON_CONTRIBUTION_TIP_INELIGIBLE", "INCLUDES_FASTEST_CUSTOMER_PROMISE", "MAY_INCLUDE_FASTEST_CUSTOMER_PROMISE", "MULTIPLE_DRIVERS_SPLIT_TIPS", "PARTIAL_TIP_ELIGIBLE", "SIMILAR_BLOCK_TIP_COMPARISON", "SIMILAR_BLOCK_TIP_COMPARISON_FOR_PARTIAL_TIP_ELIGIBLE", "TIP_ELIGIBLE_ORDERS_INFO", "COVERED_BY_SEATTLE_PAY_UP_ORDINANCE", "ALL_ORDERS_TIP_ELIGIBLE", "ORDERS_MAY_NOT_BE_TIP_ELIGIBLE", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PaymentDisclaimer {
    AMAZON_CONTRIBUTION_FOR_BLOCK,
    AMAZON_CONTRIBUTION_TIP_INELIGIBLE,
    INCLUDES_FASTEST_CUSTOMER_PROMISE,
    MAY_INCLUDE_FASTEST_CUSTOMER_PROMISE,
    MULTIPLE_DRIVERS_SPLIT_TIPS,
    PARTIAL_TIP_ELIGIBLE,
    SIMILAR_BLOCK_TIP_COMPARISON,
    SIMILAR_BLOCK_TIP_COMPARISON_FOR_PARTIAL_TIP_ELIGIBLE,
    TIP_ELIGIBLE_ORDERS_INFO,
    COVERED_BY_SEATTLE_PAY_UP_ORDINANCE,
    ALL_ORDERS_TIP_ELIGIBLE,
    ORDERS_MAY_NOT_BE_TIP_ELIGIBLE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<PaymentDisclaimer> getEntries() {
        return $ENTRIES;
    }
}
