package com.amazon.rabbit.lmp.earnings.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CashoutMetricsFactory.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/metrics/CashoutPageAction;", "", "actionName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getActionName", "()Ljava/lang/String;", "TAP_FAQ", "SWIPE_CASHOUT_BUTTON", "TAP_GOT_IT_CONFIRMATION", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CashoutPageAction {
    TAP_FAQ("TapOnFAQLink"),
    SWIPE_CASHOUT_BUTTON("SwipeConfirmCashout"),
    TAP_GOT_IT_CONFIRMATION("TapOnCashoutConfirmation");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String actionName;

    CashoutPageAction(String str) {
        this.actionName = str;
    }

    public static EnumEntries<CashoutPageAction> getEntries() {
        return $ENTRIES;
    }

    public final String getActionName() {
        return this.actionName;
    }
}
