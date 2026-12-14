package com.amazon.rabbit.android.delivery.displaydeliverysummary;

import com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceMetricsHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DisplayDeliverySummaryContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/delivery/displaydeliverysummary/DisplayDeliverySummaryAction;", "", "action", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", LoadingGuidanceMetricsHelper.SWIPE_TO_FINISH, "ADD_ACCESS_CODE", "ADD_BUSINESS_HOURS", "RETAKE_POD", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DisplayDeliverySummaryAction {
    SWIPE_TO_FINISH("swipeToFinish"),
    ADD_ACCESS_CODE("addAccessCode"),
    ADD_BUSINESS_HOURS("addBusinessHours"),
    RETAKE_POD("retakePod");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String action;

    DisplayDeliverySummaryAction(String str) {
        this.action = str;
    }

    public static EnumEntries<DisplayDeliverySummaryAction> getEntries() {
        return $ENTRIES;
    }

    public final String getAction() {
        return this.action;
    }
}
