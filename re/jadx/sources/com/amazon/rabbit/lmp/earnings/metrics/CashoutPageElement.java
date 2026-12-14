package com.amazon.rabbit.lmp.earnings.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CashoutMetricsFactory.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/metrics/CashoutPageElement;", "", "elementName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getElementName", "()Ljava/lang/String;", "CASHOUT_PAGE", "CASHOUT_SUMMARY_VIEW", "CASHOUT_RESULT_VIEW", "CASHOUT_PAGE_FAILURE_TOAST", "CASHOUT_VIEW_CLOSED", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CashoutPageElement {
    CASHOUT_PAGE("CashoutPage"),
    CASHOUT_SUMMARY_VIEW("CashoutSummaryView"),
    CASHOUT_RESULT_VIEW("CashoutResultView"),
    CASHOUT_PAGE_FAILURE_TOAST("CashoutPageFailureToast"),
    CASHOUT_VIEW_CLOSED("CashoutViewClosed");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String elementName;

    CashoutPageElement(String str) {
        this.elementName = str;
    }

    public static EnumEntries<CashoutPageElement> getEntries() {
        return $ENTRIES;
    }

    public final String getElementName() {
        return this.elementName;
    }
}
