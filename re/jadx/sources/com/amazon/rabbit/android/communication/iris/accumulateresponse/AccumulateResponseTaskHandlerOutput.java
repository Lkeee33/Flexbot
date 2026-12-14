package com.amazon.rabbit.android.communication.iris.accumulateresponse;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.iris.models.FeedbackComponentContent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccumulateResponseTaskHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/accumulateresponse/AccumulateResponseTaskHandlerOutput;", "", "accumulated", "", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackComponentContent;", "sheetStatuses", "Lcom/amazon/rabbit/android/communication/iris/accumulateresponse/SheetStatus;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getAccumulated", "()Ljava/util/List;", "getSheetStatuses", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccumulateResponseTaskHandlerOutput {
    private final List<FeedbackComponentContent> accumulated;
    private final List<SheetStatus> sheetStatuses;

    public AccumulateResponseTaskHandlerOutput(List<FeedbackComponentContent> accumulated, List<SheetStatus> sheetStatuses) {
        Intrinsics.checkNotNullParameter(accumulated, "accumulated");
        Intrinsics.checkNotNullParameter(sheetStatuses, "sheetStatuses");
        this.accumulated = accumulated;
        this.sheetStatuses = sheetStatuses;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccumulateResponseTaskHandlerOutput copy$default(AccumulateResponseTaskHandlerOutput accumulateResponseTaskHandlerOutput, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = accumulateResponseTaskHandlerOutput.accumulated;
        }
        if ((i2 & 2) != 0) {
            list2 = accumulateResponseTaskHandlerOutput.sheetStatuses;
        }
        return accumulateResponseTaskHandlerOutput.copy(list, list2);
    }

    public final List<FeedbackComponentContent> component1() {
        return this.accumulated;
    }

    public final List<SheetStatus> component2() {
        return this.sheetStatuses;
    }

    public final AccumulateResponseTaskHandlerOutput copy(List<FeedbackComponentContent> accumulated, List<SheetStatus> sheetStatuses) {
        Intrinsics.checkNotNullParameter(accumulated, "accumulated");
        Intrinsics.checkNotNullParameter(sheetStatuses, "sheetStatuses");
        return new AccumulateResponseTaskHandlerOutput(accumulated, sheetStatuses);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccumulateResponseTaskHandlerOutput)) {
            return false;
        }
        AccumulateResponseTaskHandlerOutput accumulateResponseTaskHandlerOutput = (AccumulateResponseTaskHandlerOutput) other;
        return Intrinsics.areEqual(this.accumulated, accumulateResponseTaskHandlerOutput.accumulated) && Intrinsics.areEqual(this.sheetStatuses, accumulateResponseTaskHandlerOutput.sheetStatuses);
    }

    public final List<FeedbackComponentContent> getAccumulated() {
        return this.accumulated;
    }

    public final List<SheetStatus> getSheetStatuses() {
        return this.sheetStatuses;
    }

    public int hashCode() {
        return this.sheetStatuses.hashCode() + (this.accumulated.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("AccumulateResponseTaskHandlerOutput(accumulated=", ", sheetStatuses=", CrashDetailKeys.CLOSED_PARENTHESIS, this.accumulated, this.sheetStatuses);
    }
}
