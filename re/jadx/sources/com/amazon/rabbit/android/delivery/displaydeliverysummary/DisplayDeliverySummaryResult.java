package com.amazon.rabbit.android.delivery.displaydeliverysummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayDeliverySummaryContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/delivery/displaydeliverysummary/DisplayDeliverySummaryResult;", "", "action", "Lcom/amazon/rabbit/android/delivery/displaydeliverysummary/DisplayDeliverySummaryAction;", "<init>", "(Lcom/amazon/rabbit/android/delivery/displaydeliverysummary/DisplayDeliverySummaryAction;)V", "getAction$RabbitAndroidStandardDelivery_release", "()Lcom/amazon/rabbit/android/delivery/displaydeliverysummary/DisplayDeliverySummaryAction;", "component1", "component1$RabbitAndroidStandardDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayDeliverySummaryResult {
    private final DisplayDeliverySummaryAction action;

    public DisplayDeliverySummaryResult(DisplayDeliverySummaryAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
    }

    public static /* synthetic */ DisplayDeliverySummaryResult copy$default(DisplayDeliverySummaryResult displayDeliverySummaryResult, DisplayDeliverySummaryAction displayDeliverySummaryAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            displayDeliverySummaryAction = displayDeliverySummaryResult.action;
        }
        return displayDeliverySummaryResult.copy(displayDeliverySummaryAction);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final DisplayDeliverySummaryAction getAction() {
        return this.action;
    }

    public final DisplayDeliverySummaryResult copy(DisplayDeliverySummaryAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new DisplayDeliverySummaryResult(action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DisplayDeliverySummaryResult) && this.action == ((DisplayDeliverySummaryResult) other).action;
    }

    public final DisplayDeliverySummaryAction getAction$RabbitAndroidStandardDelivery_release() {
        return this.action;
    }

    public int hashCode() {
        return this.action.hashCode();
    }

    public String toString() {
        return "DisplayDeliverySummaryResult(action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
