package com.amazon.flex.scheduling.vegas.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CardDetails.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/models/ButtonAction;", "", "<init>", "(Ljava/lang/String;I)V", "ACCEPT_OFFER", "ACCEPT_REVISED_OFFER", "FORFEIT_ASSIGNMENT", "RECORD_OFFER_INTEREST", "REJECT_REVISED_OFFER", "REJECT_OFFER", "SUBSTITUTE_ASSIGNMENT", "WITHDRAW_OFFER_INTEREST", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ButtonAction {
    ACCEPT_OFFER,
    ACCEPT_REVISED_OFFER,
    FORFEIT_ASSIGNMENT,
    RECORD_OFFER_INTEREST,
    REJECT_REVISED_OFFER,
    REJECT_OFFER,
    SUBSTITUTE_ASSIGNMENT,
    WITHDRAW_OFFER_INTEREST;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ButtonAction> getEntries() {
        return $ENTRIES;
    }
}
